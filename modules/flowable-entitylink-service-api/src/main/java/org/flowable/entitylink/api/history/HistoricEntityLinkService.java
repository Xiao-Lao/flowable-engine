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
package org.flowable.entitylink.api.history;

import java.util.Collection;
import java.util.List;

import org.flowable.entitylink.api.InternalEntityLinkQuery;

/**
 * Service which provides access to historic entity links.
 * 
 * @author Tijs Rademakers
 */
public interface HistoricEntityLinkService {
    
    HistoricEntityLink getHistoricEntityLink(String id);
    
    // 查询实体关联
    default List<HistoricEntityLink> findHistoricEntityLinksByScopeIdAndScopeType(String scopeId, String scopeType, String linkType) {
        return createInternalHistoricEntityLinkQuery()
                .scopeId(scopeId)
                .scopeType(scopeType)
                .linkType(linkType)
                .list();
    }

    // 查询与指定实体共享相同根作用域的历史实体关联
    List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdAndScopeType(String scopeId, String scopeType, String linkType);
    
    // 批量查询与指定实体集合共享相同根作用域的历史实体关联
    List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType, String linkType);

    // 按引用作用域ID和类型查询历史实体关联
    default List<HistoricEntityLink> findHistoricEntityLinksByReferenceScopeIdAndType(String referenceScopeId, String scopeType, String linkType) {
        return createInternalHistoricEntityLinkQuery()
                .referenceScopeId(referenceScopeId)
                .referenceScopeType(scopeType)
                .linkType(linkType)
                .list();
    }

    // 按作用域定义ID和类型查询历史实体关联
    default List<HistoricEntityLink> findHistoricEntityLinksByScopeDefinitionIdAndScopeType(String scopeDefinitionId, String scopeType, String linkType) {
        return createInternalHistoricEntityLinkQuery()
                .scopeDefinitionId(scopeDefinitionId)
                .scopeType(scopeType)
                .linkType(linkType)
                .list();
    }

    // 创建实体关联实例
    InternalEntityLinkQuery<HistoricEntityLink> createInternalHistoricEntityLinkQuery();

    // 创建实体关联实例
    HistoricEntityLink createHistoricEntityLink();
    
    void insertHistoricEntityLink(HistoricEntityLink entityLink, boolean fireCreateEvent);
    
    // 删除实体关联
    void deleteHistoricEntityLink(String id);
    
    // 删除实体关联
    void deleteHistoricEntityLink(HistoricEntityLink entityLink);
    
    // 按作用域ID和类型删除历史实体关联
    void deleteHistoricEntityLinksByScopeIdAndScopeType(String scopeId, String scopeType);
    
    /**
     * Delete every historic entity link where the given id appears as either the scope id
     * (with the given scope type) or the reference scope id (with the given reference scope type).
     * Used when an entity is removed from history to ensure no orphan rows are left pointing at it
     * from either direction.
     */
    void deleteHistoricEntityLinksByScopeIdOrReferenceScopeIdAndScopeType(String id, String scopeType);

    // 按作用域定义ID和类型删除历史实体关联
    void deleteHistoricEntityLinksByScopeDefinitionIdAndScopeType(String scopeDefinitionId, String scopeType);
    
    // 批量删除指定作用域类型和ID集合对应的历史实体关联
    void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIds(String scopeType, Collection<String> scopeIds);

    /**
     * Bulk variant of {@link #deleteHistoricEntityLinksByScopeIdOrReferenceScopeIdAndScopeType(String, String)}.
     */
    void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIdsOrReferenceScopeIds(String scopeType, Collection<String> ids);
    
    // 清理不存在的流程实例对应的历史实体关联
    void deleteHistoricEntityLinksForNonExistingProcessInstances();
    
    // 清理不存在的案例实例对应的历史实体关联
    void deleteHistoricEntityLinksForNonExistingCaseInstances();
}
