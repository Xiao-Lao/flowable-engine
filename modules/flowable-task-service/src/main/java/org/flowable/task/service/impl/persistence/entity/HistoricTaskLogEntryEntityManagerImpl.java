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
package org.flowable.task.service.impl.persistence.entity;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.flowable.task.api.history.HistoricTaskLogEntry;
import org.flowable.task.api.history.HistoricTaskLogEntryBuilder;
import org.flowable.task.service.TaskServiceConfiguration;
import org.flowable.task.service.impl.HistoricTaskLogEntryQueryImpl;
import org.flowable.task.service.impl.persistence.entity.data.HistoricTaskLogEntryDataManager;

/**
 * @author martin.grofcik
 */
public class HistoricTaskLogEntryEntityManagerImpl
    extends AbstractTaskServiceEntityManager<HistoricTaskLogEntryEntity, HistoricTaskLogEntryDataManager>
    implements HistoricTaskLogEntryEntityManager {

    public HistoricTaskLogEntryEntityManagerImpl(TaskServiceConfiguration taskServiceConfiguration, HistoricTaskLogEntryDataManager taskLogDataManager) {
        super(taskServiceConfiguration, taskLogDataManager);
    }

    // 根据查询条件查找记录
    @Override
    public List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery) {
        return getDataManager().findHistoricTaskLogEntriesByQueryCriteria(taskLogEntryQuery);
    }

    // 根据查询条件查找记录
    @Override
    public long findHistoricTaskLogEntriesCountByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery) {
        return getDataManager().findHistoricTaskLogEntriesCountByQueryCriteria(taskLogEntryQuery);
    }

    // 通过原生SQL查询记录
    @Override
    public List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery) {
        return getDataManager().findHistoricTaskLogEntriesByNativeQueryCriteria(nativeHistoricTaskLogEntryQuery);
    }
    // 通过原生SQL查询记录
    @Override
    public long findHistoricTaskLogEntriesCountByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery) {
        return getDataManager().findHistoricTaskLogEntriesCountByNativeQueryCriteria(nativeHistoricTaskLogEntryQuery);
    }

    // 删除历史任务日志
    @Override
    public void deleteHistoricTaskLogEntry(long logNr) {
        getDataManager().deleteHistoricTaskLogEntry(logNr);
    }

    // 根据流程定义删除历史任务日志
    @Override
    public void deleteHistoricTaskLogEntriesForProcessDefinition(String processDefinitionId) {
        getDataManager().deleteHistoricTaskLogEntriesByProcessDefinitionId(processDefinitionId);
    }

    // 根据作用域定义删除历史任务日志
    @Override
    public void deleteHistoricTaskLogEntriesForScopeDefinition(String scopeType, String scopeDefinitionId) {
        getDataManager().deleteHistoricTaskLogEntriesByScopeDefinitionId(scopeType, scopeDefinitionId);
    }

    // 根据任务ID删除历史任务日志
    @Override
    public void deleteHistoricTaskLogEntriesForTaskId(String taskId) {
        getDataManager().deleteHistoricTaskLogEntriesByTaskId(taskId);
    }
    
    // 批量删除记录
    @Override
    public void bulkDeleteHistoricTaskLogEntriesForTaskIds(Collection<String> taskIds) {
        getDataManager().bulkDeleteHistoricTaskLogEntriesForTaskIds(taskIds);
    }

    // 删除历史任务日志中关联不存在的流程实例的记录
    @Override
    public void deleteHistoricTaskLogEntriesForNonExistingProcessInstances() {
        getDataManager().deleteHistoricTaskLogEntriesForNonExistingProcessInstances();
    }
    
    // 删除历史任务日志中关联不存在的案例实例的记录
    @Override
    public void deleteHistoricTaskLogEntriesForNonExistingCaseInstances() {
        getDataManager().deleteHistoricTaskLogEntriesForNonExistingCaseInstances();
    }

    // 创建历史任务日志实例
    @Override
    public void createHistoricTaskLogEntry(HistoricTaskLogEntryBuilder historicTaskLogEntryBuilder) {
        HistoricTaskLogEntryEntity historicTaskLogEntryEntity = getDataManager().create();
        historicTaskLogEntryEntity.setUserId(historicTaskLogEntryBuilder.getUserId());
        historicTaskLogEntryEntity.setTimeStamp(historicTaskLogEntryBuilder.getTimeStamp());
        historicTaskLogEntryEntity.setTaskId(historicTaskLogEntryBuilder.getTaskId());
        historicTaskLogEntryEntity.setTenantId(historicTaskLogEntryBuilder.getTenantId());
        historicTaskLogEntryEntity.setProcessInstanceId(historicTaskLogEntryBuilder.getProcessInstanceId());
        historicTaskLogEntryEntity.setProcessDefinitionId(historicTaskLogEntryBuilder.getProcessDefinitionId());
        historicTaskLogEntryEntity.setExecutionId(historicTaskLogEntryBuilder.getExecutionId());
        historicTaskLogEntryEntity.setScopeId(historicTaskLogEntryBuilder.getScopeId());
        historicTaskLogEntryEntity.setScopeDefinitionId(historicTaskLogEntryBuilder.getScopeDefinitionId());
        historicTaskLogEntryEntity.setSubScopeId(historicTaskLogEntryBuilder.getSubScopeId());
        historicTaskLogEntryEntity.setScopeType(historicTaskLogEntryBuilder.getScopeType());

        historicTaskLogEntryEntity.setType(historicTaskLogEntryBuilder.getType());
        historicTaskLogEntryEntity.setData(historicTaskLogEntryBuilder.getData());
        getDataManager().insert(historicTaskLogEntryEntity);
    }

}
