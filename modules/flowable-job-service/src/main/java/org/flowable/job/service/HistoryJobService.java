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
package org.flowable.job.service;

import java.util.List;

import org.flowable.job.api.HistoryJob;
import org.flowable.job.service.impl.HistoryJobQueryImpl;
import org.flowable.job.service.impl.persistence.entity.HistoryJobEntity;

/**
 * Service which provides access to jobs.
 * 
 * @author Tijs Rademakers
 */
public interface HistoryJobService {
    
    // 根据查询条件查找记录
    List<HistoryJob> findHistoryJobsByQueryCriteria(HistoryJobQueryImpl query);
    
    // 创建历史作业
    HistoryJobEntity createHistoryJob();
    
    // 调度历史作业
    void scheduleHistoryJob(HistoryJobEntity historyJob);
    
    // 删除历史作业
    void deleteHistoryJob(HistoryJobEntity historyJob);
}
