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

import org.flowable.common.engine.impl.persistence.entity.AbstractServiceEngineEntityManager;
import org.flowable.common.engine.impl.persistence.entity.ByteArrayRef;
import org.flowable.variable.api.persistence.entity.VariableInstance;
import org.flowable.variable.service.InternalVariableInstanceQuery;
import org.flowable.variable.service.VariableServiceConfiguration;
import org.flowable.variable.service.impl.InternalVariableInstanceQueryImpl;
import org.flowable.variable.service.impl.VariableInstanceQueryImpl;
import org.flowable.variable.service.impl.persistence.entity.data.VariableInstanceDataManager;

/**
 * @author Tom Baeyens
 * @author Joram Barrez
 * @author Saeid Mirzaei
 */
public class VariableInstanceEntityManagerImpl
    extends AbstractServiceEngineEntityManager<VariableServiceConfiguration, VariableInstanceEntity, VariableInstanceDataManager>
    implements VariableInstanceEntityManager {

    public VariableInstanceEntityManagerImpl(VariableServiceConfiguration variableServiceConfiguration, VariableInstanceDataManager variableInstanceDataManager) {
        super(variableServiceConfiguration, variableServiceConfiguration.getEngineName(), variableInstanceDataManager);
    }

    // 创建新的实体实例
    @Override
    public VariableInstanceEntity create(String name) {
        VariableInstanceEntity variableInstance = create();
        variableInstance.setName(name);
        return variableInstance;
    }

    // 插入With值记录到数据库
    @Override
    public void insertWithValue(VariableInstanceEntity variable, Object value, String tenantId) {
        getServiceConfiguration().getVariableInstanceValueModifier().setVariableValue(variable, value, tenantId);
        insert(variable);
    }

    // 创建内部变量实例查询对象
    @Override
    public InternalVariableInstanceQuery createInternalVariableInstanceQuery() {
        return new InternalVariableInstanceQueryImpl(dataManager);
    }
    
    // 根据查询条件查找记录
    @Override
    public long findVariableInstanceCountByQueryCriteria(VariableInstanceQueryImpl variableInstanceQuery) {
        return dataManager.findVariableInstanceCountByQueryCriteria(variableInstanceQuery);
    }

    // 根据查询条件查找记录
    @Override
    public List<VariableInstance> findVariableInstancesByQueryCriteria(VariableInstanceQueryImpl variableInstanceQuery) {
        return dataManager.findVariableInstancesByQueryCriteria(variableInstanceQuery);
    }
    
    // 通过原生SQL查询记录
    @Override
    public List<VariableInstance> findVariableInstancesByNativeQuery(Map<String, Object> parameterMap) {
        return dataManager.findVariableInstancesByNativeQuery(parameterMap);
    }

    // 通过原生SQL查询记录
    @Override
    public long findVariableInstanceCountByNativeQuery(Map<String, Object> parameterMap) {
        return dataManager.findVariableInstanceCountByNativeQuery(parameterMap);
    }
    // 执行删除操作
    @Override
    public void delete(VariableInstanceEntity entity, boolean fireDeleteEvent) {
        super.delete(entity, false);
        ByteArrayRef byteArrayRef = entity.getByteArrayRef();
        if (byteArrayRef != null) {
            byteArrayRef.delete(serviceConfiguration.getEngineName());
        }
        entity.setDeleted(true);
    }

    // 根据任务ID删除关联记录
    @Override
    public void deleteVariablesByTaskId(String taskId) {
        dataManager.deleteVariablesByTaskId(taskId);
    }
    
    // 根据执行实例ID删除关联记录
    @Override
    public void deleteVariablesByExecutionId(String executionId) {
        dataManager.deleteVariablesByExecutionId(executionId);
    }
    
    // 根据作用域ID和类型删除关联记录
    @Override
    public void deleteByScopeIdAndScopeType(String scopeId, String scopeType) {
        dataManager.deleteByScopeIdAndScopeType(scopeId, scopeType);
    }

    // 根据作用域ID和类型删除关联记录
    @Override
    public void deleteByScopeIdAndScopeTypes(String scopeId, Collection<String> scopeTypes) {
        dataManager.deleteByScopeIdAndScopeTypes(scopeId, scopeTypes);
    }

    // 根据条件删除记录
    @Override
    public void deleteBySubScopeIdAndScopeTypes(String subScopeId, Collection<String> scopeTypes) {
        dataManager.deleteBySubScopeIdAndScopeTypes(subScopeId, scopeTypes);
    }
}
