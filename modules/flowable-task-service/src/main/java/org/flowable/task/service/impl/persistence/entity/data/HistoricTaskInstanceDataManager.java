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
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.service.impl.HistoricTaskInstanceQueryImpl;
import org.flowable.task.service.impl.persistence.entity.HistoricTaskInstanceEntity;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

/**
 * @author Joram Barrez
 */
public interface HistoricTaskInstanceDataManager extends DataManager<HistoricTaskInstanceEntity> {

    // 创建新的实体实例
    HistoricTaskInstanceEntity create(TaskEntity task);

    // 根据父任务ID查找子任务
    List<HistoricTaskInstanceEntity> findHistoricTasksByParentTaskId(String parentTaskId);
    
    // 根据父任务ID查找子任务
    List<String> findHistoricTaskIdsByParentTaskIds(Collection<String> parentTaskIds);

    // 根据流程实例ID查找关联记录
    List<HistoricTaskInstanceEntity> findHistoricTasksByProcessInstanceId(String processInstanceId);
    
    // 根据流程实例ID列表查找历史任务ID列表
    List<String> findHistoricTaskIdsForProcessInstanceIds(Collection<String> processInstanceIds);
    
    // 根据作用域ID列表和类型查找历史任务ID列表
    List<String> findHistoricTaskIdsForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType);

    // 根据查询条件查找记录
    long findHistoricTaskInstanceCountByQueryCriteria(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);

    // 根据查询条件查找记录
    List<HistoricTaskInstance> findHistoricTaskInstancesByQueryCriteria(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);

    // 根据查询条件查找记录
    List<HistoricTaskInstance> findHistoricTaskInstancesAndRelatedEntitiesByQueryCriteria(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);

    // 通过原生SQL查询记录
    List<HistoricTaskInstance> findHistoricTaskInstancesByNativeQuery(Map<String, Object> parameterMap);

    // 通过原生SQL查询记录
    long findHistoricTaskInstanceCountByNativeQuery(Map<String, Object> parameterMap);

    // 删除历史任务实例
    void deleteHistoricTaskInstances(HistoricTaskInstanceQueryImpl historicTaskInstanceQuery);
    
    // 批量删除记录
    void bulkDeleteHistoricTaskInstancesForIds(Collection<String> taskIds);
    
    // 删除历史任务实例中关联不存在的流程实例的记录
    void deleteHistoricTaskInstancesForNonExistingProcessInstances();
    
    // 删除历史任务实例中关联不存在的案例实例的记录
    void deleteHistoricTaskInstancesForNonExistingCaseInstances();
}
