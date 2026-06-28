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
package org.flowable.task.service.impl.persistence.entity;

import java.util.List;
import java.util.Map;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskBuilder;
import org.flowable.task.api.TaskInfo;
import org.flowable.task.service.impl.TaskQueryImpl;

public interface TaskEntityManager extends EntityManager<TaskEntity> {

    /**
     * Creates {@link TaskEntity} according to {@link TaskInfo} template
     *
     * @param taskBuilder template to use when the task is created
     * @return created task entity
     */
    TaskEntity createTask(TaskBuilder taskBuilder);

    // 变更任务的办理人
    void changeTaskAssignee(TaskEntity taskEntity, String assignee);

    // 变更任务的负责人
    void changeTaskOwner(TaskEntity taskEntity, String owner);

    // 根据执行实例ID查找关联记录
    List<TaskEntity> findTasksByExecutionId(String executionId);

    // 根据流程实例ID查找关联记录
    List<TaskEntity> findTasksByProcessInstanceId(String processInstanceId);
    
    // 根据作用域ID和作用域类型查找记录
    List<TaskEntity> findTasksByScopeIdAndScopeType(String scopeId, String scopeType);
    
    // 根据子作用域ID和作用域类型查找记录
    List<TaskEntity> findTasksBySubScopeIdAndScopeType(String subScopeId, String scopeType);

    // 根据查询条件查找记录
    List<Task> findTasksByQueryCriteria(TaskQueryImpl taskQuery);

    // 根据查询条件查找记录
    List<Task> findTasksWithRelatedEntitiesByQueryCriteria(TaskQueryImpl taskQuery);

    // 根据查询条件查找记录
    long findTaskCountByQueryCriteria(TaskQueryImpl taskQuery);

    // 通过原生SQL查询记录
    List<Task> findTasksByNativeQuery(Map<String, Object> parameterMap);

    // 通过原生SQL查询记录
    long findTaskCountByNativeQuery(Map<String, Object> parameterMap);

    // 根据父任务ID查找子任务
    List<Task> findTasksByParentTaskId(String parentTaskId);

    // 更新指定部署下所有记录的租户ID
    void updateTaskTenantIdForDeployment(String deploymentId, String newTenantId);
    
    // 批量更新所有记录的关联实体计数标志
    void updateAllTaskRelatedEntityCountFlags(boolean configProperty);
    
    // 根据执行实例ID删除关联记录
    void deleteTasksByExecutionId(String executionId);
}