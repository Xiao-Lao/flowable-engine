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
package org.flowable.task.service;

import java.util.List;

import org.flowable.common.engine.impl.AbstractEngineConfiguration;
import org.flowable.common.engine.impl.interceptor.CommandExecutor;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskBuilder;
import org.flowable.task.api.TaskQuery;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

/**
 * Service which provides access to {@link Task} and form related operations.
 * 
 * @author Tom Baeyens
 * @author Joram Barrez
 */
public interface TaskService {

    TaskEntity getTask(String id);
    
    // 根据执行实例ID查找关联记录
    List<TaskEntity> findTasksByExecutionId(String executionId);
    
    // 根据流程实例ID查找关联记录
    List<TaskEntity> findTasksByProcessInstanceId(String processInstanceId);
    
    // 根据父任务ID查找子任务
    List<Task> findTasksByParentTaskId(String parentTaskId);
    
    // 根据子作用域ID和作用域类型查找记录
    List<TaskEntity> findTasksBySubScopeIdScopeType(String subScopeId, String scopeType);

    // 创建任务查询对象
    TaskQuery createTaskQuery(CommandExecutor commandExecutor, AbstractEngineConfiguration engineConfiguration);
    
    // 变更任务的办理人
    void changeTaskAssignee(TaskEntity taskEntity, String userId);
    
    // 变更任务的负责人
    void changeTaskOwner(TaskEntity taskEntity, String ownerId);
    
    // 更新指定部署下所有记录的租户ID
    void updateTaskTenantIdForDeployment(String deploymentId, String tenantId);
    
    // 更新任务
    void updateTask(TaskEntity taskEntity, boolean fireUpdateEvent);
    
    // 批量更新所有记录的关联实体计数标志
    void updateAllTaskRelatedEntityCountFlags(boolean configProperty);
    
    // 创建任务实例
    TaskEntity createTask();
    
    // 创建任务实例
    TaskEntity createTask(TaskBuilder taskBuilder);
    
    // 插入任务记录到数据库
    void insertTask(TaskEntity taskEntity, boolean fireCreateEvent);
    
    // 删除任务
    void deleteTask(TaskEntity task, boolean fireEvents);
    
    // 根据执行实例ID删除关联记录
    void deleteTasksByExecutionId(String executionId);
}
