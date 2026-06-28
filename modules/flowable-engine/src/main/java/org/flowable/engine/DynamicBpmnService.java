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

package org.flowable.engine;

import java.util.List;

import org.flowable.engine.dynamic.DynamicProcessDefinitionSummary;
import org.flowable.engine.impl.dynamic.DynamicEmbeddedSubProcessBuilder;
import org.flowable.engine.impl.dynamic.DynamicUserTaskBuilder;

import tools.jackson.databind.node.ObjectNode;

/**
 * Service providing access to the repository of process definitions and deployments.
 * 
 * @author Tijs Rademakers
 */
public interface DynamicBpmnService {
    
    // 在运行中的流程实例中动态注入用户任务节点
    void injectUserTaskInProcessInstance(String processInstanceId, DynamicUserTaskBuilder dynamicUserTaskBuilder);

    // 在指定任务旁动态注入并行的用户任务节点
    void injectParallelUserTask(String taskId, DynamicUserTaskBuilder dynamicUserTaskBuilder);
    
    // 在运行中的流程实例中动态注入嵌入式子流程
    void injectEmbeddedSubProcessInProcessInstance(String processInstanceId, DynamicEmbeddedSubProcessBuilder dynamicEmbeddedSubProcessBuilder);

    // 在指定任务旁动态注入并行的嵌入式子流程
    void injectParallelEmbeddedSubProcess(String taskId, DynamicEmbeddedSubProcessBuilder dynamicEmbeddedSubProcessBuilder);

    // 获取流程定义的动态修改信息（JSON格式）
    ObjectNode getProcessDefinitionInfo(String processDefinitionId);

    // 保存流程定义的动态修改信息
    void saveProcessDefinitionInfo(String processDefinitionId, ObjectNode infoNode);

    // 动态修改服务任务的Java类名
    ObjectNode changeServiceTaskClassName(String id, String className);

    // 动态修改服务任务的Java类名
    void changeServiceTaskClassName(String id, String className, ObjectNode infoNode);

    // 动态修改服务任务的表达式
    ObjectNode changeServiceTaskExpression(String id, String expression);

    // 动态修改服务任务的表达式
    void changeServiceTaskExpression(String id, String expression, ObjectNode infoNode);

    // 动态修改服务任务的委托表达式
    ObjectNode changeServiceTaskDelegateExpression(String id, String expression);

    // 动态修改服务任务的委托表达式
    void changeServiceTaskDelegateExpression(String id, String expression, ObjectNode infoNode);

    // 动态修改脚本任务的脚本内容
    ObjectNode changeScriptTaskScript(String id, String script);

    // 动态修改脚本任务的脚本内容
    void changeScriptTaskScript(String id, String script, ObjectNode infoNode);
    
    // 动态修改活动节点的跳过条件表达式
    ObjectNode changeSkipExpression(String id, String skipExpression);

    // 动态修改活动节点的跳过条件表达式
    void changeSkipExpression(String id, String skipExpression, ObjectNode infoNode);
    
    // 移除活动节点的跳过表达式
    void removeSkipExpression(String id, ObjectNode infoNode);
    
    // 启用活动节点的跳过表达式功能
    ObjectNode enableSkipExpression();
    
    // 启用活动节点的跳过表达式功能
    void enableSkipExpression(ObjectNode infoNode);
    
    void removeEnableSkipExpression(ObjectNode infoNode);

    // 动态修改用户任务的名称
    ObjectNode changeUserTaskName(String id, String name);

    // 动态修改用户任务的名称
    void changeUserTaskName(String id, String name, ObjectNode infoNode);

    // 动态修改用户任务的描述
    ObjectNode changeUserTaskDescription(String id, String description);

    // 动态修改用户任务的描述
    void changeUserTaskDescription(String id, String description, ObjectNode infoNode);

    // 动态修改用户任务的截止日期
    ObjectNode changeUserTaskDueDate(String id, String dueDate);

