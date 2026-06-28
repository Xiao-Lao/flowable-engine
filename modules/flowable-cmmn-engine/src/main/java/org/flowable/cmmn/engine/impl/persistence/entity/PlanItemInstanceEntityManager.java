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
package org.flowable.cmmn.engine.impl.persistence.entity;

import java.util.List;

import org.flowable.cmmn.api.history.HistoricPlanItemInstance;
import org.flowable.cmmn.api.runtime.PlanItemInstance;
import org.flowable.cmmn.api.runtime.PlanItemInstanceQuery;
import org.flowable.cmmn.engine.impl.runtime.PlanItemInstanceQueryImpl;
import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

/**
 * @author Joram Barrez
 */
public interface PlanItemInstanceEntityManager extends EntityManager<PlanItemInstanceEntity> {

    PlanItemInstanceEntity create(HistoricPlanItemInstance historicPlanItemInstance);

    /**
     * Returns a builder to create a new plan item instance.
     * @return the plan item instance builder
     */
    PlanItemInstanceEntityBuilder createPlanItemInstanceEntityBuilder();

    // 创建计划项实例查询
    PlanItemInstanceQuery createPlanItemInstanceQuery();

    // 统计条件数量
    long countByCriteria(PlanItemInstanceQuery planItemInstanceQuery);
    
    // 查找条件
    List<PlanItemInstance> findByCriteria(PlanItemInstanceQuery planItemInstanceQuery);

    // 查找变量条件
    List<PlanItemInstance> findWithVariablesByCriteria(PlanItemInstanceQueryImpl planItemInstanceQuery);

    // 查找案例实例ID
    List<PlanItemInstanceEntity> findByCaseInstanceId(String caseInstanceId);

    // 查找阶段计划项实例ID
    List<PlanItemInstanceEntity> findByStagePlanItemInstanceId(String stagePlanItemInstanceId);
    
    // 查找案例实例ID和计划项ID
    List<PlanItemInstanceEntity> findByCaseInstanceIdAndPlanItemId(String caseInstanceId, String planItemId);
    
    // 查找引用ID
    List<PlanItemInstanceEntity> findByReferenceId(String referenceId);

    // 查找阶段实例ID和计划项ID
    List<PlanItemInstanceEntity> findByStageInstanceIdAndPlanItemId(String stageInstanceId, String planItemId);

    // 查找案例实例ID和类型和状态
    List<PlanItemInstanceEntity> findByCaseInstanceIdAndTypeAndState(String caseInstanceId, List<String> planItemDefinitionTypes,
            List<String> states, boolean ended);

    // 更新人工任务计划项实例办理人
    PlanItemInstanceEntity updateHumanTaskPlanItemInstanceAssignee(TaskEntity taskEntity, String assignee);

    // 更新人工任务计划项实例已完成
    PlanItemInstanceEntity updateHumanTaskPlanItemInstanceCompletedBy(TaskEntity taskEntity, String assignee);
    
    // 更新计划项实例案例定义ID
    void updatePlanItemInstancesCaseDefinitionId(String caseInstanceId, String caseDefinitionId);

    void deleteSentryRelatedData(String planItemId);

    // 删除案例定义ID
    void deleteByCaseDefinitionId(String caseDefinitionId);

    // 删除阶段实例ID
    void deleteByStageInstanceId(String stageInstanceId);

    // 删除案例实例ID
    void deleteByCaseInstanceId(String caseInstanceId);

}
