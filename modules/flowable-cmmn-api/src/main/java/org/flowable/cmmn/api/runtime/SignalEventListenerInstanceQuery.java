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
package org.flowable.cmmn.api.runtime;

import org.flowable.common.engine.api.query.Query;

/**
 * @author Tijs Rademakers
 */
public interface SignalEventListenerInstanceQuery extends Query<SignalEventListenerInstanceQuery, SignalEventListenerInstance> {

    // 按ID筛选
    SignalEventListenerInstanceQuery id(String id);
    // 按案例实例ID筛选
    SignalEventListenerInstanceQuery caseInstanceId(String caseInstanceId);
    // 按案例定义ID筛选
    SignalEventListenerInstanceQuery caseDefinitionId(String caseDefinitionId);
    // 按元素ID筛选
    SignalEventListenerInstanceQuery elementId(String elementId);
    // 按计划项定义ID筛选
    SignalEventListenerInstanceQuery planItemDefinitionId(String planItemDefinitionId);
    // 按名称筛选
    SignalEventListenerInstanceQuery name(String name);
    // 按阶段实例ID筛选
    SignalEventListenerInstanceQuery stageInstanceId(String stageInstanceId);
    // 筛选可用状态的实例
    SignalEventListenerInstanceQuery stateAvailable();
    // 筛选已挂起状态的实例
    SignalEventListenerInstanceQuery stateSuspended();

    // 按名称排序
    SignalEventListenerInstanceQuery orderByName();
    
}