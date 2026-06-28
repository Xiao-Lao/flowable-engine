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

package org.flowable.job.service.impl.persistence.entity;

import java.util.Date;
import java.util.List;

import org.flowable.common.engine.impl.Page;
import org.flowable.job.service.JobServiceConfiguration;
import org.flowable.job.service.impl.persistence.entity.data.JobInfoDataManager;

/**
 * @author Tom Baeyens
 * @author Daniel Meyer
 * @author Joram Barrez
 */
public abstract class JobInfoEntityManagerImpl<T extends JobInfoEntity, DM extends JobInfoDataManager<T>>
    extends AbstractJobServiceEngineEntityManager<T, DM>
    implements JobInfoEntityManager<T> {

    public JobInfoEntityManagerImpl(JobServiceConfiguration jobServiceConfiguration, DM jobDataManager) {
        super(jobServiceConfiguration, jobServiceConfiguration.getEngineName(), jobDataManager);
    }

    // 查找作业Execute
    @Override
    public List<T> findJobsToExecute(List<String> enabledCategories, Page page) {
        return dataManager.findJobsToExecute(enabledCategories, page);
    }

    // 根据执行实例ID查找关联记录
    @Override
    public List<T> findJobsByExecutionId(String executionId) {
        return dataManager.findJobsByExecutionId(executionId);
    }

    // 根据流程实例ID查找关联记录
    @Override
    public List<T> findJobsByProcessInstanceId(String processInstanceId) {
        return dataManager.findJobsByProcessInstanceId(processInstanceId);
    }

    // 查找已过期的作业
    @Override
    public List<T> findExpiredJobs(List<String> enabledCategories, Page page) {
        return dataManager.findExpiredJobs(enabledCategories, page);
    }

    // 重置已过期的作业锁，使其可被重新获取
    @Override
    public void resetExpiredJob(String jobId) {
        dataManager.resetExpiredJob(jobId);
    }

    // 批量更新记录
    @Override
    public void bulkUpdateJobLockWithoutRevisionCheck(List<T> jobEntities, String lockOwner, Date lockExpirationTime) {
        dataManager.bulkUpdateJobLockWithoutRevisionCheck(jobEntities, lockOwner, lockExpirationTime);
    }

    // 更新指定部署下所有记录的租户ID
    @Override
    public void updateJobTenantIdForDeployment(String deploymentId, String newTenantId) {
        dataManager.updateJobTenantIdForDeployment(deploymentId, newTenantId);
    }

}
