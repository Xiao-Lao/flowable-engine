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

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.flowable.cmmn.api.history.HistoricCaseInstance;
import org.flowable.cmmn.api.runtime.CaseInstance;
import org.flowable.cmmn.api.runtime.CaseInstanceQuery;
import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.variable.service.impl.persistence.entity.VariableInstanceEntity;

/**
 * @author Joram Barrez
 */
public interface CaseInstanceEntityManager extends EntityManager<CaseInstanceEntity> {

    // 创建案例实例查询
    CaseInstanceQuery createCaseInstanceQuery();

    CaseInstanceEntity create(HistoricCaseInstance historicCaseInstanceEntity, Map<String, VariableInstanceEntity> variables);

    // 查找案例实例案例定义ID
    List<CaseInstanceEntity> findCaseInstancesByCaseDefinitionId(String caseDefinitionId);

    // 查找条件
    List<CaseInstance> findByCriteria(CaseInstanceQuery query);

    // 查找变量条件
    List<CaseInstance> findWithVariablesByCriteria(CaseInstanceQuery query);

    // 统计条件数量
    long countByCriteria(CaseInstanceQuery query);

    // 执行删除操作
    void delete(String caseInstanceId, boolean cascade, String deleteReason);
    
    // 更新案例实例业务键
    void updateCaseInstanceBusinessKey(CaseInstanceEntity caseInstanceEntity, String businessKey);
    
    void updateCaseInstanceBusinessStatus(CaseInstanceEntity caseInstanceEntity, String businessStatus);

    // 更新案例实例到期日
    void updateCaseInstanceDueDate(CaseInstanceEntity caseInstanceEntity, Date dueDate);

    // 更新案例实例签收时间
    void updateCaseInstanceClaimTime(CaseInstanceEntity caseInstanceEntity, Date claimTime, String claimedBy);

    // 更新锁定时间
    void updateLockTime(String caseInstanceId, String lockOwner, Date lockTime);

    // 清除锁定时间
    void clearLockTime(String caseInstanceId);

    void clearAllLockTimes(String lockOwner);
}
