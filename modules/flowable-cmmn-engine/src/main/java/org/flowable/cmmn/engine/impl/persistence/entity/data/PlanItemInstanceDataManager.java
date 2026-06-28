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
package org.flowable.cmmn.engine.impl.persistence.entity.data;

import java.util.List;

import org.flowable.cmmn.api.runtime.PlanItemInstance;
import org.flowable.cmmn.engine.impl.persistence.entity.PlanItemInstanceEntity;
import org.flowable.cmmn.engine.impl.runtime.PlanItemInstanceQueryImpl;
import org.flowable.common.engine.impl.persistence.entity.data.DataManager;

/**
 * @author Joram Barrez
 */
public interface PlanItemInstanceDataManager extends DataManager<PlanItemInstanceEntity> {
    
    // 查找案例实例ID
    List<PlanItemInstanceEntity> findByCaseInstanceId(String caseInstanceId);

    // 查找阶段计划项实例ID
    List<PlanItemInstanceEntity> findByStagePlanItemInstanceId(String stagePlanItemInstanceEntity);

    // 查找案例实例ID和计划项ID
    List<PlanItemInstanceEntity> findByCaseInstanceIdAndPlanItemId(String caseInstanceId, String planitemId);
    
    // 查找引用ID
    List<PlanItemInstanceEntity> findByReferenceId(String referenceId);
    
    // 查找阶段实例ID和计划项ID
    List<PlanItemInstanceEntity> findByStageInstanceIdAndPlanItemId(String stageInstanceId, String planItemId);

    // 查找案例实例ID和类型和状态
    List<PlanItemInstanceEntity> findByCaseInstanceIdAndTypeAndState(String caseInstanceId, List<String> planItemDefinitionTypes,
            List<String> states, boolean ended);

    // 查找条件
    List<PlanItemInstance> findByCriteria(PlanItemInstanceQueryImpl planItemInstanceQuery);

    // 查找变量条件
    List<PlanItemInstance> findWithVariablesByCriteria(PlanItemInstanceQueryImpl planItemInstanceQuery);

    // 统计条件数量
    long countByCriteria(PlanItemInstanceQueryImpl planItemInstanceQuery);
    
    // 删除案例定义ID
    void deleteByCaseDefinitionId(String caseDefinitionId);
    
    // 删除阶段实例ID
    void deleteByStageInstanceId(String stageInstanceId);
    
    // 删除案例实例ID
    void deleteByCaseInstanceId(String caseInstanceId);
    
}
