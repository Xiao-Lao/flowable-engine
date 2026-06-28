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
package org.flowable.cmmn.engine.interceptor;

import org.flowable.cmmn.engine.impl.persistence.entity.CaseInstanceEntity;

public interface EndCaseInstanceInterceptor {

    // 结束案例实例前的处理逻辑
    void beforeEndCaseInstance(CaseInstanceEntity caseInstance, String state);

    // 结束案例实例后的处理逻辑
    void afterEndCaseInstance(String caseInstanceId, String state);
}
