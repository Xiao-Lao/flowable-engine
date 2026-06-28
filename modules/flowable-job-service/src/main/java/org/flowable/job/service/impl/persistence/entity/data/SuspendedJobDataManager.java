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

import java.util.List;

import org.flowable.common.engine.impl.persistence.entity.data.DataManager;
import org.flowable.job.api.Job;
import org.flowable.job.service.impl.SuspendedJobQueryImpl;
import org.flowable.job.service.impl.persistence.entity.SuspendedJobEntity;

/**
 * @author Tijs Rademakers
 */
public interface SuspendedJobDataManager extends DataManager<SuspendedJobEntity> {

    // 根据关联ID查找作业
    SuspendedJobEntity findJobByCorrelationId(String correlationId);

    // 根据执行实例ID查找关联记录
    List<SuspendedJobEntity> findJobsByExecutionId(String executionId);

    // 根据流程实例ID查找关联记录
    List<SuspendedJobEntity> findJobsByProcessInstanceId(String processInstanceId);
    
    // 根据子作用域ID和作用域类型查找记录
    List<SuspendedJobEntity> findJobsBySubScopeId(String subScopeId);

    // 根据查询条件查找记录
    List<Job> findJobsByQueryCriteria(SuspendedJobQueryImpl jobQuery);

    // 根据查询条件查找记录
    long findJobCountByQueryCriteria(SuspendedJobQueryImpl jobQuery);

    // 更新指定部署下所有记录的租户ID
    void updateJobTenantIdForDeployment(String deploymentId, String newTenantId);
    
}
