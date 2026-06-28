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
package org.flowable.dmn.api;

import java.util.Collection;

/**
 * Service providing access to the history of decision executions.
 *
 * @author Tijs Rademakers
 */
public interface DmnHistoryService {

    // 创建历史决策执行查询器
    DmnHistoricDecisionExecutionQuery createHistoricDecisionExecutionQuery();

    // 创建原生SQL历史决策执行查询器
    NativeHistoricDecisionExecutionQuery createNativeHistoricDecisionExecutionQuery();

    // 根据实例ID集合和作用域类型批量删除历史决策执行记录
    void bulkDeleteHistoricDecisionExecutionsByInstanceIdsAndScopeType(Collection<String> instanceIds, String scopeType);
}
