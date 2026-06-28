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

import org.flowable.job.api.Job;
import org.flowable.job.service.impl.TimerJobQueryImpl;
import org.flowable.job.service.impl.persistence.entity.TimerJobEntity;

/**
 * @author Tijs Rademakers
 * @author Vasile Dirla
 */
public interface TimerJobDataManager extends JobInfoDataManager<TimerJobEntity> {

    // 根据关联ID查找作业
    TimerJobEntity findJobByCorrelationId(String correlationId);

    // 根据类型和流程定义ID查找记录
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionId(String jobHandlerType, String processDefinitionId);

    // 根据组合条件查找作业
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyNoTenantId(String jobHandlerType, String processDefinitionKey);

    // 根据组合条件查找作业
    List<TimerJobEntity> findJobsByTypeAndProcessDefinitionKeyAndTenantId(String jobHandlerType, String processDefinitionKey, String tenantId);

    // 根据作用域ID和作用域类型查找记录
    List<TimerJobEntity> findJobsByScopeIdAndSubScopeId(String scopeId, String subScopeId);

    // 根据查询条件查找记录
    List<Job> findJobsByQueryCriteria(TimerJobQueryImpl jobQuery);

    // 根据查询条件查找记录
    long findJobCountByQueryCriteria(TimerJobQueryImpl jobQuery);

    // 批量删除记录
    void bulkDeleteWithoutRevision(List<TimerJobEntity> timerJobEntities);

}
