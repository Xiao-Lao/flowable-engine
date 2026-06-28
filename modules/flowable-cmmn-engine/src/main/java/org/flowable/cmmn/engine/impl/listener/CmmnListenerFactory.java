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
package org.flowable.cmmn.engine.impl.listener;

import org.flowable.cmmn.api.listener.CaseInstanceLifecycleListener;
import org.flowable.cmmn.api.listener.PlanItemInstanceLifecycleListener;
import org.flowable.cmmn.model.FlowableListener;
import org.flowable.task.service.delegate.TaskListener;

/**
 * @author Joram Barrez
 */
public interface CmmnListenerFactory {

    // 创建类委托任务监听器
    TaskListener createClassDelegateTaskListener(FlowableListener listener);

    // 创建表达式任务监听器
    TaskListener createExpressionTaskListener(FlowableListener listener);

    // 创建委托表达式任务监听器
    TaskListener createDelegateExpressionTaskListener(FlowableListener listener);

    // 创建脚本类型任务监听器
    TaskListener createScriptTypeTaskListener(FlowableListener listener);

    // 创建类委托生命周期监听器
    PlanItemInstanceLifecycleListener createClassDelegateLifeCycleListener(FlowableListener listener);

    // 创建表达式生命周期监听器
    PlanItemInstanceLifecycleListener createExpressionLifeCycleListener(FlowableListener listener);

    // 创建委托表达式生命周期监听器
    PlanItemInstanceLifecycleListener createDelegateExpressionLifeCycleListener(FlowableListener listener);

    // 创建类委托案例生命周期监听器
    CaseInstanceLifecycleListener createClassDelegateCaseLifeCycleListener(FlowableListener listener);

    // 创建表达式案例生命周期监听器
    CaseInstanceLifecycleListener createExpressionCaseLifeCycleListener(FlowableListener listener);

    // 创建委托表达式案例生命周期监听器
    CaseInstanceLifecycleListener createDelegateExpressionCaseLifeCycleListener(FlowableListener listener);

}