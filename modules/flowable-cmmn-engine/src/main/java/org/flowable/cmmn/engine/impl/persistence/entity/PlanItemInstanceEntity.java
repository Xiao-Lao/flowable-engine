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

import org.flowable.cmmn.api.delegate.DelegatePlanItemInstance;
import org.flowable.common.engine.impl.db.HasRevision;
import org.flowable.common.engine.impl.persistence.entity.Entity;
import org.flowable.variable.api.delegate.VariableScope;
import org.flowable.variable.service.impl.persistence.entity.VariableInstanceEntity;

/**
 * @author Joram Barrez
 */
public interface PlanItemInstanceEntity extends Entity, HasRevision, DelegatePlanItemInstance, EntityWithSentryPartInstances, PlanItemInstanceContainer {
    
    // 获取阶段计划项实例实体
    PlanItemInstanceEntity getStagePlanItemInstanceEntity();

    // 获取父级变量作用域
    VariableScope getParentVariableScope();
    
    // 判断是否为已规划激活迁移
    boolean isPlannedForActivationInMigration();
    // 设置已规划激活迁移
    void setPlannedForActivationInMigration(boolean plannedForActivationInMigration);

    // 判断是否为状态变更未处理
    boolean isStateChangeUnprocessed();
    // 设置状态变更未处理
    void setStateChangeUnprocessed(boolean stateChangeUnprocessed);


    // 获取查询变量
    List<VariableInstanceEntity> getQueryVariables();
}
