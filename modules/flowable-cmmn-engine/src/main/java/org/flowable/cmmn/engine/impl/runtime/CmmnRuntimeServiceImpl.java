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
package org.flowable.cmmn.engine.impl.runtime;

import java.util.Collection;
import java.util.Date;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.flowable.cmmn.api.CmmnRuntimeService;
import org.flowable.cmmn.api.StageResponse;
import org.flowable.cmmn.api.runtime.CaseInstance;
import org.flowable.cmmn.api.runtime.CaseInstanceBuilder;
import org.flowable.cmmn.api.runtime.CaseInstanceUpdateBuilder;
import org.flowable.cmmn.api.runtime.CaseInstanceQuery;
import org.flowable.cmmn.api.runtime.CaseInstanceStartEventSubscriptionBuilder;
import org.flowable.cmmn.api.runtime.CaseInstanceStartEventSubscriptionDeletionBuilder;
import org.flowable.cmmn.api.runtime.CaseInstanceStartEventSubscriptionModificationBuilder;
import org.flowable.cmmn.api.runtime.ChangePlanItemStateBuilder;
import org.flowable.cmmn.api.runtime.GenericEventListenerInstanceQuery;
import org.flowable.cmmn.api.runtime.IntentEventListenerInstanceQuery;
import org.flowable.cmmn.api.runtime.MilestoneInstanceQuery;
import org.flowable.cmmn.api.runtime.PlanItemInstanceQuery;
import org.flowable.cmmn.api.runtime.PlanItemInstanceTransitionBuilder;
import org.flowable.cmmn.api.runtime.SignalEventListenerInstanceQuery;
import org.flowable.cmmn.api.runtime.UserEventListenerInstanceQuery;
import org.flowable.cmmn.api.runtime.VariableInstanceQuery;
import org.flowable.cmmn.engine.CmmnEngineConfiguration;
import org.flowable.cmmn.engine.impl.cmd.AddEventListenerCommand;
import org.flowable.cmmn.engine.impl.cmd.AddIdentityLinkForCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.BulkDeleteCaseInstancesCmd;
import org.flowable.cmmn.engine.impl.cmd.CaseInstanceClaimCmd;
import org.flowable.cmmn.engine.impl.cmd.BulkTerminateCaseInstancesCmd;
import org.flowable.cmmn.engine.impl.cmd.ChangePlanItemStateCmd;
import org.flowable.cmmn.engine.impl.cmd.CompleteCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.CompleteStagePlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.DeleteCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.DeleteCaseInstanceStartEventSubscriptionCmd;
import org.flowable.cmmn.engine.impl.cmd.DeleteIdentityLinkForCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.DisablePlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.DispatchEventCommand;
import org.flowable.cmmn.engine.impl.cmd.EnablePlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.EvaluateCriteriaCmd;
import org.flowable.cmmn.engine.impl.cmd.GetCaseVariableInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetCaseVariableInstancesCmd;
import org.flowable.cmmn.engine.impl.cmd.GetEntityLinkChildrenForCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetEntityLinkChildrenWithSameRootAsCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetEntityLinkParentsForCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetIdentityLinksForCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetIdentityLinksForPlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetLocalVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.GetLocalVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.GetPlanItemVariableInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.GetPlanItemVariableInstancesCmd;
import org.flowable.cmmn.engine.impl.cmd.GetStageOverviewCmd;
import org.flowable.cmmn.engine.impl.cmd.GetStartFormModelCmd;
import org.flowable.cmmn.engine.impl.cmd.GetVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.GetVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.HasCaseInstanceVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.HasPlanItemInstanceVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.ModifyCaseInstanceStartEventSubscriptionCmd;
import org.flowable.cmmn.engine.impl.cmd.RegisterCaseInstanceStartEventSubscriptionCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveCaseInstanceAssigneeCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveCaseInstanceOwnerCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveEventListenerCommand;
import org.flowable.cmmn.engine.impl.cmd.RemoveLocalVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveLocalVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.RemoveVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceAssigneeCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceBusinessKeyCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceDueDateCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceBusinessStatusCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceNameCmd;
import org.flowable.cmmn.engine.impl.cmd.UpdateCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.SetCaseInstanceOwnerCmd;
import org.flowable.cmmn.engine.impl.cmd.SetLocalVariableAsyncCmd;
import org.flowable.cmmn.engine.impl.cmd.SetLocalVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.SetLocalVariablesAsyncCmd;
import org.flowable.cmmn.engine.impl.cmd.SetLocalVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.SetVariableAsyncCmd;
import org.flowable.cmmn.engine.impl.cmd.SetVariableCmd;
import org.flowable.cmmn.engine.impl.cmd.SetVariablesAsyncCmd;
import org.flowable.cmmn.engine.impl.cmd.SetVariablesCmd;
import org.flowable.cmmn.engine.impl.cmd.StartCaseInstanceAsyncCmd;
import org.flowable.cmmn.engine.impl.cmd.StartCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.StartPlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.TerminateCaseInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.TerminatePlanItemInstanceCmd;
import org.flowable.cmmn.engine.impl.cmd.TriggerPlanItemInstanceCmd;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEventType;
import org.flowable.common.engine.api.delegate.event.FlowableEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEventListener;
import org.flowable.common.engine.impl.service.CommonEngineServiceImpl;
import org.flowable.entitylink.api.EntityLink;
import org.flowable.eventsubscription.api.EventSubscription;
import org.flowable.eventsubscription.api.EventSubscriptionQuery;
import org.flowable.eventsubscription.service.impl.EventSubscriptionQueryImpl;
import org.flowable.form.api.FormInfo;
import org.flowable.identitylink.api.IdentityLink;
import org.flowable.variable.api.persistence.entity.VariableInstance;

