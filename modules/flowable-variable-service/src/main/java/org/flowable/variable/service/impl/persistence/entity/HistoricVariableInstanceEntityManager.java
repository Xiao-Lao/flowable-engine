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
package org.flowable.variable.service.impl.persistence.entity;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.variable.api.history.HistoricVariableInstance;
import org.flowable.variable.service.impl.HistoricVariableInstanceQueryImpl;

/**
 * @author Joram Barrez
 */
public interface HistoricVariableInstanceEntityManager extends EntityManager<HistoricVariableInstanceEntity> {

    // 创建新的实体实例
    HistoricVariableInstanceEntity create(VariableInstanceEntity variableInstance, Date createTime);

    // 创建并插入实体到数据库
    HistoricVariableInstanceEntity createAndInsert(VariableInstanceEntity variableInstance, Date createTime);

    // 复制变量字段s属性
    void copyVariableFields(HistoricVariableInstanceEntity historicVariableInstance, VariableInstanceEntity variableInstance, Date updateTime);

    // 复制变量值属性
    void copyVariableValue(HistoricVariableInstanceEntity historicVariableInstance, VariableInstanceEntity variableInstance, Date updateTime);

    // 根据查询条件查找记录
    List<HistoricVariableInstance> findHistoricVariableInstancesByQueryCriteria(HistoricVariableInstanceQueryImpl historicProcessVariableQuery);

    // 根据变量实例ID查找历史变量实例
    HistoricVariableInstanceEntity findHistoricVariableInstanceByVariableInstanceId(String variableInstanceId);
    
    // 根据流程实例ID查找关联记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesByProcessInstanceId(String processInstanceId);

    // 根据流程实例ID查找关联记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesByProcessInstanceId(String processInstanceId, Collection<String> variableNames);

    // 根据任务ID查找关联记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesByTaskId(String taskId);

    // 根据作用域ID和作用域类型查找记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesByScopeIdAndScopeType(String scopeId, String scopeType);

    // 根据作用域ID和作用域类型查找记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesByScopeIdAndScopeType(String scopeId, String scopeType, Collection<String> variableNames);

    // 根据子作用域ID和作用域类型查找记录
    List<HistoricVariableInstanceEntity> findHistoricalVariableInstancesBySubScopeIdAndScopeType(String subScopeId, String scopeType);

    // 根据查询条件查找记录
    long findHistoricVariableInstanceCountByQueryCriteria(HistoricVariableInstanceQueryImpl historicProcessVariableQuery);

    // 通过原生SQL查询记录
    List<HistoricVariableInstance> findHistoricVariableInstancesByNativeQuery(Map<String, Object> parameterMap);

    // 通过原生SQL查询记录
    long findHistoricVariableInstanceCountByNativeQuery(Map<String, Object> parameterMap);

    // 根据任务ID删除关联记录
    void deleteHistoricVariableInstancesByTaskId(String taskId);

    // 根据流程实例ID删除关联记录
    void deleteHistoricVariableInstanceByProcessInstanceId(String historicProcessInstanceId);
    
    // 批量删除记录
    void bulkDeleteHistoricVariableInstancesByProcessInstanceIds(Collection<String> processInstanceIds);
    
    // 批量删除记录
    void bulkDeleteHistoricVariableInstancesByTaskIds(Collection<String> taskIds);
    
    // 批量删除记录
    void bulkDeleteHistoricVariableInstancesByScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType);

    // 删除历史变量实例中关联不存在的流程实例的记录
    void deleteHistoricVariableInstancesForNonExistingProcessInstances();
    
    // 删除历史变量实例中关联不存在的案例实例的记录
    void deleteHistoricVariableInstancesForNonExistingCaseInstances();
}