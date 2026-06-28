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
package org.flowable.task.service;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.flowable.common.engine.impl.AbstractEngineConfiguration;
import org.flowable.common.engine.impl.interceptor.CommandExecutor;
import org.flowable.task.api.TaskInfo;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.api.history.HistoricTaskLogEntryBuilder;
import org.flowable.task.api.history.HistoricTaskLogEntryQuery;
import org.flowable.task.api.history.NativeHistoricTaskLogEntryQuery;
import org.flowable.task.service.impl.HistoricTaskInstanceQueryImpl;
import org.flowable.task.service.impl.persistence.entity.HistoricTaskInstanceEntity;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

/**
 * Service which provides access to {@link HistoricTaskInstanceEntity}.
 * 
 * @author Tijs Rademakers
 * @author Joram Barrez
 */
public interface HistoricTaskService {

    HistoricTaskInstanceEntity getHistoricTask(String id);
    
    // 根据父任务ID查找子任务
    List<HistoricTaskInstanceEntity> findHistoricTasksByParentTaskId(String parentTaskId);
    
    // 根据父任务ID查找子任务
    List<String> findHistoricTaskIdsByParentTaskIds(Collection<String> parentTaskIds);
    
    // 根据流程实例ID查找关联记录
    List<HistoricTaskInstanceEntity> findHistoricTasksByProcessInstanceId(String processInstanceId);
    
    // 根据查询条件查找记录
    List<HistoricTaskInstance> findHistoricTaskInstancesByQueryCriteria(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);
    
    // 创建历史任务实例
    HistoricTaskInstanceEntity createHistoricTask();
    
    // 创建历史任务实例
    HistoricTaskInstanceEntity createHistoricTask(TaskEntity taskEntity);
    
    // 更新历史任务
    void updateHistoricTask(HistoricTaskInstanceEntity historicTaskInstanceEntity, boolean fireUpdateEvent);
    
    // 插入历史任务记录到数据库
    void insertHistoricTask(HistoricTaskInstanceEntity historicTaskInstanceEntity, boolean fireCreateEvent);
    
    // 删除历史任务
    void deleteHistoricTask(HistoricTaskInstanceEntity HistoricTaskInstance);
    
    // 记录任务的创建事件到历史
    HistoricTaskInstanceEntity recordTaskCreated(TaskEntity task);
    
    // 记录任务的结束事件到历史
    HistoricTaskInstanceEntity recordTaskEnd(TaskEntity task, String deleteReason, Date endTime);
    
    // 记录任务的信息变更到历史
    HistoricTaskInstanceEntity recordTaskInfoChange(TaskEntity taskEntity, Date changeTime, AbstractEngineConfiguration engineConfiguration);

    // 删除历史任务日志
    void deleteHistoricTaskLogEntry(long taskLogNumber);

    // 创建历史任务日志实例
    void createHistoricTaskLogEntry(HistoricTaskLogEntryBuilder historicTaskLogEntryBuilder);

    /**
     * Log new entry to the task log.
     *
     * @param taskInfo task to which add log entry
     * @param logEntryType log entry type
     * @param data log entry data
     */
    void addHistoricTaskLogEntry(TaskInfo taskInfo, String logEntryType, String data);

    // 创建历史任务日志查询对象
    HistoricTaskLogEntryQuery createHistoricTaskLogEntryQuery(CommandExecutor commandExecutor);

    // 创建原生历史任务日志查询对象
    NativeHistoricTaskLogEntryQuery createNativeHistoricTaskLogEntryQuery(CommandExecutor commandExecutor);

    // 根据流程定义删除历史任务日志
    void deleteHistoricTaskLogEntriesForProcessDefinition(String processDefinitionId);

    // 根据作用域定义删除历史任务日志
    void deleteHistoricTaskLogEntriesForScopeDefinition(String scopeType, String scopeDefinitionId);

    // 根据任务ID删除历史任务日志
    void deleteHistoricTaskLogEntriesForTaskId(String taskId);
    
    // 批量删除记录
    void bulkDeleteHistoricTaskLogEntriesForTaskIds(Collection<String> taskIds);
    
    // 删除历史任务日志中关联不存在的流程实例的记录
    void deleteHistoricTaskLogEntriesForNonExistingProcessInstances();
    
    // 删除历史任务日志中关联不存在的案例实例的记录
    void deleteHistoricTaskLogEntriesForNonExistingCaseInstances();
    
    // 删除历史任务实例
    void deleteHistoricTaskInstances(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);
    
    // 批量删除记录
    void bulkDeleteHistoricTaskInstances(Collection<String> taskIds);

    // 删除历史任务实例中关联不存在的流程实例的记录
    void deleteHistoricTaskInstancesForNonExistingProcessInstances();
    
    // 删除历史任务实例中关联不存在的案例实例的记录
    void deleteHistoricTaskInstancesForNonExistingCaseInstances();
}
