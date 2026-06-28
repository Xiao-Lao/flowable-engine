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
package org.flowable.cmmn.engine.impl.agenda;

import java.util.List;
import java.util.Map;

import org.flowable.cmmn.engine.impl.behavior.impl.ChildTaskActivityBehavior;
import org.flowable.cmmn.engine.impl.criteria.PlanItemLifeCycleEvent;
import org.flowable.cmmn.engine.impl.persistence.entity.CaseInstanceEntity;
import org.flowable.cmmn.engine.impl.persistence.entity.PlanItemInstanceEntity;
import org.flowable.cmmn.engine.interceptor.MigrationContext;
import org.flowable.cmmn.model.PlanItem;
import org.flowable.common.engine.api.delegate.BusinessError;
import org.flowable.common.engine.impl.agenda.Agenda;

/**
 * @author Joram Barrez
 */
public interface CmmnEngineAgenda extends Agenda {

    // 规划初始化计划模型操作
    void planInitPlanModelOperation(CaseInstanceEntity caseInstanceEntity);

    // 规划重新激活案例实例操作
    void planReactivateCaseInstanceOperation(CaseInstanceEntity caseInstanceEntity);

    // 规划重新激活计划模型操作
    void planReactivatePlanModelOperation(CaseInstanceEntity caseInstanceEntity, List<PlanItem> directlyReactivatedPlanItems);

    // 规划初始化阶段操作
    void planInitStageOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划创建计划项实例操作
    void planCreatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);
    
    // 规划创建计划项实例无评估操作
    void planCreatePlanItemInstanceWithoutEvaluationOperation(PlanItemInstanceEntity planItemInstanceEntity);

    void planCreateRepeatedPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划重新激活计划项实例操作
    void planReactivatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划创建计划项实例重复操作
    void planCreatePlanItemInstanceForRepetitionOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划发起计划项实例操作
    void planInitiatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划驳回计划项实例操作
    void planDismissPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划激活计划项实例操作
    void planActivatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId);

    // 规划评估激活计划项实例操作
    void planEvaluateToActivatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划启动计划项实例操作
    void planStartPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId);
    
    // 规划启动计划项实例操作
    void planStartPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId, ChildTaskActivityBehavior.VariableInfo childTaskVariableInfo);
    
    // 规划启动计划项实例操作
    void planStartPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId, MigrationContext migrationContext);
    
    // 规划启用计划项实例操作
    void planEnablePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId);

    // 规划激活异步计划项实例操作
    void planActivateAsyncPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String entryCriterionId);

    // 规划异步离开活跃计划项实例操作
    void planAsyncLeaveActivePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String transition, Map<String, String> transitionMetadata);

    // 规划禁用计划项实例操作
    void planDisablePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划完成计划项实例操作
    void planCompletePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划发生计划项实例操作
    void planOccurPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划退出计划项实例操作
    void planExitPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String exitCriterionId, String exitType, String exitEventType);

    // 规划挂起计划项实例操作
    void planSuspendPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);
    
    // 规划终止计划项实例操作
    void planTerminatePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, String exitType, String exitEventType);

    // 规划失败计划项实例操作
    void planFailPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划失败计划项实例操作
    void planFailPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity, BusinessError businessError);

    // 规划触发计划项实例操作
    void planTriggerPlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);
    
    // 规划变更计划项实例可用操作
    void planChangePlanItemInstanceToAvailableOperation(PlanItemInstanceEntity planItemInstanceEntity);
    
    // 规划恢复计划项实例操作
    void planResumePlanItemInstanceOperation(PlanItemInstanceEntity planItemInstanceEntity);

    // 规划完成案例实例操作
    void planCompleteCaseInstanceOperation(CaseInstanceEntity caseInstanceEntity);

    // 规划手动终止案例实例操作
    void planManualTerminateCaseInstanceOperation(String caseInstanceEntityId);

    // 规划终止案例实例操作
    void planTerminateCaseInstanceOperation(String caseInstanceEntityId, String exitCriterionId, String exitType, String exitEventType);

    // 规划评估条件操作
    void planEvaluateCriteriaOperation(String caseInstanceEntityId);
    
    // 规划评估条件操作
    void planEvaluateCriteriaOperation(String caseInstanceEntityId, boolean evaluateCaseInstanceComplete);

    // 规划评估条件操作
    void planEvaluateCriteriaOperation(String caseInstanceEntityId, PlanItemLifeCycleEvent lifeCycleEvent);
    
    // 规划评估条件操作
    void planEvaluateCriteriaOperation(String caseInstanceEntityId, MigrationContext migrationContext);
    
    // 规划评估变量事件监听器操作
    void planEvaluateVariableEventListenersOperation(String caseInstanceEntityId);

}
