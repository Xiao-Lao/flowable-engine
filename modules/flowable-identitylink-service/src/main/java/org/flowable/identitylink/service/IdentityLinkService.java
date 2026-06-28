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
package org.flowable.identitylink.service;

import java.util.Collection;
import java.util.List;

import org.flowable.identitylink.api.history.HistoricIdentityLink;
import org.flowable.identitylink.service.impl.persistence.entity.IdentityLinkEntity;

/**
 * Service which provides access to variables.
 * 
 * @author Tijs Rademakers
 */
public interface IdentityLinkService {
    
    IdentityLinkEntity getIdentityLink(String id);
    
    // 按任务ID查询身份关联
    List<IdentityLinkEntity> findIdentityLinksByTaskId(String taskId);
    
    // 按流程实例ID查询身份关联
    List<IdentityLinkEntity> findIdentityLinksByProcessInstanceId(String processInstanceId);
    
    // 按作用域ID和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinksByScopeIdAndType(String scopeId, String scopeType);
    
    // 按子作用域ID和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinksBySubScopeIdAndType(String subScopeId, String scopeType);
    
    // 按流程定义ID查询身份关联
    List<IdentityLinkEntity> findIdentityLinksByProcessDefinitionId(String processDefinitionId);
    
    // 按作用域定义ID和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinksByScopeDefinitionIdAndType(String scopeDefinitionId, String scopeType);
    
    // 为任务添加候选用户
    IdentityLinkEntity addCandidateUser(String taskId, String userId);
    
    // 批量为任务添加候选用户
    List<IdentityLinkEntity> addCandidateUsers(String taskId, Collection<String> candidateUsers);
    
    // 为任务添加候选组
    IdentityLinkEntity addCandidateGroup(String taskId, String groupId);
    
    // 批量为任务添加候选组
    List<IdentityLinkEntity> addCandidateGroups(String taskId, Collection<String> candidateGroups);
    
    // 创建身份关联实例
    IdentityLinkEntity createProcessInstanceIdentityLink(String processInstanceId, String userId, String groupId, String type);
    
    // 创建身份关联实例
    IdentityLinkEntity createScopeIdentityLink(String scopeDefinitionId, String scopeId, String scopeType, String userId, String groupId, String type);
    // 创建身份关联实例
    IdentityLinkEntity createSubScopeIdentityLink(String scopeDefinitionId, String scopeId, String subScopeId, String scopeType, 
                    String userId, String groupId, String type);
    
    // 创建身份关联实例
    IdentityLinkEntity createTaskIdentityLink(String taskId, String userId, String groupId, String type);
    
    // 创建身份关联实例
    IdentityLinkEntity createProcessDefinitionIdentityLink(String processDefinitionId, String userId, String groupId);
    
    // 创建身份关联实例
    IdentityLinkEntity createScopeDefinitionIdentityLink(String scopeDefinitionId, String scopeType, String userId, String groupId);
    
    // 创建身份关联实例
    IdentityLinkEntity createIdentityLink();

    // 从历史身份关联恢复创建运行时身份关联
    IdentityLinkEntity createIdentityLinkFromHistoricIdentityLink(HistoricIdentityLink historicIdentityLink);

    void insertIdentityLink(IdentityLinkEntity identityLink);
    
    // 删除身份关联
    void deleteIdentityLink(IdentityLinkEntity identityLink);
    
    // 删除流程实例上指定的身份关联
    List<IdentityLinkEntity> deleteProcessInstanceIdentityLink(String processInstanceId, String userId, String groupId, String type);
    
    // 删除作用域上指定的身份关联
    List<IdentityLinkEntity> deleteScopeIdentityLink(String scopeId, String scopeType, String userId, String groupId, String type);
    
    // 删除任务上指定的身份关联
    List<IdentityLinkEntity> deleteTaskIdentityLink(String taskId, List<IdentityLinkEntity> currentIdentityLinks, String userId, String groupId, String type);
    
    // 删除流程定义上指定的身份关联
    List<IdentityLinkEntity> deleteProcessDefinitionIdentityLink(String processDefinitionId, String userId, String groupId);
    
    // 删除作用域定义上指定的身份关联
    List<IdentityLinkEntity> deleteScopeDefinitionIdentityLink(String scopeDefinitionId, String scopeType, String userId, String groupId);
    
    // 按任务ID删除所有身份关联
    void deleteIdentityLinksByTaskId(String taskId);
    
    // 删除身份关联
    void deleteIdentityLinksByProcessDefinitionId(String processDefinitionId);
    
    // 删除身份关联
    void deleteIdentityLinksByScopeDefinitionIdAndType(String scopeDefinitionId, String scopeType);
    
    // 删除身份关联
    void deleteIdentityLinksByScopeIdAndType(String scopeId, String scopeType);
    
    // 按流程实例ID删除所有身份关联
    void deleteIdentityLinksByProcessInstanceId(String processInstanceId);
    
    // 批量删除指定作用域ID集合和类型对应的身份关联
    void bulkDeleteIdentityLinksForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType);
    
}
