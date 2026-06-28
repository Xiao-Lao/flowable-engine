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
package org.flowable.identitylink.service.impl.persistence.entity;

import java.util.Collection;
import java.util.List;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.identitylink.api.history.HistoricIdentityLink;

/**
 * @author Joram Barrez
 */
public interface IdentityLinkEntityManager extends EntityManager<IdentityLinkEntity> {

    // 从历史身份关联恢复创建运行时身份关联
    IdentityLinkEntity createIdentityLinkFromHistoricIdentityLink(HistoricIdentityLink historicIdentityLink);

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

    // 按任务、用户、组和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinkByTaskUserGroupAndType(String taskId, String userId, String groupId, String type);

    // 按流程实例、用户、组和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinkByProcessInstanceUserGroupAndType(String processInstanceId, String userId, String groupId, String type);

    // 按流程定义、用户和组查询身份关联
    List<IdentityLinkEntity> findIdentityLinkByProcessDefinitionUserAndGroup(String processDefinitionId, String userId, String groupId);
    
    // 按作用域、用户、组和类型查询身份关联
    List<IdentityLinkEntity> findIdentityLinkByScopeIdScopeTypeUserGroupAndType(String scopeId, String scopeType, String userId, String groupId, String type);

    // 按作用域定义、用户和组查询身份关联
    List<IdentityLinkEntity> findIdentityLinkByScopeDefinitionScopeTypeUserAndGroup(String scopeDefinitionId, String scopeType, String userId, String groupId);

    // 创建流程实例与用户/组的身份关联
    IdentityLinkEntity addProcessInstanceIdentityLink(String processInstanceId, String userId, String groupId, String type);
    
    // 创建作用域级别的身份关联
    IdentityLinkEntity addScopeIdentityLink(String scopeDefinitionId, String scopeId, String scopeType, String userId, String groupId, String type);
    
    // 创建子作用域级别的身份关联
    IdentityLinkEntity addSubScopeIdentityLink(String scopeDefinitionId, String scopeId, String subScopeId, String scopeType, 
                    String userId, String groupId, String type);
    
    // 创建任务与用户/组的身份关联
    IdentityLinkEntity addTaskIdentityLink(String taskId, String userId, String groupId, String type);

    // 创建流程定义与用户/组的身份关联
    IdentityLinkEntity addProcessDefinitionIdentityLink(String processDefinitionId, String userId, String groupId);
    
    // 创建作用域定义与用户/组的身份关联
    IdentityLinkEntity addScopeDefinitionIdentityLink(String scopeDefinitionId, String scopeType, String userId, String groupId);

    // 为任务添加候选用户
    IdentityLinkEntity addCandidateUser(String taskId, String userId);

    // 批量为任务添加候选用户
    List<IdentityLinkEntity> addCandidateUsers(String taskId, Collection<String> candidateUsers);

    // 为任务添加候选组
    IdentityLinkEntity addCandidateGroup(String taskId, String groupId);

    // 批量为任务添加候选组
    List<IdentityLinkEntity> addCandidateGroups(String taskId, Collection<String> candidateGroups);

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

    // 按流程定义删除所有身份关联
    void deleteIdentityLinksByProcDef(String processDefId);
    
    // 按流程实例ID删除所有身份关联
    void deleteIdentityLinksByProcessInstanceId(String processInstanceId);

    // 按作用域ID和类型删除身份关联
    void deleteIdentityLinksByScopeIdAndScopeType(String scopeId, String scopeType);
    
    // 按作用域定义ID和类型删除身份关联
    void deleteIdentityLinksByScopeDefinitionIdAndScopeType(String scopeDefinitionId, String scopeType);
    
    // 批量删除指定作用域ID集合和类型对应的身份关联
    void bulkDeleteIdentityLinksForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType);

}