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
package org.flowable.task.service.impl.persistence.entity.data;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.flowable.common.engine.impl.persistence.entity.data.DataManager;
import org.flowable.task.api.history.HistoricTaskLogEntry;
import org.flowable.task.service.impl.HistoricTaskLogEntryQueryImpl;
import org.flowable.task.service.impl.persistence.entity.HistoricTaskLogEntryEntity;

/**
 * author martin.grofcik
 */
public interface HistoricTaskLogEntryDataManager extends DataManager<HistoricTaskLogEntryEntity> {

    // 删除历史任务日志
    void deleteHistoricTaskLogEntry(long logEntryNumber);

    // 根据查询条件查找记录
    long findHistoricTaskLogEntriesCountByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery);

    // 根据查询条件查找记录
    List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery);

    // 通过原生SQL查询记录
    long findHistoricTaskLogEntriesCountByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery);

    // 通过原生SQL查询记录
    List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery);

    // 根据流程定义ID删除关联记录
    void deleteHistoricTaskLogEntriesByProcessDefinitionId(String processDefinitionId);

    // 根据条件删除历史任务日志
    void deleteHistoricTaskLogEntriesByScopeDefinitionId(String scopeType, String scopeDefinitionId);

    // 根据任务ID删除关联记录
    void deleteHistoricTaskLogEntriesByTaskId(String taskId);
    
    // 批量删除记录
    void bulkDeleteHistoricTaskLogEntriesForTaskIds(Collection<String> taskIds);
    
    // 删除历史任务日志中关联不存在的流程实例的记录
    void deleteHistoricTaskLogEntriesForNonExistingProcessInstances();
    
    // 删除历史任务日志中关联不存在的案例实例的记录
    void deleteHistoricTaskLogEntriesForNonExistingCaseInstances();
}
