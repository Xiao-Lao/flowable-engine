/* Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.flowable.job.service.impl.asyncexecutor;

import java.time.Duration;
import java.util.LinkedList;

import org.flowable.job.api.JobInfo;
import org.flowable.job.service.JobServiceConfiguration;
import org.flowable.job.service.impl.cmd.UnacquireOwnedJobsCmd;
import org.flowable.job.service.impl.persistence.entity.JobInfoEntity;
import org.flowable.job.service.impl.persistence.entity.JobInfoEntityManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Joram Barrez
 * @author Tijs Rademakers
 * @author Marcus Klimstra
 */
public abstract class AbstractAsyncExecutor implements AsyncExecutor {

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractAsyncExecutor.class);

    protected AsyncJobExecutorConfiguration configuration;

    protected AcquireTimerJobsRunnable timerJobRunnable;
    protected AcquireTimerLifecycleListener timerLifecycleListener;
    protected JobInfoEntityManager<? extends JobInfoEntity> jobEntityManager;
    protected AcquireAsyncJobsDueRunnable asyncJobsDueRunnable;
    protected AcquireAsyncJobsDueLifecycleListener asyncJobsDueLifecycleListener;
    protected ResetExpiredJobsRunnable resetExpiredJobsRunnable;

    protected ExecuteAsyncRunnableFactory executeAsyncRunnableFactory;
    
    protected AsyncRunnableExecutionExceptionHandler asyncRunnableExecutionExceptionHandler;
    protected JobExecutionObservationProvider jobExecutionObservationProvider = JobExecutionObservationProvider.NOOP;

    protected boolean isAutoActivate;
    protected boolean isActive;

    // Job queue used when async executor is not yet started and jobs are already added.
    // This is mainly used for testing purpose.
    protected LinkedList<JobInfo> temporaryJobQueue = new LinkedList<>();

    protected JobServiceConfiguration jobServiceConfiguration;

    public AbstractAsyncExecutor() {
        this(new AsyncJobExecutorConfiguration());
    }

    public AbstractAsyncExecutor(AsyncJobExecutorConfiguration configuration) {
        this.configuration = configuration;
    }

    // 执行操作
    @Override
    public boolean executeAsyncJob(final JobInfo job) {
        Runnable runnable = null;
        if (isActive) {
            runnable = createRunnableForJob(job);
            return executeAsyncJob(job, runnable);
        } else {
            temporaryJobQueue.add(job);
        }

        return true;
    }

    // 执行操作
    protected abstract boolean executeAsyncJob(final JobInfo job, Runnable runnable);

    // 解锁以释放占用
    protected void unlockOwnedJobs() {
        jobServiceConfiguration.getCommandExecutor().execute(new UnacquireOwnedJobsCmd(configuration.getLockOwner(), configuration.getTenantId(), jobServiceConfiguration));
    }

    // 创建可执行任务For作业
    protected Runnable createRunnableForJob(final JobInfo job) {
        if (executeAsyncRunnableFactory == null) {
            return new ExecuteAsyncRunnable(job, jobServiceConfiguration, jobEntityManager, asyncRunnableExecutionExceptionHandler, jobExecutionObservationProvider);
        } else {
            return executeAsyncRunnableFactory.createExecuteAsyncRunnable(job, jobServiceConfiguration);
        }
    }

    /** Starts the async executor */
    @Override
    public void start() {
        if (isActive) {
            return;
        }

        isActive = true;

        LOGGER.info("Starting up the async job executor [{}] for engine {}", getClass().getName(), getJobServiceConfiguration().getEngineName());

        initializeJobEntityManager();
        initializeRunnables();
        startAdditionalComponents();
        executeTemporaryJobs();
    }
    
    // 初始化作业实体管理器
    protected void initializeJobEntityManager() {
        if (jobEntityManager == null) {
            jobEntityManager = jobServiceConfiguration.getJobEntityManager();
        }
    }

    // 初始化可执行任务s
    protected void initializeRunnables() {
        if (configuration.isTimerRunnableNeeded() && timerJobRunnable == null) {
            timerJobRunnable = new AcquireTimerJobsRunnable(this, jobServiceConfiguration.getJobManager(),
                // 获取并锁定待处理的定时器可执行任务配置
                timerLifecycleListener, new AcquireTimerRunnableConfiguration(), configuration.getMoveTimerExecutorPoolSize());
        }

        JobInfoEntityManager<? extends JobInfoEntity> jobEntityManagerToUse = jobEntityManager != null
                ? jobEntityManager : jobServiceConfiguration.getJobEntityManager();

        if (resetExpiredJobsRunnable == null) {
            String resetExpiredRunnableName = configuration.getResetExpiredRunnableName();
            String resetRunnableName = resetExpiredRunnableName != null ?
                    resetExpiredRunnableName : "flowable-" + getJobServiceConfiguration().getEngineName() + "-reset-expired-jobs";
            resetExpiredJobsRunnable = createResetExpiredJobsRunnable(resetRunnableName);
        }

        if (asyncJobsDueRunnable == null) {
            String acquireRunnableThreadName = configuration.getAcquireRunnableThreadName();
            String acquireJobsRunnableName = acquireRunnableThreadName != null ?
                    acquireRunnableThreadName : "flowable-" + getJobServiceConfiguration().getEngineName() + "-acquire-async-jobs";
            asyncJobsDueRunnable = new AcquireAsyncJobsDueRunnable(acquireJobsRunnableName, this, jobEntityManagerToUse,
                // 获取并锁定待处理的异步作业sDue可执行任务配置
                asyncJobsDueLifecycleListener, new AcquireAsyncJobsDueRunnableConfiguration());

        }
    }

    // 创建Reset已过期作业可执行任务实例
    protected abstract ResetExpiredJobsRunnable createResetExpiredJobsRunnable(String resetRunnableName);

    // 启动AdditionalComponents
    protected abstract void startAdditionalComponents();

    // 执行操作
    protected void executeTemporaryJobs() {
        while (!temporaryJobQueue.isEmpty()) {
            JobInfo job = temporaryJobQueue.pop();
            executeAsyncJob(job);
        }
    }

    /** Shuts down the whole job executor */
    @Override
    public synchronized void shutdown() {
        if (!isActive) {
            return;
        }
        LOGGER.info("Shutting down the async job executor [{}] for engine {}", getClass().getName(), getJobServiceConfiguration().getEngineName());

        stopRunnables();
        shutdownAdditionalComponents();

        isActive = false;
    }

    // 停止并清理资源
    protected void stopRunnables() {
        if (timerJobRunnable != null) {
            timerJobRunnable.stop();
        }
        if (asyncJobsDueRunnable != null) {
            asyncJobsDueRunnable.stop();
        }
        if (resetExpiredJobsRunnable != null) {
            resetExpiredJobsRunnable.stop();
        }

        timerJobRunnable = null;
        asyncJobsDueRunnable = null;
        resetExpiredJobsRunnable = null;
    }

    // 停止并清理资源
    protected abstract void shutdownAdditionalComponents();

    /* getters and setters */

    @Override
    public JobServiceConfiguration getJobServiceConfiguration() {
        return jobServiceConfiguration;
    }

    @Override
    public void setJobServiceConfiguration(JobServiceConfiguration jobServiceConfiguration) {
        this.jobServiceConfiguration = jobServiceConfiguration;
    }

    @Override
    public boolean isAutoActivate() {
        return isAutoActivate;
    }

    @Override
    public void setAutoActivate(boolean isAutoActivate) {
        this.isAutoActivate = isAutoActivate;
    }

    @Override
    public boolean isActive() {
        return isActive;
    }

    @Override
    public String getLockOwner() {
        return configuration.getLockOwner();
    }

    // 设置锁持有者
    public void setLockOwner(String lockOwner) {
        configuration.setLockOwner(lockOwner);
    }

    // 获取定时器锁定时间条件Millis
    @Override
    public int getTimerLockTimeInMillis() {
        return (int) configuration.getTimerLockTime().toMillis();
    }

    // 设置定时器锁定时间条件Millis
    @Override
    public void setTimerLockTimeInMillis(int timerLockTimeInMillis) {
        configuration.setTimerLockTime(Duration.ofMillis(timerLockTimeInMillis));
    }

    // 获取异步作业锁定时间条件Millis
    @Override
    public int getAsyncJobLockTimeInMillis() {
        return (int) configuration.getAsyncJobLockTime().toMillis();
    }

    // 设置异步作业锁定时间条件Millis
    @Override
    public void setAsyncJobLockTimeInMillis(int asyncJobLockTimeInMillis) {
        configuration.setAsyncJobLockTime(Duration.ofMillis(asyncJobLockTimeInMillis));
    }

    public int getMoveTimerExecutorPoolSize() {
        return configuration.getMoveTimerExecutorPoolSize();
    }

    // 设置Move定时器执行器PoolSize
    public void setMoveTimerExecutorPoolSize(int moveTimerExecutorPoolSize) {
        configuration.setMoveTimerExecutorPoolSize(moveTimerExecutorPoolSize);
    }

    @Override
    public int getMaxTimerJobsPerAcquisition() {
        return configuration.getMaxTimerJobsPerAcquisition();
    }

    // 设置Max定时器作业PerAcquisition
    @Override
    public void setMaxTimerJobsPerAcquisition(int maxTimerJobsPerAcquisition) {
        configuration.setMaxTimerJobsPerAcquisition(maxTimerJobsPerAcquisition);
    }

    @Override
    public int getMaxAsyncJobsDuePerAcquisition() {
        return configuration.getMaxAsyncJobsDuePerAcquisition();
    }

    // 设置Max异步作业DuePerAcquisition
    @Override
    public void setMaxAsyncJobsDuePerAcquisition(int maxAsyncJobsDuePerAcquisition) {
        this.configuration.setMaxAsyncJobsDuePerAcquisition(maxAsyncJobsDuePerAcquisition);
    }

    // 获取默认定时作业AcquireWait时间条件Millis
    @Override
    public int getDefaultTimerJobAcquireWaitTimeInMillis() {
        return (int) configuration.getDefaultTimerJobAcquireWaitTime().toMillis();
    }

    // 设置默认定时作业AcquireWait时间条件Millis
    @Override
    public void setDefaultTimerJobAcquireWaitTimeInMillis(int defaultTimerJobAcquireWaitTimeInMillis) {
        configuration.setDefaultTimerJobAcquireWaitTime(Duration.ofMillis(defaultTimerJobAcquireWaitTimeInMillis));
    }

    // 获取默认异步作业AcquireWait时间条件Millis
    @Override
    public int getDefaultAsyncJobAcquireWaitTimeInMillis() {
        return (int) configuration.getDefaultAsyncJobAcquireWaitTime().toMillis();
    }

    // 设置默认异步作业AcquireWait时间条件Millis
    @Override
    public void setDefaultAsyncJobAcquireWaitTimeInMillis(int defaultAsyncJobAcquireWaitTimeInMillis) {
        configuration.setDefaultAsyncJobAcquireWaitTime(Duration.ofMillis(defaultAsyncJobAcquireWaitTimeInMillis));
    }

    public void setTimerJobRunnable(AcquireTimerJobsRunnable timerJobRunnable) {
        this.timerJobRunnable = timerJobRunnable;
    }

    // 获取默认QueueSizeFullWait时间条件Millis
    @Override
    public int getDefaultQueueSizeFullWaitTimeInMillis() {
        return (int) configuration.getDefaultQueueSizeFullWaitTime().toMillis();
    }

    // 设置默认QueueSizeFullWait时间条件Millis
    @Override
    public void setDefaultQueueSizeFullWaitTimeInMillis(int defaultQueueSizeFullWaitTime) {
        configuration.setDefaultQueueSizeFullWaitTime(Duration.ofMillis(defaultQueueSizeFullWaitTime));
    }

    public void setAsyncJobsDueRunnable(AcquireAsyncJobsDueRunnable asyncJobsDueRunnable) {
        this.asyncJobsDueRunnable = asyncJobsDueRunnable;
    }

    public AcquireAsyncJobsDueLifecycleListener getAsyncJobsDueLifecycleListener() {
        return asyncJobsDueLifecycleListener;
    }

    public void setAsyncJobsDueLifecycleListener(AcquireAsyncJobsDueLifecycleListener asyncJobsDueLifecycleListener) {
        this.asyncJobsDueLifecycleListener = asyncJobsDueLifecycleListener;
    }

    public boolean isTimerRunnableNeeded() {
        return configuration.isTimerRunnableNeeded();
    }

    // 设置定时器可执行任务Needed
    public void setTimerRunnableNeeded(boolean timerRunnableNeeded) {
        configuration.setTimerRunnableNeeded(timerRunnableNeeded);
    }

    public AcquireTimerLifecycleListener getTimerLifecycleListener() {
        return timerLifecycleListener;
    }

    public void setTimerLifecycleListener(AcquireTimerLifecycleListener timerLifecycleListener) {
        this.timerLifecycleListener = timerLifecycleListener;
    }

    public boolean isGlobalAcquireLockEnabled() {
        return configuration.isGlobalAcquireLockEnabled();
    }

    // 设置GlobalAcquire锁已启用
    public void setGlobalAcquireLockEnabled(boolean globalAcquireLockEnabled) {
        configuration.setGlobalAcquireLockEnabled(globalAcquireLockEnabled);
    }

    public String getGlobalAcquireLockPrefix() {
        return configuration.getGlobalAcquireLockPrefix();
    }

    // 设置GlobalAcquire锁前缀
    public void setGlobalAcquireLockPrefix(String globalAcquireLockPrefix) {
        configuration.setGlobalAcquireLockPrefix(globalAcquireLockPrefix);
    }

    public Duration getAsyncJobsGlobalLockWaitTime() {
        return configuration.getAsyncJobsGlobalLockWaitTime();
    }

    // 设置异步作业sGlobal锁Wait时间
    public void setAsyncJobsGlobalLockWaitTime(Duration asyncJobsGlobalLockWaitTime) {
        configuration.setAsyncJobsGlobalLockWaitTime(asyncJobsGlobalLockWaitTime);
    }

    public Duration getAsyncJobsGlobalLockPollRate() {
        return configuration.getAsyncJobsGlobalLockPollRate();
    }

    // 设置异步作业sGlobal锁PollRate
    public void setAsyncJobsGlobalLockPollRate(Duration asyncJobsGlobalLockPollRate) {
        configuration.setAsyncJobsGlobalLockPollRate(asyncJobsGlobalLockPollRate);
    }

    public Duration getTimerLockWaitTime() {
        return configuration.getTimerLockWaitTime();
    }

    // 设置定时器锁Wait时间
    public void setTimerLockWaitTime(Duration timerLockWaitTime) {
        configuration.setTimerLockWaitTime(timerLockWaitTime);
    }

    public Duration getTimerLockPollRate() {
        return configuration.getTimerLockPollRate();
    }

    // 设置定时器锁PollRate
    public void setTimerLockPollRate(Duration timerLockPollRate) {
        configuration.setTimerLockPollRate(timerLockPollRate);
    }

    // 设置Acquire可执行任务线程名称
    public void setAcquireRunnableThreadName(String acquireRunnableThreadName) {
        configuration.setAcquireRunnableThreadName(acquireRunnableThreadName);
    }

    public void setJobEntityManager(JobInfoEntityManager<? extends JobInfoEntity> jobEntityManager) {
        this.jobEntityManager = jobEntityManager;
    }
    
    // 重置已过期的作业锁，使其可被重新获取
    public void setResetExpiredRunnableName(String resetExpiredRunnableName) {
        configuration.setResetExpiredRunnableName(resetExpiredRunnableName);
    }

    public void setResetExpiredJobsRunnable(ResetExpiredJobsRunnable resetExpiredJobsRunnable) {
        this.resetExpiredJobsRunnable = resetExpiredJobsRunnable;
    }

    // 重置已过期的作业锁，使其可被重新获取
    @Override
    public int getResetExpiredJobsInterval() {
        return (int) configuration.getResetExpiredJobsInterval().toMillis();
    }

    // 重置已过期的作业锁，使其可被重新获取
    @Override
    public void setResetExpiredJobsInterval(int resetExpiredJobsInterval) {
        configuration.setResetExpiredJobsInterval(Duration.ofMillis(resetExpiredJobsInterval));
    }

    @Override
    public int getResetExpiredJobsPageSize() {
        return configuration.getResetExpiredJobsPageSize();
    }

    // 重置已过期的作业锁，使其可被重新获取
    @Override
    public void setResetExpiredJobsPageSize(int resetExpiredJobsPageSize) {
        configuration.setResetExpiredJobsPageSize(resetExpiredJobsPageSize);
    }

    public ExecuteAsyncRunnableFactory getExecuteAsyncRunnableFactory() {
        return executeAsyncRunnableFactory;
    }

    public void setExecuteAsyncRunnableFactory(ExecuteAsyncRunnableFactory executeAsyncRunnableFactory) {
        this.executeAsyncRunnableFactory = executeAsyncRunnableFactory;
    }

    public AsyncRunnableExecutionExceptionHandler getAsyncRunnableExecutionExceptionHandler() {
        return asyncRunnableExecutionExceptionHandler;
    }

    public void setAsyncRunnableExecutionExceptionHandler(AsyncRunnableExecutionExceptionHandler asyncRunnableExecutionExceptionHandler) {
        this.asyncRunnableExecutionExceptionHandler = asyncRunnableExecutionExceptionHandler;
    }

    public JobExecutionObservationProvider getJobExecutionObservationProvider() {
        return jobExecutionObservationProvider;
    }

    public void setJobExecutionObservationProvider(JobExecutionObservationProvider jobExecutionObservationProvider) {
        this.jobExecutionObservationProvider = jobExecutionObservationProvider;
    }

    public AcquireTimerJobsRunnable getTimerJobRunnable() {
        return timerJobRunnable;
    }

    public AcquireAsyncJobsDueRunnable getAsyncJobsDueRunnable() {
        return asyncJobsDueRunnable;
    }

    public ResetExpiredJobsRunnable getResetExpiredJobsRunnable() {
        return resetExpiredJobsRunnable;
    }

    public String getTenantId() {
        return configuration.getTenantId();
    }

    // 设置租户ID
    public void setTenantId(String tenantId) {
        configuration.setTenantId(tenantId);
    }

    public AsyncJobExecutorConfiguration getConfiguration() {
        return configuration;
    }

    public void setConfiguration(AsyncJobExecutorConfiguration configuration) {
        this.configuration = configuration;
    }

    public class AcquireTimerRunnableConfiguration implements AcquireJobsRunnableConfiguration {

        @Override
        public boolean isGlobalAcquireLockEnabled() {
            return configuration.isGlobalAcquireLockEnabled();
        }

        @Override
        public String getGlobalAcquireLockPrefix() {
            return configuration.getGlobalAcquireLockPrefix();
        }

        @Override
        public Duration getLockWaitTime() {
            return configuration.getTimerLockWaitTime();
        }

        @Override
        public Duration getLockPollRate() {
            return configuration.getTimerLockPollRate();
        }

        @Override
        public Duration getLockForceAcquireAfter() {
            return configuration.getTimerLockForceAcquireAfter();
        }
    }

    public class AcquireAsyncJobsDueRunnableConfiguration implements AcquireJobsRunnableConfiguration {

        @Override
        public boolean isGlobalAcquireLockEnabled() {
            return configuration.isGlobalAcquireLockEnabled();
        }

        @Override
        public String getGlobalAcquireLockPrefix() {
            return configuration.getGlobalAcquireLockPrefix();
        }

        @Override
        public Duration getLockWaitTime() {
            return configuration.getAsyncJobsGlobalLockWaitTime();
        }

        @Override
        public Duration getLockPollRate() {
            return configuration.getAsyncJobsGlobalLockPollRate();
        }

        @Override
        public Duration getLockForceAcquireAfter() {
            return configuration.getAsyncJobsGlobalLockForceAcquireAfter();
        }
    }
}
