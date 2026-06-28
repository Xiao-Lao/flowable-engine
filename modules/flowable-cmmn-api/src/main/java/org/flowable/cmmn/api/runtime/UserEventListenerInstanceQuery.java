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
 * @author Dennis Federico
 */
public interface UserEventListenerInstanceQuery extends Query<UserEventListenerInstanceQuery, UserEventListenerInstance> {

    // 按ID筛选
    UserEventListenerInstanceQuery id(String id);
    // 按案例实例ID筛选
    UserEventListenerInstanceQuery caseInstanceId(String caseInstanceId);
    // 按案例定义ID筛选
    UserEventListenerInstanceQuery caseDefinitionId(String caseDefinitionId);
    // 按元素ID筛选
    UserEventListenerInstanceQuery elementId(String elementId);
    // 按计划项定义ID筛选
    UserEventListenerInstanceQuery planItemDefinitionId(String planItemDefinitionId);
    // 按名称筛选
    UserEventListenerInstanceQuery name(String name);
    // 按阶段实例ID筛选
    UserEventListenerInstanceQuery stageInstanceId(String stageInstanceId);
    // 筛选可用状态的实例
    UserEventListenerInstanceQuery stateAvailable();
    // 筛选不可用状态的实例
    UserEventListenerInstanceQuery stateUnavailable();
    // 筛选已挂起状态的实例
    UserEventListenerInstanceQuery stateSuspended();

    // 按名称排序
    UserEventListenerInstanceQuery orderByName();
    
}