    // 动态修改用户任务的截止日期
    void changeUserTaskDueDate(String id, String dueDate, ObjectNode infoNode);

    // 动态修改用户任务的优先级
    ObjectNode changeUserTaskPriority(String id, String priority);

    // 动态修改用户任务的优先级
    void changeUserTaskPriority(String id, String priority, ObjectNode infoNode);

    // 动态修改用户任务的分类
    ObjectNode changeUserTaskCategory(String id, String category);

    // 动态修改用户任务的分类
    void changeUserTaskCategory(String id, String category, ObjectNode infoNode);

    // 动态修改用户任务的表单key
    ObjectNode changeUserTaskFormKey(String id, String formKey);

    // 动态修改用户任务的表单key
    void changeUserTaskFormKey(String id, String formKey, ObjectNode infoNode);

    // 动态修改用户任务的办理人
    ObjectNode changeUserTaskAssignee(String id, String assignee);

    // 动态修改用户任务的办理人
    void changeUserTaskAssignee(String id, String assignee, ObjectNode infoNode);

    // 动态修改用户任务的拥有者
    ObjectNode changeUserTaskOwner(String id, String owner);

    // 动态修改用户任务的拥有者
    void changeUserTaskOwner(String id, String owner, ObjectNode infoNode);

    // 动态修改用户任务的候选用户
    ObjectNode changeUserTaskCandidateUser(String id, String candidateUser, boolean overwriteOtherChangedEntries);

    // 动态修改用户任务的候选用户
    void changeUserTaskCandidateUser(String id, String candidateUser, boolean overwriteOtherChangedEntries, ObjectNode infoNode);

    // 动态修改用户任务的候选用户组
    ObjectNode changeUserTaskCandidateGroup(String id, String candidateGroup, boolean overwriteOtherChangedEntries);

    // 动态修改用户任务的候选用户组
    void changeUserTaskCandidateGroup(String id, String candidateGroup, boolean overwriteOtherChangedEntries, ObjectNode infoNode);

    /**
     * Creates a new processDefinitionInfo with {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} for the given BPMN element.
     *
     * <span style="color:red">
     * Don't forget to call {@link DynamicBpmnService#saveProcessDefinitionInfo(String, ObjectNode)}
     * </span>
     *
     *
     * @param id
     *            the bpmn element id (ex. sid-3392FDEE-DD6F-484E-97FE-55F30BFEA77E)
     * @param candidateUsers
     *            the candidate users.
     * @return a new processDefinitionNode with the candidate users for the given bpmn element.
     */
    ObjectNode changeUserTaskCandidateUsers(String id, List<String> candidateUsers);

    /**
     * Updates a processDefinitionInfo's {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} with the new list. Previous values for the BPMN Element with
     * {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} as key are ignored.
     *
     * <span style="color:red">
     * Don't forget to call {@link DynamicBpmnService#saveProcessDefinitionInfo(String, ObjectNode)}
     * </span>
     *
     * @param id
     *            the bpmn element id (ex. sid-3392FDEE-DD6F-484E-97FE-55F30BFEA77E)
     * @param candidateUsers
     *            the candidate users.
     * @param infoNode
     *            the current processDefinitionInfo. This object will be modified.
     */
    void changeUserTaskCandidateUsers(String id, List<String> candidateUsers, ObjectNode infoNode);

    /**
     * Creates a new processDefinitionInfo with {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} for the given BPMN element.
     *
     * <span style="color:red">
     * Don't forget to call {@link DynamicBpmnService#saveProcessDefinitionInfo(String, ObjectNode)}
     * </span>
     *
     * @param id
     *            the bpmn element id (ex. sid-3392FDEE-DD6F-484E-97FE-55F30BFEA77E)
     * @param candidateGroups
     *            the candidate groups.
     * @return a new processDefinitionNode with the candidate users for the given bpmn element.
     */
    ObjectNode changeUserTaskCandidateGroups(String id, List<String> candidateGroups);

