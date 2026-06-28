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
package org.flowable.engine.runtime;

import java.util.Map;

import org.flowable.common.engine.api.FlowableIllegalArgumentException;
import org.flowable.common.engine.api.FlowableObjectNotFoundException;
import org.flowable.form.api.FormInfo;

/**
 * Helper for starting new ProcessInstance.
 * 
 * An instance can be obtained through {@link org.flowable.engine.RuntimeService#createProcessInstanceBuilder()}.
 * 
 * processDefinitionId or processDefinitionKey should be set before calling {@link #start()} to start a process instance.
 * 
 * 
 * @author Bassam Al-Sarori
 * @author Joram Barrez
 */
public interface ProcessInstanceBuilder {

    /**
     * Set the id of the process definition
     **/
    // 设置要启动的流程定义ID
    ProcessInstanceBuilder processDefinitionId(String processDefinitionId);

    /**
     * Set the key of the process definition, latest version of the process definition with the given key. If processDefinitionId was set this will be ignored
     **/
    // 设置要启动的流程定义key
    ProcessInstanceBuilder processDefinitionKey(String processDefinitionKey);

    /**
     * When looking up for a process definition by key it would first lookup for a process definition
     * within the given parent deployment.
     * Then it would fallback to the latest process definition with the given key.
     * <p>
     * This is typically needed when the ProcessInstanceBuilder is called for example
     * from the case engine to start a process instance and it needs to
     * look up the process definition in the same deployment as the case.
     */
    ProcessInstanceBuilder processDefinitionParentDeploymentId(String parentDeploymentId);

    /**
     * Set the message name that needs to be used to look up the process definition that needs to be used to start the process instance.
     */
    // 设置触发启动的消息名称
    ProcessInstanceBuilder messageName(String messageName);
    
    /**
     * Set the start event in case of an event registry start event that is triggered to start the process instance.
     */
    ProcessInstanceBuilder startEventId(String startEventId);

    /**
     * Set the name of process instance
     **/
    // 设置流程实例名称
    ProcessInstanceBuilder name(String processInstanceName);

    /**
     * Set the businessKey of process instance
     **/
    // 设置流程实例的业务标识键
    ProcessInstanceBuilder businessKey(String businessKey);

    /**
     * Set the businessStatus of process instance
     **/
    // 设置流程实例的业务状态
    ProcessInstanceBuilder businessStatus(String businessStatus);

    /**
     * Sets the callback identifier of the process instance.
     */
    // 设置回调ID（用于CMMN等外部引擎关联）
    ProcessInstanceBuilder callbackId(String callbackId);
    
    /**
     * Sets the callback type of the process instance.
     */
    // 设置回调类型
    ProcessInstanceBuilder callbackType(String callbackType);

    /**
     * Sets the reference identifier of the process instance.
     */
    // 设置外部引用ID
    ProcessInstanceBuilder referenceId(String referenceId);

    /**
     * Sets the reference type of the process instance.
     */
    // 设置外部引用类型
    ProcessInstanceBuilder referenceType(String referenceType);

    /**
     * Set the optional instance id of the stage this process instance belongs to, if it runs in the context of a CMMN case.
     */
    // 设置阶段实例ID（用于CMMN阶段关联）
    ProcessInstanceBuilder stageInstanceId(String stageInstanceId);

    /**
     * Set the tenantId of to lookup the process definition
     **/
    // 设置流程实例的租户ID
    ProcessInstanceBuilder tenantId(String tenantId);
    
    /**
     * Indicator to override the tenant id of the process definition with the provided value.
     * The tenantId to lookup the process definition should still be provided if needed.
     */
    // 覆盖流程定义的默认租户ID
    ProcessInstanceBuilder overrideProcessDefinitionTenantId(String tenantId);
    
    /**
     * When starting a process instance from the CMMN engine process task, the process instance id needs to be known beforehand
     * to store entity links and callback references before the process instance is started.
     */
    // 预定义流程实例ID（不使用自动生成）
    ProcessInstanceBuilder predefineProcessInstanceId(String processInstanceId);

    /**
     * Set the owner of the process instance to be created to the given user id.
     * @param userId the id of the user to become the owner of the process instance
     * @return the process instance builder for method chaining
     */
    ProcessInstanceBuilder owner(String userId);

    /**
     * Set the assignee of the process instance to be created to the given user id.
     * @param userId the id of the user to become the owner of the process instance
     * @return the process instance builder for method chaining
     */
    ProcessInstanceBuilder assignee(String userId);

    /**
     * Sets the process variables
     */
    // 批量设置流程启动变量
    ProcessInstanceBuilder variables(Map<String, Object> variables);

    /**
     * Adds a variable to the process instance
     **/
    // 设置流程启动变量
    ProcessInstanceBuilder variable(String variableName, Object value);

    /**
     * Sets the transient variables
     */
    // 批量设置瞬态变量
    ProcessInstanceBuilder transientVariables(Map<String, Object> transientVariables);

    /**
     * Adds a transient variable to the process instance
     */
    // 设置瞬态变量（不持久化，仅在当前事务中有效）
    ProcessInstanceBuilder transientVariable(String variableName, Object value);

    /**
     * Adds variables from a start form to the process instance.
     */
    // 设置启动表单变量
    ProcessInstanceBuilder startFormVariables(Map<String, Object> startFormVariables);

    /**
     * Adds one variable from a start form to the process instance.
     */
    ProcessInstanceBuilder startFormVariable(String variableName, Object value);

    /**
     * Allows to set an outcome for a start form.
     */
    // 设置启动表单的提交结果
    ProcessInstanceBuilder outcome(String outcome);

    /**
     * Start the process instance with the given form variables from the given {@code formInfo}.
     * This is different than {@link #startFormVariables(Map)} and it can be used in addition to that.
     */
    ProcessInstanceBuilder formVariables(Map<String, Object> formVariables, FormInfo formInfo, String formOutcome);

    /**
     * Use default tenant as a fallback in the case when process definition was not found by key and tenant id
     */
    // 启用租户回退策略 - 找不到指定租户的流程定义时回退到默认租户
    ProcessInstanceBuilder fallbackToDefaultTenant();

    /**
     * Start the process instance
     * 
     * @throws FlowableIllegalArgumentException
     *             if processDefinitionKey and processDefinitionId are null
     * @throws FlowableObjectNotFoundException
     *             when no process definition is deployed with the given processDefinitionKey or processDefinitionId
     **/
    // 启动流程实例
    ProcessInstance start();

    /**
     * Start the process instance asynchronously
     *
     * @throws FlowableIllegalArgumentException
     *             if processDefinitionKey and processDefinitionId are null
     * @throws FlowableObjectNotFoundException
     *             when no process definition is deployed with the given processDefinitionKey or processDefinitionId
     **/
    // 异步启动流程实例
    ProcessInstance startAsync();

}
