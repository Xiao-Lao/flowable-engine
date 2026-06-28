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

import java.util.Map;

/**
 * @author Filip Hrisafov
 */
public interface CmmnExternalWorkerTransitionBuilder {

    // 按变量s筛选
    CmmnExternalWorkerTransitionBuilder variables(Map<String, Object> variables);

    // 按变量筛选
    CmmnExternalWorkerTransitionBuilder variable(String name, Object value);

    // 完成指定任务
    void complete();

    // 终止指定实例
    void terminate();

}
