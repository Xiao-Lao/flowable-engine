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
package org.flowable.cmmn.api;

import org.flowable.batch.api.BatchQuery;
import org.flowable.cmmn.api.history.HistoricCaseInstanceQuery;

public interface CmmnHistoryCleaningManager {

    // 创建用于历史案例实例清理的查询对象，定义哪些已完成的案例实例需要被清理
    HistoricCaseInstanceQuery createHistoricCaseInstanceCleaningQuery();

    // 创建用于批处理清理的查询对象，定义哪些批处理记录需要被清理
    BatchQuery createBatchCleaningQuery();
}
