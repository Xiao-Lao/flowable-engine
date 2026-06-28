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
package org.flowable.job.service.impl;

import java.util.Collection;
import java.util.List;

import org.flowable.common.engine.api.FlowableIllegalArgumentException;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.common.engine.api.delegate.event.FlowableEventDispatcher;
import org.flowable.common.engine.impl.persistence.entity.ByteArrayRef;
import org.flowable.job.api.DeadLetterJobQuery;
import org.flowable.job.api.HistoryJobQuery;
import org.flowable.job.api.JobQuery;
import org.flowable.job.api.SuspendedJobQuery;
import org.flowable.job.api.TimerJobQuery;
import org.flowable.job.service.InternalJobManager;
import org.flowable.job.service.JobService;
import org.flowable.job.service.JobServiceConfiguration;
import org.flowable.job.service.event.impl.FlowableJobEventBuilder;
import org.flowable.job.service.impl.persistence.entity.AbstractRuntimeJobEntity;
import org.flowable.job.service.impl.persistence.entity.DeadLetterJobEntity;
import org.flowable.job.service.impl.persistence.entity.DeadLetterJobEntityManager;
import org.flowable.job.service.impl.persistence.entity.ExternalWorkerJobEntity;
import org.flowable.job.service.impl.persistence.entity.JobEntity;
import org.flowable.job.service.impl.persistence.entity.JobEntityManager;
import org.flowable.job.service.impl.persistence.entity.SuspendedJobEntity;
import org.flowable.job.service.impl.persistence.entity.SuspendedJobEntityManager;

/**
 * @author Tijs Rademakers
 */
public class JobServiceImpl extends ServiceImpl implements JobService {

    public JobServiceImpl(JobServiceConfiguration jobServiceConfiguration) {
        super(jobServiceConfiguration);
    }
    
    // 创建作业查询对象
    @Override
    public JobQuery createJobQuery() {
        return new JobQueryImpl(getCommandExecutor(), configuration);
    }

    // 创建定时作业查询对象
    @Override
    public TimerJobQuery createTimerJobQuery() {
        return new TimerJobQueryImpl(getCommandExecutor(), configuration);
    }

    // 创建挂起作业查询对象
    @Override
    public SuspendedJobQuery createSuspendedJobQuery() {
        return new SuspendedJobQueryImpl(getCommandExecutor(), configuration);
    }

    // 创建死信作业查询对象
    @Override
    public DeadLetterJobQuery createDeadLetterJobQuery() {
        return new DeadLetterJobQueryImpl(getCommandExecutor(), configuration);
    }

    // 创建历史作业查询对象
    @Override
    public HistoryJobQuery createHistoryJobQuery() {
        return new HistoryJobQueryImpl(getCommandExecutor(), configuration);
    }

    // 调度异步作业
    @Override
    public void scheduleAsyncJob(JobEntity job) {
        getJobManager().scheduleAsyncJob(job);
    }

    // 根据ID查找记录
    @Override
    public JobEntity findJobById(String jobId) {
        return getJobEntityManager().findById(jobId);
    }

    // 根据执行实例ID查找关联记录
    @Override
    public List<JobEntity> findJobsByExecutionId(String executionId) {
        return getJobEntityManager().findJobsByExecutionId(executionId);
    }
    
    // 根据执行实例ID查找关联记录
    @Override
    public List<SuspendedJobEntity> findSuspendedJobsByExecutionId(String executionId) {
        return getSuspendedJobEntityManager().findJobsByExecutionId(executionId);
    }
    
    // 根据执行实例ID查找关联记录
    @Override
    public List<DeadLetterJobEntity> findDeadLetterJobsByExecutionId(String executionId) {
        return getDeadLetterJobEntityManager().findJobsByExecutionId(executionId);
    }
    
    // 根据执行实例ID查找关联记录
    @Override
    public List<ExternalWorkerJobEntity> findExternalWorkerJobsByExecutionId(String executionId) {
        return getExternalWorkerJobEntityManager().findJobsByExecutionId(executionId);
    }

    // 根据流程实例ID查找关联记录
    @Override
    public List<JobEntity> findJobsByProcessInstanceId(String processInstanceId) {
        return getJobEntityManager().findJobsByProcessInstanceId(processInstanceId);
    }

    // 根据流程实例ID查找关联记录
    @Override
    public List<SuspendedJobEntity> findSuspendedJobsByProcessInstanceId(String processInstanceId) {
        return getSuspendedJobEntityManager().findJobsByProcessInstanceId(processInstanceId);
    }
    
    // 根据流程实例ID查找关联记录
    @Override
    public List<DeadLetterJobEntity> findDeadLetterJobsByProcessInstanceId(String processInstanceId) {
        return getDeadLetterJobEntityManager().findJobsByProcessInstanceId(processInstanceId);
    }
    
    // 更新指定部署下所有记录的租户ID
    @Override
    public void updateAllJobTypesTenantIdForDeployment(String deploymentId, String newTenantId) {
        getJobEntityManager().updateJobTenantIdForDeployment(deploymentId, newTenantId);
        getTimerJobEntityManager().updateJobTenantIdForDeployment(deploymentId, newTenantId);
        getSuspendedJobEntityManager().updateJobTenantIdForDeployment(deploymentId, newTenantId);
        getDeadLetterJobEntityManager().updateJobTenantIdForDeployment(deploymentId, newTenantId);
    }
    
    // 激活挂起的作业，使其恢复执行
    @Override
    public AbstractRuntimeJobEntity activateSuspendedJob(SuspendedJobEntity job) {
        if (configuration.getJobParentStateResolver().isSuspended(job)) {
            throw new FlowableIllegalArgumentException("Can not activate job "+ job.getId() +". Parent is suspended.");
        }
        return getJobManager().activateSuspendedJob(job);
    }

