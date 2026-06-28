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

import org.flowable.identitylink.api.IdentityLink;
import org.flowable.task.api.Task;

/**
 * @author Tijs Rademakers
 */
public interface InternalTaskAssignmentManager {
    
    // 变更任务的办理人
    void changeAssignee(Task task, String assignee);
    
    // 变更任务的负责人
    void changeOwner(Task task, String owner);
    
    // 添加候选人用户
    void addCandidateUser(Task task, IdentityLink identityLink);

    // 添加候选人用户s
    void addCandidateUsers(Task task, List<IdentityLink> candidateUsers);
    
    // 添加候选人组
    void addCandidateGroup(Task task, IdentityLink identityLink);

    // 添加候选人组s
    void addCandidateGroups(Task task, List<IdentityLink> candidateGroups);
    
    // 添加用户身份关联
    void addUserIdentityLink(Task task, IdentityLink identityLink);

    // 添加组身份关联
    void addGroupIdentityLink(Task task, IdentityLink identityLink);

    // 删除用户身份关联
    void deleteUserIdentityLink(Task task, IdentityLink identityLink);
    
    // 删除组身份关联
    void deleteGroupIdentityLink(Task task, IdentityLink identityLink);
}
