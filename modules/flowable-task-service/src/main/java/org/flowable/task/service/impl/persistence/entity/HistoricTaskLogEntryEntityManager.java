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

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.task.api.history.HistoricTaskLogEntry;
import org.flowable.task.api.history.HistoricTaskLogEntryBuilder;
import org.flowable.task.service.impl.HistoricTaskLogEntryQueryImpl;

/**
 * @author martin.grofcik
 */
public interface HistoricTaskLogEntryEntityManager extends EntityManager<HistoricTaskLogEntryEntity> {

    // 删除历史任务日志
    void deleteHistoricTaskLogEntry(long logNr);

    // 创建历史任务日志实例
    void createHistoricTaskLogEntry(HistoricTaskLogEntryBuilder historicTaskLogEntryBuilder);

    // 根据查询条件查找记录
    List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery);

    // 根据查询条件查找记录
    long findHistoricTaskLogEntriesCountByQueryCriteria(HistoricTaskLogEntryQueryImpl taskLogEntryQuery);

    // 通过原生SQL查询记录
    List<HistoricTaskLogEntry> findHistoricTaskLogEntriesByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery);

    // 通过原生SQL查询记录
    long findHistoricTaskLogEntriesCountByNativeQueryCriteria(Map<String, Object> nativeHistoricTaskLogEntryQuery);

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
}
