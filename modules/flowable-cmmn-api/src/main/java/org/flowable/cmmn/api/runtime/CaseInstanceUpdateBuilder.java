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

import java.util.Date;

/**
 * Builder to update properties of an existing case instance.
 *
 * @author Tijs Rademakers
 */
public interface CaseInstanceUpdateBuilder {

    // 按业务Key筛选
    CaseInstanceUpdateBuilder businessKey(String businessKey);

    // 按业务Status筛选
    CaseInstanceUpdateBuilder businessStatus(String businessStatus);

    // 按名称筛选
    CaseInstanceUpdateBuilder name(String name);

    // 设置截止日期
    CaseInstanceUpdateBuilder dueDate(Date dueDate);

    // 更新
    void update();
}
