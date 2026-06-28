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
import java.util.List;
import java.util.Map;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.variable.api.persistence.entity.VariableInstance;
import org.flowable.variable.service.InternalVariableInstanceQuery;
import org.flowable.variable.service.impl.VariableInstanceQueryImpl;

/**
 * @author Joram Barrez
 */
public interface VariableInstanceEntityManager extends EntityManager<VariableInstanceEntity> {

    /**
     * Creates a variable instance for the given tenant, name and value.
     *
     * @param name the name of the variable instance
     * @return the {@link VariableInstanceEntity} to be used
     */
    VariableInstanceEntity create(String name);

    /**
     * Inserts a variable instance with the given value.
     * @param variable the variable instance to insert
     * @param value the value to set
     * @param tenantId  the tenant id of the variable instance
     */
    void insertWithValue(VariableInstanceEntity variable, Object value, String tenantId);

    // 创建内部变量实例查询对象
    InternalVariableInstanceQuery createInternalVariableInstanceQuery();
    
    // 根据查询条件查找记录
    List<VariableInstance> findVariableInstancesByQueryCriteria(VariableInstanceQueryImpl variableInstanceQuery);
    
    // 根据查询条件查找记录
    long findVariableInstanceCountByQueryCriteria(VariableInstanceQueryImpl variableInstanceQuery);

    // 通过原生SQL查询记录
    List<VariableInstance> findVariableInstancesByNativeQuery(Map<String, Object> parameterMap);
    
    // 通过原生SQL查询记录
    long findVariableInstanceCountByNativeQuery(Map<String, Object> parameterMap);

    // 根据任务ID删除关联记录
    void deleteVariablesByTaskId(String taskId);

    // 根据执行实例ID删除关联记录
    void deleteVariablesByExecutionId(String executionId);
    
    // 根据作用域ID和类型删除关联记录
    void deleteByScopeIdAndScopeType(String scopeId, String scopeType);

    // 根据作用域ID和类型删除关联记录
    void deleteByScopeIdAndScopeTypes(String scopeId, Collection<String> scopeTypes);

    // 根据条件删除记录
    void deleteBySubScopeIdAndScopeTypes(String subScopeId, Collection<String> scopeTypes);

}