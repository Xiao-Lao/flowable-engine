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

import org.flowable.identitylink.service.impl.persistence.entity.HistoricIdentityLinkEntity;

/**
 * Service which provides access to historic variables.
 * 
 * @author Tijs Rademakers
 */
public interface HistoricIdentityLinkService {
    
    HistoricIdentityLinkEntity getHistoricIdentityLink(String id);
    
    // 按任务ID查询历史身份关联
    List<HistoricIdentityLinkEntity> findHistoricIdentityLinksByTaskId(String taskId);
    
    // 按流程实例ID查询历史身份关联
    List<HistoricIdentityLinkEntity> findHistoricIdentityLinksByProcessInstanceId(String processInstanceId);
    
    // 按作用域ID和类型查询历史身份关联
    List<HistoricIdentityLinkEntity> findHistoricIdentityLinksByScopeIdAndScopeType(String scopeId, String scopeType);
    
    // 按子作用域ID和类型查询历史身份关联
    List<HistoricIdentityLinkEntity> findHistoricIdentityLinksBySubScopeIdAndScopeType(String subScopeId, String scopeType);

    // 创建身份关联实例
    HistoricIdentityLinkEntity createHistoricIdentityLink();
    
    void insertHistoricIdentityLink(HistoricIdentityLinkEntity identityLink, boolean fireCreateEvent);
    
    // 删除身份关联
    void deleteHistoricIdentityLink(String id);
    
    // 删除身份关联
    void deleteHistoricIdentityLink(HistoricIdentityLinkEntity identityLink);
    
    // 按流程实例ID删除历史身份关联
    void deleteHistoricIdentityLinksByProcessInstanceId(String processInstanceId);
    
    // 按任务ID删除历史身份关联
    void deleteHistoricIdentityLinksByTaskId(String taskId);
    
    // 按作用域ID和类型删除历史身份关联
    void deleteHistoricIdentityLinksByScopeIdAndScopeType(String scopeId, String scopeType);
    
    // 批量删除指定流程实例对应的历史身份关联
    void bulkDeleteHistoricIdentityLinksForProcessInstanceIds(Collection<String> processInstanceIds);
    
    // 批量删除指定任务对应的历史身份关联
    void bulkDeleteHistoricIdentityLinksForTaskIds(Collection<String> taskIds);
    
    // 批量删除指定作用域ID集合对应的历史身份关联
    void bulkDeleteHistoricIdentityLinksByScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType);
    
    // 清理不存在的流程实例对应的历史身份关联
    void deleteHistoricProcessIdentityLinksForNonExistingInstances();
    
    // 清理不存在的案例实例对应的历史身份关联
    void deleteHistoricCaseIdentityLinksForNonExistingInstances();
    
    // 清理不存在的任务对应的历史身份关联
    void deleteHistoricTaskIdentityLinksForNonExistingInstances();
}
