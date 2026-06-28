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
package org.flowable.job.service;

import java.util.List;

import org.flowable.job.api.DeadLetterJobQuery;
import org.flowable.job.api.HistoryJobQuery;
import org.flowable.job.api.JobQuery;
import org.flowable.job.api.SuspendedJobQuery;
import org.flowable.job.api.TimerJobQuery;
import org.flowable.job.service.impl.persistence.entity.AbstractRuntimeJobEntity;
import org.flowable.job.service.impl.persistence.entity.DeadLetterJobEntity;
import org.flowable.job.service.impl.persistence.entity.ExternalWorkerJobEntity;
import org.flowable.job.service.impl.persistence.entity.JobEntity;
import org.flowable.job.service.impl.persistence.entity.SuspendedJobEntity;

/**
 * Service which provides access to jobs.
 * 
 * @author Tijs Rademakers
 */
public interface JobService {
    
    // 调度异步作业
    void scheduleAsyncJob(JobEntity job);
    
    // 创建作业查询对象
    JobQuery createJobQuery();

    // 创建定时作业查询对象
    TimerJobQuery createTimerJobQuery();

    // 创建挂起作业查询对象
    SuspendedJobQuery createSuspendedJobQuery();

    // 创建死信作业查询对象
    DeadLetterJobQuery createDeadLetterJobQuery();
    
    // 创建历史作业查询对象
    HistoryJobQuery createHistoryJobQuery();
    
    // 根据ID查找记录
    JobEntity findJobById(String jobId);
    
    // 根据执行实例ID查找关联记录
    List<JobEntity> findJobsByExecutionId(String executionId);
    
    // 根据执行实例ID查找关联记录
    List<SuspendedJobEntity> findSuspendedJobsByExecutionId(String executionId);
    
    // 根据执行实例ID查找关联记录
    List<DeadLetterJobEntity> findDeadLetterJobsByExecutionId(String executionId);

    // 根据执行实例ID查找关联记录
    List<ExternalWorkerJobEntity> findExternalWorkerJobsByExecutionId(String executionId);

    // 根据流程实例ID查找关联记录
    List<JobEntity> findJobsByProcessInstanceId(String processInstanceId);
    
    // 根据流程实例ID查找关联记录
    List<SuspendedJobEntity> findSuspendedJobsByProcessInstanceId(String processInstanceId);
    
    // 根据流程实例ID查找关联记录
    List<DeadLetterJobEntity> findDeadLetterJobsByProcessInstanceId(String processInstanceId);
    
    // 激活挂起的作业，使其恢复执行
    AbstractRuntimeJobEntity activateSuspendedJob(SuspendedJobEntity job);
    
    // 将作业移入挂起队列
    SuspendedJobEntity moveJobToSuspendedJob(AbstractRuntimeJobEntity job);
    
    // 将作业移入死信队列，标记为无法正常处理
    AbstractRuntimeJobEntity moveJobToDeadLetterJob(AbstractRuntimeJobEntity job);
    
    // 更新指定部署下所有记录的租户ID
    void updateAllJobTypesTenantIdForDeployment(String deploymentId, String newTenantId);
    
    // 创建异步作业
    void createAsyncJob(JobEntity job, boolean isExclusive);

    // 创建异步作业
    void createAsyncJobNoTriggerAsyncExecutor(JobEntity job, boolean isExclusive);
    
    // 创建作业
    JobEntity createJob();
    
    // 插入作业记录到数据库
    void insertJob(JobEntity job);

    // 创建外部工作者作业
    ExternalWorkerJobEntity createExternalWorkerJob();

    // 插入外部工作者作业记录到数据库
    void insertExternalWorkerJob(ExternalWorkerJobEntity job);
    
    // 创建死信作业
    DeadLetterJobEntity createDeadLetterJob();
    
    // 插入死信作业记录到数据库
    void insertDeadLetterJob(DeadLetterJobEntity deadLetterJob);
    
    // 更新作业
    void updateJob(JobEntity job);
    
    // 删除作业
    void deleteJob(String jobId);
    
    // 删除作业
    void deleteJob(JobEntity job);
    
    // 根据执行实例ID删除关联记录
    void deleteJobsByExecutionId(String executionId);
    
    // 根据执行实例ID删除关联记录
    void deleteSuspendedJobsByExecutionId(String executionId);
    
    // 根据执行实例ID删除关联记录
    void deleteDeadLetterJobsByExecutionId(String executionId);

}
