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

import org.flowable.cmmn.api.history.HistoricPlanItemInstance;
import org.flowable.common.engine.impl.db.HasRevision;
import org.flowable.common.engine.impl.persistence.entity.Entity;
import org.flowable.variable.service.impl.persistence.entity.HistoricVariableInstanceEntity;

/**
 * @author Dennis Federico
 * @author Joram Barrez
 */
public interface HistoricPlanItemInstanceEntity extends Entity, HasRevision, HistoricPlanItemInstance {

    // 设置ID
    @Override
    void setId(String id);

    // 设置名称
    void setName(String name);

    // 设置状态
    void setState(String state);

    // 设置案例定义ID
    void setCaseDefinitionId(String caseDefinitionId);

    void setDerivedCaseDefinitionId(String derivedCaseDefinitionId);

    // 设置案例实例ID
    void setCaseInstanceId(String caseInstanceId);

    // 设置阶段实例ID
    void setStageInstanceId(String stageInstanceId);

    // 设置阶段
    void setStage(boolean isStage);

    // 设置元素ID
    void setElementId(String elementId);

    // 设置计划项定义ID
    void setPlanItemDefinitionId(String planItemDefinitionId);

    // 设置计划项定义类型
    void setPlanItemDefinitionType(String planItemDefinitionType);

    // 设置创建时间
    void setCreateTime(Date createTime);

    // 设置最后一个可用时间
    void setLastAvailableTime(Date availableTime);

    void setLastUnavailableTime(Date unavailableTime);

    // 设置最后一个已启用时间
    void setLastEnabledTime(Date enabledTime);

    // 设置最后一个已禁用时间
    void setLastDisabledTime(Date disabledTime);

    void setLastStartedTime(Date startedTime);

    // 设置最后一个已挂起时间
    void setLastSuspendedTime(Date suspendedTime);

    // 设置已完成时间
    void setCompletedTime(Date completedTime);

    void setOccurredTime(Date occurredTime);

    // 设置已终止时间
    void setTerminatedTime(Date terminatedTime);

    void setFailedTime(Date failedTime);

    // 设置退出时间
    void setExitTime(Date exitTime);

    void setEndedTime(Date endedTime);
    
    // 设置最后一个已更新时间
    void setLastUpdatedTime(Date lastUpdatedTime);

    // 设置启动用户ID
    void setStartUserId(String startUserId);

    // 设置办理人
    void setAssignee(String assignee);

    // 设置已完成
    void setCompletedBy(String completedBy);

    // 设置引用ID
    void setReferenceId(String referenceId);

    // 设置引用类型
    void setReferenceType(String referenceType);

    // 设置进入条件ID
    void setEntryCriterionId(String entryCriterionId);

    // 设置退出条件ID
    void setExitCriterionId(String exitCriterionId);
    
    // 设置表单键
    void setFormKey(String formKey);
    
    // 设置额外值
    void setExtraValue(String extraValue);
    
    void setShowInOverview(boolean showInOverview);

    // 设置租户ID
    void setTenantId(String tenantId);

    // 获取查询变量
    List<HistoricVariableInstanceEntity> getQueryVariables();
}