    /**
     * Updates a processDefinitionInfo's {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} with the new list. Previous values for the BPMN Element with
     * {@link DynamicBpmnConstants#USER_TASK_CANDIDATE_USERS} as key are ignored.
     *
     * <span style="color:red">
     * Don't forget to call {@link DynamicBpmnService#saveProcessDefinitionInfo(String, ObjectNode)}
     * </span>
     *
     * @param id
     *            the bpmn element id (ex. sid-3392FDEE-DD6F-484E-97FE-55F30BFEA77E)
     * @param candidateGroups
     *            the candidate groups.
     * @param infoNode
     *            the current processDefinitionInfo. This object will be modified.
     */
    void changeUserTaskCandidateGroups(String id, List<String> candidateGroups, ObjectNode infoNode);
    
    // 动态修改多实例活动的完成条件
    ObjectNode changeMultiInstanceCompletionCondition(String id, String completionCondition);

    // 动态修改多实例活动的完成条件
    void changeMultiInstanceCompletionCondition(String id, String completionCondition, ObjectNode infoNode);

    // 动态修改DMN任务引用的决策表key
    ObjectNode changeDmnTaskDecisionTableKey(String id, String decisionTableKey);

    // 动态修改DMN任务引用的决策表key
    void changeDmnTaskDecisionTableKey(String id, String decisionTableKey, ObjectNode infoNode);

    // 动态修改顺序流的条件表达式
    ObjectNode changeSequenceFlowCondition(String id, String condition);

    // 动态修改顺序流的条件表达式
    void changeSequenceFlowCondition(String id, String condition, ObjectNode infoNode);

    // 动态修改调用活动引用的流程定义key
    ObjectNode changeCallActivityCalledElement(String id, String calledElement);

    // 动态修改调用活动引用的流程定义key
    void changeCallActivityCalledElement(String id, String calledElement, ObjectNode infoNode);

    // 获取BPMN元素的动态属性
    ObjectNode getBpmnElementProperties(String id, ObjectNode infoNode);

    // 动态修改元素的本地化名称
    ObjectNode changeLocalizationName(String language, String id, String value);

    // 动态修改元素的本地化名称
    void changeLocalizationName(String language, String id, String value, ObjectNode infoNode);

    // 动态修改元素的本地化描述
    ObjectNode changeLocalizationDescription(String language, String id, String value);

    // 动态修改元素的本地化描述
    void changeLocalizationDescription(String language, String id, String value, ObjectNode infoNode);

    // 获取元素的本地化属性
    ObjectNode getLocalizationElementProperties(String language, String id, ObjectNode infoNode);

    /**
     * <p>
     * Clears the field from the infoNode. So the engine uses the {@link org.flowable.bpmn.model.BpmnModel} value On next instance.
     * </p>
     *
     * <span style="color:red">
     * Don't forget to save the modified infoNode by calling {@link DynamicBpmnService#saveProcessDefinitionInfo(String, ObjectNode)}
     * </span>
     *
     * @param elementId
     *            the flow elements id.
     * @param property
     *            {@link DynamicBpmnConstants} property
     * @param infoNode
     *            to modify
     */
    void resetProperty(String elementId, String property, ObjectNode infoNode);

    /**
     * Gives a summary between the {@link org.flowable.bpmn.model.BpmnModel} and {@link DynamicBpmnService#getProcessDefinitionInfo(String)}
     *
     * @param processDefinitionId
     *            the process definition id (key:version:sequence)
     * @return DynamicProcessDefinitionSummary if the processdefinition exists
     * @throws IllegalStateException
     *             if there is no processDefinition found for the provided processDefinitionId.
     */
    DynamicProcessDefinitionSummary getDynamicProcessDefinitionSummary(String processDefinitionId);
}
