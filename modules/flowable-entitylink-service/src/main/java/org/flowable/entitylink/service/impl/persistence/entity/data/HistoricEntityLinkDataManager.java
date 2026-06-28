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
package org.flowable.entitylink.service.impl.persistence.entity.data;

import java.util.Collection;
import java.util.List;

import org.flowable.common.engine.impl.persistence.entity.data.DataManager;
import org.flowable.entitylink.api.InternalEntityLinkQuery;
import org.flowable.entitylink.api.history.HistoricEntityLink;
import org.flowable.entitylink.service.impl.persistence.entity.HistoricEntityLinkEntity;

/**
 * @author Tijs Rademakers
 */
public interface HistoricEntityLinkDataManager extends DataManager<HistoricEntityLinkEntity> {

    // 查询与指定实体共享相同根作用域的历史实体关联
    List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdAndScopeType(String scopeId, String scopeType, String linkType);
    
    // 批量查询与指定实体集合共享相同根作用域的历史实体关联
    List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType, String linkType);

    // 查询实体关联
    List<HistoricEntityLinkEntity> findHistoricEntityLinksByQuery(InternalEntityLinkQuery<HistoricEntityLinkEntity> query);

    // 查询实体关联
    HistoricEntityLinkEntity findHistoricEntityLinkByQuery(InternalEntityLinkQuery<HistoricEntityLinkEntity> query);
    
    // 删除实体关联
    void deleteHistoricEntityLinksByScopeIdAndType(String scopeId, String scopeType);
    
    // 删除实体关联
    void deleteHistoricEntityLinksByScopeIdOrReferenceScopeIdAndType(String id, String scopeType);

    // 删除实体关联
    void deleteHistoricEntityLinksByScopeDefinitionIdAndType(String scopeDefinitionId, String scopeType);
    
    // 批量删除指定作用域类型和ID集合对应的历史实体关联
    void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIds(String scopeType, Collection<String> scopeIds);

    // 批量删除实体关联
    void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIdsOrReferenceScopeIds(String scopeType, Collection<String> ids);
    
    // 清理不存在的流程实例对应的历史实体关联
    void deleteHistoricEntityLinksForNonExistingProcessInstances();
    
    // 清理不存在的案例实例对应的历史实体关联
    void deleteHistoricEntityLinksForNonExistingCaseInstances();
}