/**
 * @author Joram Barrez
 */
public class CmmnRuntimeServiceImpl extends CommonEngineServiceImpl<CmmnEngineConfiguration> implements CmmnRuntimeService {

    public CmmnRuntimeServiceImpl(CmmnEngineConfiguration engineConfiguration) {
        super(engineConfiguration);
    }

    // 创建案例实例构建器
    @Override
    public CaseInstanceBuilder createCaseInstanceBuilder() {
        return new CaseInstanceBuilderImpl(this);
    }

    // 创建案例实例更新构建器
    @Override
    public CaseInstanceUpdateBuilder createCaseInstanceUpdateBuilder(String caseInstanceId) {
        return new CaseInstanceUpdateBuilderImpl(this, caseInstanceId);
    }

    // 更新案例实例
    public void updateCaseInstance(CaseInstanceUpdateBuilderImpl builder) {
        commandExecutor.execute(new UpdateCaseInstanceCmd(builder));
    }

    // 创建计划项实例转换构建器
    @Override
    public PlanItemInstanceTransitionBuilder createPlanItemInstanceTransitionBuilder(String planItemInstanceId) {
        return new PlanItemInstanceTransitionBuilderImpl(commandExecutor, planItemInstanceId);
    }

    // 启动案例实例
    public CaseInstance startCaseInstance(CaseInstanceBuilder caseInstanceBuilder) {
        return commandExecutor.execute(new StartCaseInstanceCmd(caseInstanceBuilder));
    }
    
    // 启动案例实例异步
    public CaseInstance startCaseInstanceAsync(CaseInstanceBuilder caseInstanceBuilder) {
        return commandExecutor.execute(new StartCaseInstanceAsyncCmd(caseInstanceBuilder));
    }

    @Override
    public FormInfo getStartFormModel(String caseDefinitionId, String caseInstanceId) {
        return commandExecutor.execute(new GetStartFormModelCmd(caseDefinitionId, caseInstanceId));
    }

