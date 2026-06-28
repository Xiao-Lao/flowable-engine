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

import org.flowable.job.service.impl.persistence.entity.AbstractRuntimeJobEntity;
import org.flowable.job.service.impl.persistence.entity.JobEntity;
import org.flowable.job.service.impl.persistence.entity.TimerJobEntity;

/**
 * Service which provides access to timer jobs.
 * 
 * @author Tijs Rademakers
 */
public interface TimerJobService {
    
    // 调度定时作业
    void scheduleTimerJob(TimerJobEntity timerJob);
    
    // 根据ID查找记录
    TimerJobEntity findTimerJobById(String jobId);
    
    // 根据执行实例ID查找关联记录
    List<TimerJobEntity> findTimerJobsByExecutionId(String executionId);
    
    // 根据流程实例ID查找关联记录
    List<TimerJobEntity> findTimerJobsByProcessInstanceId(String processInstanceId);
    
    // 根据类型和流程定义ID查找记录
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionId(String type, String processDefinitionId);
    
    // 根据组合条件查找作业
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyNoTenantId(String type, String processDefinitionKey);
    
    // 根据组合条件查找作业
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyAndTenantId(String type, String processDefinitionKey, String tenantId);
    
    // 将作业移入定时作业队列
    AbstractRuntimeJobEntity moveJobToTimerJob(JobEntity job);
    
    // 创建定时作业
    TimerJobEntity createTimerJob();
    
    // 插入定时作业记录到数据库
    void insertTimerJob(TimerJobEntity timerJob);
    
    // 删除定时作业
    void deleteTimerJob(TimerJobEntity timerJob);
    
    // 根据执行实例ID删除关联记录
    void deleteTimerJobsByExecutionId(String executionId);
}
