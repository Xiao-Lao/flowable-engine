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

import org.flowable.cmmn.api.runtime.CaseInstance;
import org.flowable.common.engine.impl.db.HasRevision;
import org.flowable.common.engine.impl.persistence.entity.Entity;
import org.flowable.variable.api.delegate.VariableScope;
import org.flowable.variable.service.impl.persistence.entity.VariableInstanceEntity;

/**
 * @author Joram Barrez
 */
public interface CaseInstanceEntity extends Entity, EntityWithSentryPartInstances, VariableScope, HasRevision, PlanItemInstanceContainer, CaseInstance {

    // 设置业务键
    void setBusinessKey(String businessKey);
    void setBusinessStatus(String businessStatus);
    // 设置名称
    void setName(String name);
    // 设置父级ID
    void setParentId(String parentId);
    // 设置案例定义ID
    void setCaseDefinitionId(String caseDefinitionId);
    // 设置案例定义键
    void setCaseDefinitionKey(String caseDefinitionKey);
    // 设置案例定义名称
    void setCaseDefinitionName(String caseDefinitionName);
    // 设置案例定义版本
    void setCaseDefinitionVersion(Integer caseDefinitionVersion);
    // 设置案例定义部署ID
    void setCaseDefinitionDeploymentId(String caseDefinitionDeploymentId);
    // 设置状态
    void setState(String state);
    // 设置启动时间
    void setStartTime(Date startTime);
    // 设置启动用户ID
    void setStartUserId(String startUserId);
    void setLastReactivationTime(Date lastReactivationTime);
    void setLastReactivationUserId(String lastReactivationUserId);
    // 设置回调ID
    void setCallbackId(String callbackId);
    // 设置回调类型
    void setCallbackType(String callbackType);
    // 设置引用ID
    void setReferenceId(String referenceId);
    // 设置引用类型
    void setReferenceType(String referenceType);
    void setCompletable(boolean completable);
    // 设置租户ID
    void setTenantId(String tenantId);

    // 获取到期日
    Date getDueDate();
    // 设置到期日
    void setDueDate(Date dueDate);

    // 获取签收时间
    Date getClaimTime();
    // 设置签收时间
    void setClaimTime(Date claimTime);

    String getClaimedBy();
    void setClaimedBy(String claimedBy);

    // 获取锁定时间
    Date getLockTime();
    // 设置锁定时间
    void setLockTime(Date lockTime);

    // 获取锁定所有者
    String getLockOwner();
    // 设置锁定所有者
    void setLockOwner(String lockOwner);

    // 获取查询变量
    List<VariableInstanceEntity> getQueryVariables();
}
