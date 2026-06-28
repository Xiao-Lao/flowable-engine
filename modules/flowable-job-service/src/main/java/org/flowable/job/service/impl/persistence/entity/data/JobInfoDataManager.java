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
package org.flowable.job.service.impl.persistence.entity.data;

import java.util.Date;
import java.util.List;

import org.flowable.common.engine.impl.Page;
import org.flowable.common.engine.impl.persistence.entity.data.DataManager;
import org.flowable.job.service.impl.persistence.entity.JobInfoEntity;

public interface JobInfoDataManager<T extends JobInfoEntity> extends DataManager<T> {

    // 查找作业Execute
    List<T> findJobsToExecute(List<String> enabledCategories, Page page);

    // 根据执行实例ID查找关联记录
    List<T> findJobsByExecutionId(final String executionId);

    // 根据流程实例ID查找关联记录
    List<T> findJobsByProcessInstanceId(final String processInstanceId);

    // 查找已过期的作业
    List<T> findExpiredJobs(List<String> enabledCategories, Page page);

    // 更新指定部署下所有记录的租户ID
    void updateJobTenantIdForDeployment(String deploymentId, String newTenantId);

    // 批量更新记录
    void bulkUpdateJobLockWithoutRevisionCheck(List<T> jobEntities, String lockOwner, Date lockExpirationTime);

    // 重置已过期的作业锁，使其可被重新获取
    void resetExpiredJob(String jobId);

}
