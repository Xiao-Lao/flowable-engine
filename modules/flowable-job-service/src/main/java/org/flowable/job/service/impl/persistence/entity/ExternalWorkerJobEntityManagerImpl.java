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

import java.util.List;

import org.flowable.job.api.ExternalWorkerJob;
import org.flowable.job.service.JobServiceConfiguration;
import org.flowable.job.service.impl.ExternalWorkerJobAcquireBuilderImpl;
import org.flowable.job.service.impl.ExternalWorkerJobQueryImpl;
import org.flowable.job.service.impl.persistence.entity.data.ExternalWorkerJobDataManager;

/**
 * @author Filip Hrisafov
 */
public class ExternalWorkerJobEntityManagerImpl
        extends JobInfoEntityManagerImpl<ExternalWorkerJobEntity, ExternalWorkerJobDataManager>
        implements ExternalWorkerJobEntityManager {

    public ExternalWorkerJobEntityManagerImpl(JobServiceConfiguration jobServiceConfiguration, ExternalWorkerJobDataManager jobDataManager) {
        super(jobServiceConfiguration, jobDataManager);
    }

    // 插入外部工作者作业实体记录到数据库
    @Override
    public boolean insertExternalWorkerJobEntity(ExternalWorkerJobEntity jobEntity) {
        return doInsert(jobEntity, true);
    }

    // 插入记录到数据库
    @Override
    public void insert(ExternalWorkerJobEntity jobEntity, boolean fireCreateEvent) {
        doInsert(jobEntity, fireCreateEvent);
    }

    // 执行条件sert
    protected boolean doInsert(ExternalWorkerJobEntity jobEntity, boolean fireCreateEvent) {
        if (serviceConfiguration.getInternalJobManager() != null) {
            boolean handledJob = serviceConfiguration.getInternalJobManager().handleJobInsert(jobEntity);
            if (!handledJob) {
                return false;
            }
        }

        jobEntity.setCreateTime(getClock().getCurrentTime());
        if (jobEntity.getCorrelationId() == null) {
            jobEntity.setCorrelationId(serviceConfiguration.getIdGenerator().getNextId());
        }
        super.insert(jobEntity, fireCreateEvent);
        return true;
    }

    // 根据关联ID查找作业
    @Override
    public ExternalWorkerJobEntity findJobByCorrelationId(String correlationId) {
        return dataManager.findJobByCorrelationId(correlationId);
    }

    // 根据作用域ID和作用域类型查找记录
    @Override
    public List<ExternalWorkerJobEntity> findJobsByScopeIdAndSubScopeId(String scopeId, String subScopeId) {
        return dataManager.findJobsByScopeIdAndSubScopeId(scopeId, subScopeId);
    }
    
    // 根据工作者ID查找作业
    @Override
    public List<ExternalWorkerJobEntity> findJobsByWorkerId(String workerId) {
        return dataManager.findJobsByWorkerId(workerId);
    }
    
    // 根据组合条件查找作业
    @Override
    public List<ExternalWorkerJobEntity> findJobsByWorkerIdAndTenantId(String workerId, String tenantId) {
        return dataManager.findJobsByWorkerIdAndTenantId(workerId, tenantId);
    }

    // 根据查询条件查找记录
    @Override
    public List<ExternalWorkerJob> findJobsByQueryCriteria(ExternalWorkerJobQueryImpl jobQuery) {
        return dataManager.findJobsByQueryCriteria(jobQuery);
    }

    // 根据查询条件查找记录
    @Override
    public long findJobCountByQueryCriteria(ExternalWorkerJobQueryImpl jobQuery) {
        return dataManager.findJobCountByQueryCriteria(jobQuery);
    }

    // 查找外部作业Execute
    @Override
    public List<ExternalWorkerJobEntity> findExternalJobsToExecute(ExternalWorkerJobAcquireBuilderImpl builder, int numberOfJobs) {
        return dataManager.findExternalJobsToExecute(builder, numberOfJobs);
    }

    // 执行删除操作
    @Override
    public void delete(ExternalWorkerJobEntity entity, boolean fireDeleteEvent) {
        deleteByteArrayRef(entity.getExceptionByteArrayRef());
        deleteByteArrayRef(entity.getCustomValuesByteArrayRef());

        if (serviceConfiguration.getInternalJobManager() != null) {
            serviceConfiguration.getInternalJobManager().handleJobDelete(entity);
        }

        super.delete(entity, fireDeleteEvent);
    }

}
