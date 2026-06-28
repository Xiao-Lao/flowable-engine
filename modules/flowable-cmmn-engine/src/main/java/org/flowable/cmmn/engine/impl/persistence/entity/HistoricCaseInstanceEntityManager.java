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
package org.flowable.cmmn.engine.impl.persistence.entity;

import java.util.Collection;
import java.util.List;

import org.flowable.cmmn.api.history.HistoricCaseInstance;
import org.flowable.cmmn.api.history.HistoricCaseInstanceQuery;
import org.flowable.cmmn.api.runtime.CaseInstance;
import org.flowable.cmmn.engine.impl.history.HistoricCaseInstanceQueryImpl;
import org.flowable.common.engine.impl.persistence.entity.EntityManager;

/**
 * @author Joram Barrez
 */
public interface HistoricCaseInstanceEntityManager extends EntityManager<HistoricCaseInstanceEntity> {

    HistoricCaseInstanceEntity create(CaseInstance caseInstance);
    
    // 创建历史案例实例查询
    HistoricCaseInstanceQuery createHistoricCaseInstanceQuery();
    
    // 查找历史案例实例案例定义ID
    List<HistoricCaseInstanceEntity> findHistoricCaseInstancesByCaseDefinitionId(String caseDefinitionId);
    
    // 查找历史案例实例ID列表父级ID列表
    List<String> findHistoricCaseInstanceIdsByParentIds(Collection<String> caseInstanceIds);
    
    // 查找条件
    List<HistoricCaseInstance> findByCriteria(HistoricCaseInstanceQuery query);

    // 查找变量查询条件
    List<HistoricCaseInstance> findWithVariablesByQueryCriteria(HistoricCaseInstanceQuery query);
    
    // 查找ID列表条件
    List<HistoricCaseInstance> findIdsByCriteria(HistoricCaseInstanceQuery query);

    // 统计条件数量
    long countByCriteria(HistoricCaseInstanceQuery query);
    
    // 删除历史案例实例
    void deleteHistoricCaseInstances(HistoricCaseInstanceQueryImpl historicCaseInstanceQuery);
    
    // 批量删除历史案例实例
    void bulkDeleteHistoricCaseInstances(Collection<String> caseInstanceIds);
}