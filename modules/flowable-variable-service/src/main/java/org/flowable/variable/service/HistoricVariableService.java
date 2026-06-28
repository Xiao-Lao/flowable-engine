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
package org.flowable.variable.service;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.flowable.variable.api.history.HistoricVariableInstance;
import org.flowable.variable.service.impl.HistoricVariableInstanceQueryImpl;
import org.flowable.variable.service.impl.persistence.entity.HistoricVariableInstanceEntity;
import org.flowable.variable.service.impl.persistence.entity.VariableInstanceEntity;

/**
 * Service which provides access to historic variables.
 * 
 * @author Tijs Rademakers
 * @author Joram Barrez
 */
public interface HistoricVariableService {
    
    HistoricVariableInstanceEntity getHistoricVariableInstance(String id);
    
    // 创建历史变量实例
    HistoricVariableInstanceEntity createHistoricVariableInstance();
    
    // 根据查询条件查找记录
    List<HistoricVariableInstance> findHistoricVariableInstancesByQueryCriteria(HistoricVariableInstanceQueryImpl query);
    
    // 插入历史变量实例记录到数据库
    void insertHistoricVariableInstance(HistoricVariableInstanceEntity variable);
    
    // 创建并插入实体到数据库
    HistoricVariableInstanceEntity createAndInsert(VariableInstanceEntity variable, Date createTime);

    // 记录变量Update事件
    void recordVariableUpdate(VariableInstanceEntity variableInstanceEntity, Date updateTime);

    // 记录变量Removed事件
    void recordVariableRemoved(VariableInstanceEntity variableInstanceEntity);
    
    // 删除历史变量实例
    void deleteHistoricVariableInstance(HistoricVariableInstanceEntity historicVariable);
    
    // 根据流程实例ID删除关联记录
    void deleteHistoricVariableInstancesByProcessInstanceId(String processInstanceId);
    
    // 根据任务ID删除关联记录
    void deleteHistoricVariableInstancesByTaskId(String taskId);
    
    // 批量删除记录
    void bulkDeleteHistoricVariableInstancesByProcessInstanceIds(Collection<String> processInstanceIds);
    
    // 批量删除记录
    void bulkDeleteHistoricVariableInstancesByTaskIds(Collection<String> taskIds);
    
    // 删除历史变量实例中关联不存在的流程实例的记录
    void deleteHistoricVariableInstancesForNonExistingProcessInstances();
    
    // 删除历史变量实例中关联不存在的案例实例的记录
    void deleteHistoricVariableInstancesForNonExistingCaseInstances();
}
