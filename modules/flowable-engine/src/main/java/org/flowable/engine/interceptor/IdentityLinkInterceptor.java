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
package org.flowable.engine.interceptor;

import org.flowable.engine.impl.persistence.entity.ExecutionEntity;
import org.flowable.identitylink.service.impl.persistence.entity.IdentityLinkEntity;
import org.flowable.task.service.impl.persistence.entity.TaskEntity;

public interface IdentityLinkInterceptor {

    // 在任务完成时处理身份关联（如记录参与者等）
    void handleCompleteTask(TaskEntity task);
    
    // 在添加任务身份关联时的拦截处理
    void handleAddIdentityLinkToTask(TaskEntity taskEntity, IdentityLinkEntity identityLinkEntity);
    
    // 在设置任务办理人时添加身份关联
    void handleAddAssigneeIdentityLinkToTask(TaskEntity taskEntity, String assignee);
    
    // 在设置任务拥有者时添加身份关联
    void handleAddOwnerIdentityLinkToTask(TaskEntity taskEntity, String owner);
    
    void handleCreateProcessInstance(ExecutionEntity processInstanceExecution);
    
    void handleCreateSubProcessInstance(ExecutionEntity subProcessInstanceExecution, ExecutionEntity superExecution);
}