    // 触发计划项实例
    @Override 
    public void triggerPlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new TriggerPlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 启用计划项实例
    @Override
    public void enablePlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new EnablePlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 禁用计划项实例
    @Override
    public void disablePlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new DisablePlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 完成阶段计划项实例
    @Override
    public void completeStagePlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new CompleteStagePlanItemInstanceCmd(planItemInstanceId));
    }

    // 完成阶段计划项实例
    @Override
    public void completeStagePlanItemInstance(String planItemInstanceId, boolean force) {
        commandExecutor.execute(new CompleteStagePlanItemInstanceCmd(planItemInstanceId, force));
    }

    // 启动计划项实例
    @Override
    public void startPlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new StartPlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 完成案例实例
    @Override
    public void completeCaseInstance(String caseInstanceId) {
        commandExecutor.execute(new CompleteCaseInstanceCmd(caseInstanceId));
    }

    // 终止案例实例
    @Override
    public void terminateCaseInstance(String caseInstanceId) {
        commandExecutor.execute(new TerminateCaseInstanceCmd(caseInstanceId));
    }

    // 批量终止案例实例
    @Override
    public void bulkTerminateCaseInstances(Collection<String> caseInstanceIds) {
        commandExecutor.execute(new BulkTerminateCaseInstancesCmd(caseInstanceIds));
    }

    // 终止计划项实例
    @Override
    public void terminatePlanItemInstance(String planItemInstanceId) {
        commandExecutor.execute(new TerminatePlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 删除案例实例
    @Override
    public void deleteCaseInstance(String caseInstanceId) {
        commandExecutor.execute(new DeleteCaseInstanceCmd(caseInstanceId));
    }

    // 批量删除案例实例
    @Override
    public void bulkDeleteCaseInstances(Collection<String> caseInstanceIds) {
        commandExecutor.execute(new BulkDeleteCaseInstancesCmd(caseInstanceIds));
    }

    // 评估条件
    @Override
    public void evaluateCriteria(String caseInstanceId) {
        commandExecutor.execute(new EvaluateCriteriaCmd(caseInstanceId));
    }
    
    // 完成泛型事件监听器实例
    @Override
    public void completeGenericEventListenerInstance(String genericEventListenerInstanceId) {
        commandExecutor.execute(new TriggerPlanItemInstanceCmd(genericEventListenerInstanceId));
    }

    // 完成用户事件监听器实例
    @Override
    public void completeUserEventListenerInstance(String userEventListenerInstanceId) {
        commandExecutor.execute(new TriggerPlanItemInstanceCmd(userEventListenerInstanceId));
    }
    
    @Override
    public void completeIntentEventListenerInstance(String intentEventListenerInstanceId) {
        commandExecutor.execute(new TriggerPlanItemInstanceCmd(intentEventListenerInstanceId));
    }

    // 获取变量
    @Override
    public Map<String, Object> getVariables(String caseInstanceId) {
        return commandExecutor.execute(new GetVariablesCmd(caseInstanceId, Collections.emptyList()));
    }
    
    // 获取变量
    @Override
    public Map<String, Object> getVariables(String caseInstanceId, Collection<String> variableNames) {
        return commandExecutor.execute(new GetVariablesCmd(caseInstanceId, variableNames));
    }

    // 获取变量实例
    @Override
    public Map<String, VariableInstance> getVariableInstances(String caseInstanceId) {
        return commandExecutor.execute(new GetCaseVariableInstancesCmd(caseInstanceId));
    }

    // 获取本地变量
    @Override
    public Map<String, Object> getLocalVariables(String planItemInstanceId) {
        return commandExecutor.execute(new GetLocalVariablesCmd(planItemInstanceId, Collections.emptyList()));
    }

    // 获取本地变量
    @Override
    public Map<String, Object> getLocalVariables(String planItemInstanceId, Collection<String> variableNames) {
        return commandExecutor.execute(new GetLocalVariablesCmd(planItemInstanceId, variableNames));
    }
    
    // 获取本地变量实例
    @Override
    public Map<String, VariableInstance> getLocalVariableInstances(String planItemInstanceId) {
        return commandExecutor.execute(new GetPlanItemVariableInstancesCmd(planItemInstanceId));
    }

    // 获取变量
    @Override
    public Object getVariable(String caseInstanceId, String variableName) {
        return commandExecutor.execute(new GetVariableCmd(caseInstanceId, variableName));
    }
    
    // 获取变量实例
    @Override
    public VariableInstance getVariableInstance(String caseInstanceId, String variableName) {
        return commandExecutor.execute(new GetCaseVariableInstanceCmd(caseInstanceId, variableName));
    }
    
    // 获取本地变量
    @Override
    public Object getLocalVariable(String planItemInstanceId, String variableName) {
        return commandExecutor.execute(new GetLocalVariableCmd(planItemInstanceId, variableName));
    }
    
    // 获取本地变量实例
    @Override
    public VariableInstance getLocalVariableInstance(String planItemInstanceId, String variableName) {
        return commandExecutor.execute(new GetPlanItemVariableInstanceCmd(planItemInstanceId, variableName));
    }
    
    // 判断是否存在变量
    @Override
    public boolean hasVariable(String caseInstanceId, String variableName) {
        return commandExecutor.execute(new HasCaseInstanceVariableCmd(caseInstanceId, variableName, false));
    }
    
    // 判断是否存在本地变量
    @Override
    public boolean hasLocalVariable(String planItemInstanceId, String variableName) {
        return commandExecutor.execute(new HasPlanItemInstanceVariableCmd(planItemInstanceId, variableName));
    }

    // 设置变量
    @Override
    public void setVariable(String caseInstanceId, String variableName, Object variableValue) {
        commandExecutor.execute(new SetVariableCmd(caseInstanceId, variableName, variableValue));
    }

    // 设置变量
    @Override
    public void setVariables(String caseInstanceId, Map<String, Object> variables) {
        commandExecutor.execute(new SetVariablesCmd(caseInstanceId, variables));
    }
    
    // 设置本地变量
    @Override
    public void setLocalVariable(String planItemInstanceId, String variableName, Object variableValue) {
        commandExecutor.execute(new SetLocalVariableCmd(planItemInstanceId, variableName, variableValue));
    }
    
    // 设置本地变量
    @Override
    public void setLocalVariables(String planItemInstanceId, Map<String, Object> variables) {
        commandExecutor.execute(new SetLocalVariablesCmd(planItemInstanceId, variables));
    }
    
    // 设置变量异步
    @Override
    public void setVariableAsync(String caseInstanceId, String variableName, Object variableValue) {
        commandExecutor.execute(new SetVariableAsyncCmd(caseInstanceId, variableName, variableValue));
    }

    // 设置变量异步
    @Override
    public void setVariablesAsync(String caseInstanceId, Map<String, Object> variables) {
        commandExecutor.execute(new SetVariablesAsyncCmd(caseInstanceId, variables));
    }
    
    // 设置本地变量异步
    @Override
    public void setLocalVariableAsync(String planItemInstanceId, String variableName, Object variableValue) {
        commandExecutor.execute(new SetLocalVariableAsyncCmd(planItemInstanceId, variableName, variableValue));
    }
    
    // 设置本地变量异步
    @Override
    public void setLocalVariablesAsync(String planItemInstanceId, Map<String, Object> variables) {
        commandExecutor.execute(new SetLocalVariablesAsyncCmd(planItemInstanceId, variables));
    }

    // 移除变量
    @Override
    public void removeVariable(String caseInstanceId, String variableName) {
        commandExecutor.execute(new RemoveVariableCmd(caseInstanceId, variableName));
    }
    
    // 移除变量
    @Override
    public void removeVariables(String caseInstanceId, Collection<String> variableNames) {
        commandExecutor.execute(new RemoveVariablesCmd(caseInstanceId, variableNames));
    }
    
    // 移除本地变量
    @Override
    public void removeLocalVariable(String planItemInstanceId, String variableName) {
        commandExecutor.execute(new RemoveLocalVariableCmd(planItemInstanceId, variableName));
    }
    
    // 移除本地变量
    @Override
    public void removeLocalVariables(String planItemInstanceId, Collection<String> variableNames) {
        commandExecutor.execute(new RemoveLocalVariablesCmd(planItemInstanceId, variableNames));
    }
    
    // 创建变量实例查询
    @Override
    public VariableInstanceQuery createVariableInstanceQuery() {
        return new CmmnVariableInstanceQueryImpl(commandExecutor, configuration);
    }

    // 设置案例实例名称
    @Override
    public void setCaseInstanceName(String caseInstanceId, String caseName) {
        commandExecutor.execute(new SetCaseInstanceNameCmd(caseInstanceId, caseName));
    }

    @Override
    public CaseInstanceQuery createCaseInstanceQuery() {
        return configuration.getCaseInstanceEntityManager().createCaseInstanceQuery();
    }

    @Override
    public PlanItemInstanceQuery createPlanItemInstanceQuery() {
        return configuration.getPlanItemInstanceEntityManager().createPlanItemInstanceQuery();
    }

    @Override
    public MilestoneInstanceQuery createMilestoneInstanceQuery() {
        return configuration.getMilestoneInstanceEntityManager().createMilestoneInstanceQuery();
    }
    
    // 创建泛型事件监听器实例查询
    @Override
    public GenericEventListenerInstanceQuery createGenericEventListenerInstanceQuery() {
        return new GenericEventListenerInstanceQueryImpl(configuration.getCommandExecutor(), configuration);
    }
    
    // 创建信号事件监听器实例查询
    @Override
    public SignalEventListenerInstanceQuery createSignalEventListenerInstanceQuery() {
        return new SignalEventListenerInstanceQueryImpl(configuration.getCommandExecutor(), configuration);
    }
    
    @Override
    public IntentEventListenerInstanceQuery createIntentEventListenerInstanceQuery() {
        return new IntentEventListenerInstanceQueryImpl(configuration.getCommandExecutor(), configuration);
    }

    // 创建用户事件监听器实例查询
    @Override
    public UserEventListenerInstanceQuery createUserEventListenerInstanceQuery() {
        return new UserEventListenerInstanceQueryImpl(configuration.getCommandExecutor(), configuration);
    }
    
    @Override
    public EventSubscriptionQuery createEventSubscriptionQuery() {
        return new EventSubscriptionQueryImpl(configuration.getCommandExecutor(), configuration.getEventSubscriptionServiceConfiguration());
    }

    @Override
    public List<StageResponse> getStageOverview(String caseInstanceId) {
        return commandExecutor.execute(new GetStageOverviewCmd(caseInstanceId));
    }

    // 设置所有者
    @Override
    public void setOwner(String caseInstanceId, String userId) {
        commandExecutor.execute(new SetCaseInstanceOwnerCmd(caseInstanceId, userId));
    }

    // 移除所有者
    @Override
    public void removeOwner(String caseInstanceId) {
        commandExecutor.execute(new RemoveCaseInstanceOwnerCmd(caseInstanceId));
    }

    // 设置办理人
    @Override
    public void setAssignee(String caseInstanceId, String userId) {
        commandExecutor.execute(new SetCaseInstanceAssigneeCmd(caseInstanceId, userId));
    }

    // 移除办理人
    @Override
    public void removeAssignee(String caseInstanceId) {
        commandExecutor.execute(new RemoveCaseInstanceAssigneeCmd(caseInstanceId));
    }

    // 添加用户身份关联
    @Override
    public void addUserIdentityLink(String caseInstanceId, String userId, String identityLinkType) {
        commandExecutor.execute(new AddIdentityLinkForCaseInstanceCmd(caseInstanceId, userId, null, identityLinkType));
    }

    // 添加组身份关联
    @Override
    public void addGroupIdentityLink(String caseInstanceId, String groupId, String identityLinkType) {
        commandExecutor.execute(new AddIdentityLinkForCaseInstanceCmd(caseInstanceId, null, groupId, identityLinkType));
    }

    // 删除用户身份关联
    @Override
    public void deleteUserIdentityLink(String caseInstanceId, String userId, String identityLinkType) {
        commandExecutor.execute(new DeleteIdentityLinkForCaseInstanceCmd(caseInstanceId, userId, null, identityLinkType));
    }

    // 删除组身份关联
    @Override
    public void deleteGroupIdentityLink(String caseInstanceId, String groupId, String identityLinkType) {
        commandExecutor.execute(new DeleteIdentityLinkForCaseInstanceCmd(caseInstanceId, null, groupId, identityLinkType));
    }

    // 获取身份关联案例实例
    @Override
    public List<IdentityLink> getIdentityLinksForCaseInstance(String caseInstanceId) {
        return commandExecutor.execute(new GetIdentityLinksForCaseInstanceCmd(caseInstanceId));
    }
    
    // 获取身份关联计划项实例
    @Override
    public List<IdentityLink> getIdentityLinksForPlanItemInstance(String planItemInstanceId) {
        return commandExecutor.execute(new GetIdentityLinksForPlanItemInstanceCmd(planItemInstanceId));
    }
    
    // 获取实体关联子项案例实例
    @Override
    public List<EntityLink> getEntityLinkChildrenForCaseInstance(String caseInstanceId) {
        return commandExecutor.execute(new GetEntityLinkChildrenForCaseInstanceCmd(caseInstanceId));
    }

    @Override
    public List<EntityLink> getEntityLinkChildrenWithSameRootAsCaseInstance(String instanceId) {
        return commandExecutor.execute(new GetEntityLinkChildrenWithSameRootAsCaseInstanceCmd(instanceId));
    }

    @Override
    public List<EntityLink> getEntityLinkParentsForCaseInstance(String caseInstanceId) {
        return commandExecutor.execute(new GetEntityLinkParentsForCaseInstanceCmd(caseInstanceId));
    }

    // 创建变更计划项状态构建器
    @Override
    public ChangePlanItemStateBuilder createChangePlanItemStateBuilder() {
        return new ChangePlanItemStateBuilderImpl(this);
    }

    // 更新业务键
    @Override
    public void updateBusinessKey(String caseInstanceId, String businessKey) {
        commandExecutor.execute(new SetCaseInstanceBusinessKeyCmd(caseInstanceId, businessKey));
    }
    
    @Override
    public void updateBusinessStatus(String caseInstanceId, String businessStatus) {
        commandExecutor.execute(new SetCaseInstanceBusinessStatusCmd(caseInstanceId, businessStatus));
    }

    // 设置案例实例到期日
    @Override
    public void setCaseInstanceDueDate(String caseInstanceId, Date dueDate) {
        commandExecutor.execute(new SetCaseInstanceDueDateCmd(caseInstanceId, dueDate));
    }

    // 签收案例实例
    @Override
    public void claimCaseInstance(String caseInstanceId, String userId) {
        commandExecutor.execute(new CaseInstanceClaimCmd(caseInstanceId, userId));
    }

    // 取消签收案例实例
    @Override
    public void unclaimCaseInstance(String caseInstanceId) {
        commandExecutor.execute(new CaseInstanceClaimCmd(caseInstanceId, null));
    }

    // 变更计划项状态
    public void changePlanItemState(ChangePlanItemStateBuilderImpl changePlanItemStateBuilder) {
        commandExecutor.execute(new ChangePlanItemStateCmd(changePlanItemStateBuilder, configuration));
    }

    // 添加事件监听器
    @Override
    public void addEventListener(FlowableEventListener listenerToAdd) {
        commandExecutor.execute(new AddEventListenerCommand(listenerToAdd));
    }

    // 添加事件监听器
    @Override
    public void addEventListener(FlowableEventListener listenerToAdd, FlowableEngineEventType... types) {
        commandExecutor.execute(new AddEventListenerCommand(listenerToAdd, types));
    }

    // 移除事件监听器
    @Override
    public void removeEventListener(FlowableEventListener listenerToRemove) {
        commandExecutor.execute(new RemoveEventListenerCommand(listenerToRemove));
    }

    // 分发事件
    @Override
    public void dispatchEvent(FlowableEvent event) {
        commandExecutor.execute(new DispatchEventCommand(event));
    }

    @Override
    public CaseInstanceStartEventSubscriptionBuilder createCaseInstanceStartEventSubscriptionBuilder() {
        return new CaseInstanceStartEventSubscriptionBuilderImpl(this);
    }

    @Override
    public CaseInstanceStartEventSubscriptionModificationBuilder createCaseInstanceStartEventSubscriptionModificationBuilder() {
        return new CaseInstanceStartEventSubscriptionModificationBuilderImpl(this);
    }

    @Override
    public CaseInstanceStartEventSubscriptionDeletionBuilder createCaseInstanceStartEventSubscriptionDeletionBuilder() {
        return new CaseInstanceStartEventSubscriptionDeletionBuilderImpl(this);
    }

    public EventSubscription registerCaseInstanceStartEventSubscription(CaseInstanceStartEventSubscriptionBuilderImpl builder) {
        return commandExecutor.execute(new RegisterCaseInstanceStartEventSubscriptionCmd(builder));
    }

    public void migrateCaseInstanceStartEventSubscriptionsToCaseDefinitionVersion(CaseInstanceStartEventSubscriptionModificationBuilderImpl builder) {
        commandExecutor.execute(new ModifyCaseInstanceStartEventSubscriptionCmd(builder));
    }

    public void deleteCaseInstanceStartEventSubscriptions(CaseInstanceStartEventSubscriptionDeletionBuilderImpl builder) {
        commandExecutor.execute(new DeleteCaseInstanceStartEventSubscriptionCmd(builder));
    }
}