    // 将作业移入挂起队列
    @Override
    public SuspendedJobEntity moveJobToSuspendedJob(AbstractRuntimeJobEntity job) {
        return getJobManager().moveJobToSuspendedJob(job);
    }

    // 将作业移入死信队列，标记为无法正常处理
    @Override
    public AbstractRuntimeJobEntity moveJobToDeadLetterJob(AbstractRuntimeJobEntity job) {
        return getJobManager().moveJobToDeadLetterJob(job);
    }

    // 创建作业
    @Override
    public JobEntity createJob() {
        return getJobEntityManager().create();
    }
    
    // 创建异步作业
    @Override
    public void createAsyncJob(JobEntity job, boolean isExclusive) {
        getJobManager().createAsyncJob(job, isExclusive);
    }

    // 创建异步作业
    @Override
    public void createAsyncJobNoTriggerAsyncExecutor(JobEntity job, boolean isExclusive) {
        getJobManager().createAsyncJob(job, isExclusive);
        job.setLockExpirationTime(null);
        job.setLockOwner(null);
    }

    // 插入作业记录到数据库
    @Override
    public void insertJob(JobEntity job) {
        getJobEntityManager().insert(job);
    }

    // 创建外部工作者作业
    @Override
    public ExternalWorkerJobEntity createExternalWorkerJob() {
        return getExternalWorkerJobEntityManager().create();
    }

    // 插入外部工作者作业记录到数据库
    @Override
    public void insertExternalWorkerJob(ExternalWorkerJobEntity job) {
        getExternalWorkerJobEntityManager().insert(job);
    }

    // 创建死信作业
    @Override
    public DeadLetterJobEntity createDeadLetterJob() {
        return getDeadLetterJobEntityManager().create();
    }

    // 插入死信作业记录到数据库
    @Override
    public void insertDeadLetterJob(DeadLetterJobEntity deadLetterJob) {
        getDeadLetterJobEntityManager().insert(deadLetterJob);
    }

    // 更新作业
    @Override
    public void updateJob(JobEntity job) {
        getJobEntityManager().update(job);
    }

    // 删除作业
    @Override
    public void deleteJob(String jobId) {
        getJobEntityManager().delete(jobId);
    }

    // 删除作业
    @Override
    public void deleteJob(JobEntity job) {
        getJobEntityManager().delete(job);
    }

    // 根据执行实例ID删除关联记录
    @Override
    public void deleteJobsByExecutionId(String executionId) {
        JobEntityManager jobEntityManager = getJobEntityManager();
        Collection<JobEntity> jobsForExecution = jobEntityManager.findJobsByExecutionId(executionId);
        if (jobsForExecution.isEmpty()) {
            return;
        }

        InternalJobManager internalJobManager = configuration.getInternalJobManager();
        FlowableEventDispatcher eventDispatcher = getEventDispatcher();
        boolean eventDispatcherEnabled = eventDispatcher != null && eventDispatcher.isEnabled();
        for (JobEntity job : jobsForExecution) {
            if (internalJobManager != null) {
                internalJobManager.handleJobDelete(job);
            }

            deleteByteArrayRef(job.getExceptionByteArrayRef());
            deleteByteArrayRef(job.getCustomValuesByteArrayRef());

            if (eventDispatcherEnabled) {
                eventDispatcher.dispatchEvent(FlowableJobEventBuilder.createEntityEvent(
                        FlowableEngineEventType.ENTITY_DELETED, job), configuration.getEngineName());
                eventDispatcher.dispatchEvent(FlowableJobEventBuilder.createEntityEvent(
                        FlowableEngineEventType.JOB_CANCELED, job), configuration.getEngineName());
            }
        }

        jobEntityManager.deleteJobsByExecutionId(executionId);
    }
    
    // 根据执行实例ID删除关联记录
    @Override
    public void deleteSuspendedJobsByExecutionId(String executionId) {
        SuspendedJobEntityManager suspendedJobEntityManager = getSuspendedJobEntityManager();
        Collection<SuspendedJobEntity> suspendedJobsForExecution = suspendedJobEntityManager.findJobsByExecutionId(executionId);
        for (SuspendedJobEntity job : suspendedJobsForExecution) {
            suspendedJobEntityManager.delete(job);
            if (getEventDispatcher() != null && getEventDispatcher().isEnabled()) {
                getEventDispatcher().dispatchEvent(FlowableJobEventBuilder.createEntityEvent(
                        FlowableEngineEventType.JOB_CANCELED, job), configuration.getEngineName());
            }
        }
    }
    
    // 根据执行实例ID删除关联记录
    @Override
    public void deleteDeadLetterJobsByExecutionId(String executionId) {
        DeadLetterJobEntityManager deadLetterJobEntityManager = getDeadLetterJobEntityManager();
        Collection<DeadLetterJobEntity> deadLetterJobsForExecution = deadLetterJobEntityManager.findJobsByExecutionId(executionId);
        for (DeadLetterJobEntity job : deadLetterJobsForExecution) {
            deadLetterJobEntityManager.delete(job);
            if (getEventDispatcher() != null && getEventDispatcher().isEnabled()) {
                getEventDispatcher().dispatchEvent(FlowableJobEventBuilder.createEntityEvent(
                        FlowableEngineEventType.JOB_CANCELED, job), configuration.getEngineName());
            }
        }
    }

    // 删除关联的字节数组引用
    protected void deleteByteArrayRef(ByteArrayRef jobByteArrayRef) {
        if (jobByteArrayRef != null) {
            jobByteArrayRef.delete(configuration.getEngineName());
        }
    }

}
