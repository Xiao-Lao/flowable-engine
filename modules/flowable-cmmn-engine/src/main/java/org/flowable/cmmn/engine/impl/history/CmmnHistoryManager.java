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
package org.flowable.cmmn.engine.impl.history;

import java.util.Collection;
import java.util.Date;

import org.flowable.cmmn.api.repository.CaseDefinition;
import org.flowable.cmmn.engine.impl.persistence.entity.CaseInstanceEntity;
import org.flowable.cmmn.engine.impl.persistence.entity.MilestoneInstanceEntity;
import org.flowable.cmmn.engine.impl.persistence.entity.PlanItemInstanceEntity;
import org.flowable.entitylink.service.impl.persistence.entity.EntityLinkEntity;
import org.flowable.identitylink.service.impl.persistence.entity.IdentityLinkEntity;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.flowable.task.api.history.HistoricTaskLogEntryBuilder;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;
import org.flowable.variable.service.impl.persistence.entity.VariableInstanceEntity;

/**
 * @author Joram Barrez
 */
public interface CmmnHistoryManager {

    // 记录案例实例启动
    void recordCaseInstanceStart(CaseInstanceEntity caseInstanceEntity);

    // 记录案例实例结束
    void recordCaseInstanceEnd(CaseInstanceEntity caseInstanceEntity, String state, Date endTime);

    // 记录历史案例实例已重新激活
    void recordHistoricCaseInstanceReactivated(CaseInstanceEntity caseInstanceEntity);
    
    // 记录更新案例实例名称
    void recordUpdateCaseInstanceName(CaseInstanceEntity caseInstanceEntity, String name);

    // 记录更新业务键
    void recordUpdateBusinessKey(CaseInstanceEntity caseInstanceEntity, String businessKey);
    
    void recordUpdateBusinessStatus(CaseInstanceEntity caseInstanceEntity, String businessStatus);

    // 记录更新到期日
    void recordUpdateDueDate(CaseInstanceEntity caseInstanceEntity, Date dueDate);

    // 记录更新签收时间
    void recordUpdateClaimTime(CaseInstanceEntity caseInstanceEntity, Date claimTime, String claimedBy);

    void recordMilestoneReached(MilestoneInstanceEntity milestoneInstanceEntity);

    // 记录历史案例实例已删除
    void recordHistoricCaseInstanceDeleted(String caseInstanceId, String tenantId);
    
    // 记录批量删除历史案例实例
    void recordBulkDeleteHistoricCaseInstances(Collection<String> caseInstanceIds);

    // 记录身份关联已创建
    void recordIdentityLinkCreated(IdentityLinkEntity identityLink);

    // 记录身份关联已创建
    void recordIdentityLinkCreated(CaseInstanceEntity caseInstance, IdentityLinkEntity identityLink);

    // 记录身份关联已删除
    void recordIdentityLinkDeleted(IdentityLinkEntity identityLink);
    
    // 记录实体关联已创建
    void recordEntityLinkCreated(EntityLinkEntity entityLink);

    // 记录实体关联已删除
    void recordEntityLinkDeleted(EntityLinkEntity entityLink);

    // 记录变量创建
    void recordVariableCreate(VariableInstanceEntity variable, Date createTime);

    // 记录变量更新
    void recordVariableUpdate(VariableInstanceEntity variable, Date updateTime);

    void recordVariableRemoved(VariableInstanceEntity variable);

    // 记录任务已创建
    void recordTaskCreated(TaskEntity task);

    // 记录任务结束
    void recordTaskEnd(TaskEntity task, String userId, String deleteReason, Date endTime);

    // 记录任务信息变更
    void recordTaskInfoChange(TaskEntity taskEntity, Date changeTime);

    // 记录历史任务已删除
    void recordHistoricTaskDeleted(HistoricTaskInstance task);

    // 记录计划项实例已创建
    void recordPlanItemInstanceCreated(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已重新激活
    void recordPlanItemInstanceReactivated(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已更新
    void recordPlanItemInstanceUpdated(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例可用
    void recordPlanItemInstanceAvailable(PlanItemInstanceEntity planItemInstanceEntity);

    void recordPlanItemInstanceUnavailable(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已启用
    void recordPlanItemInstanceEnabled(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已禁用
    void recordPlanItemInstanceDisabled(PlanItemInstanceEntity planItemInstanceEntity);

    void recordPlanItemInstanceStarted(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已挂起
    void recordPlanItemInstanceSuspended(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已完成
    void recordPlanItemInstanceCompleted(PlanItemInstanceEntity planItemInstanceEntity);

    void recordPlanItemInstanceOccurred(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例已终止
    void recordPlanItemInstanceTerminated(PlanItemInstanceEntity planItemInstanceEntity);

    void recordPlanItemInstanceFailed(PlanItemInstanceEntity planItemInstanceEntity);

    // 记录计划项实例退出
    void recordPlanItemInstanceExit(PlanItemInstanceEntity planItemInstanceEntity);
    
    // 更新案例定义ID历史
    void updateCaseDefinitionIdInHistory(CaseDefinition caseDefinition, CaseInstanceEntity caseInstance);

    /**
     * Record historic user task log entry
     * @param taskLogEntryBuilder historic user task log entry description
     */
    void recordHistoricUserTaskLogEntry(HistoricTaskLogEntryBuilder taskLogEntryBuilder);

    /**
     * Delete historic user task log entry
     * @param logNumber log identifier
     */
    void deleteHistoricUserTaskLogEntry(long logNumber);
}
