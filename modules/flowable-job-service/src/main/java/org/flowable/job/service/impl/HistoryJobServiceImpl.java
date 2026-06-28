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
package org.flowable.job.service.impl;

import java.util.List;

import org.flowable.common.engine.impl.context.Context;
import org.flowable.job.api.HistoryJob;
import org.flowable.job.service.HistoryJobService;
import org.flowable.job.service.JobServiceConfiguration;
import org.flowable.job.service.impl.persistence.entity.HistoryJobEntity;

/**
 * @author Tijs Rademakers
 */
public class HistoryJobServiceImpl extends ServiceImpl implements HistoryJobService {

    public HistoryJobServiceImpl(JobServiceConfiguration jobServiceConfiguration) {
        super(jobServiceConfiguration);
    }

    // 根据查询条件查找记录
    @Override
    public List<HistoryJob> findHistoryJobsByQueryCriteria(HistoryJobQueryImpl query) {
        return getHistoryJobEntityManager().findHistoryJobsByQueryCriteria(query);
    }
    
    // 创建历史作业
    @Override
    public HistoryJobEntity createHistoryJob() {
        return getHistoryJobEntityManager().create();
    }

    // 调度历史作业
    @Override
    public void scheduleHistoryJob(HistoryJobEntity historyJob) {
        getJobManager().scheduleHistoryJob(historyJob, Context.getTransactionContext());
    }

    // 删除历史作业
    @Override
    public void deleteHistoryJob(HistoryJobEntity historyJob) {
        getHistoryJobEntityManager().delete(historyJob);
    }
}
