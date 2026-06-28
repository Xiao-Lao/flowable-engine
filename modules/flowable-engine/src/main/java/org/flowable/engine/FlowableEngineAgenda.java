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

import java.util.Collection;

import org.flowable.common.engine.impl.agenda.Agenda;
import org.flowable.engine.impl.persistence.entity.ExecutionEntity;
import org.flowable.engine.interceptor.MigrationContext;

/**
 * This interface exposes methods needed to manipulate the agenda implementation.
 */
public interface FlowableEngineAgenda extends Agenda {

    // 将操作加入议程队列等待执行
    void planOperation(Runnable operation, ExecutionEntity executionEntity);

    // 安排继续执行流程实例的操作
    void planContinueProcessOperation(ExecutionEntity execution);

    // 安排同步继续执行流程实例的操作
    void planContinueProcessSynchronousOperation(ExecutionEntity execution);
    
    // 安排带迁移上下文的继续执行操作
    void planContinueProcessWithMigrationContextOperation(ExecutionEntity execution, MigrationContext migrationContext);

    // 安排补偿流程中的继续执行操作
    void planContinueProcessInCompensation(ExecutionEntity execution);

    // 安排多实例活动的继续执行操作
    void planContinueMultiInstanceOperation(ExecutionEntity execution, ExecutionEntity multiInstanceRootExecution, int loopCounter);

    // 安排沿外出顺序流继续执行的操作
    void planTakeOutgoingSequenceFlowsOperation(ExecutionEntity execution, boolean evaluateConditions);

    void planTakeOutgoingSequenceFlowsSynchronousOperation(ExecutionEntity execution, boolean evaluateConditions);

    // 安排结束执行实例的操作
    void planEndExecutionOperation(ExecutionEntity execution);
    
    // 安排同步结束执行实例的操作
    void planEndExecutionOperationSynchronous(ExecutionEntity execution);

    // 安排触发等待状态执行实例的操作
    void planTriggerExecutionOperation(ExecutionEntity execution);

    // 安排异步触发执行实例的操作
    void planAsyncTriggerExecutionOperation(ExecutionEntity execution);
    
    // 安排评估条件事件的操作
    void planEvaluateConditionalEventsOperation(ExecutionEntity execution);
    
    // 安排评估变量监听器事件的操作
    void planEvaluateVariableListenerEventsOperation(String processDefinitionId, String processInstanceId);

    // 安排销毁作用域的操作
    void planDestroyScopeOperation(ExecutionEntity execution);

    // 安排执行非活跃行为的操作
    void planExecuteInactiveBehaviorsOperation(Collection<ExecutionEntity> executions);
}