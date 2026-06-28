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
package org.flowable.entitylink.service.impl;

import java.util.Collection;
import java.util.List;

import org.flowable.common.engine.impl.service.CommonServiceImpl;
import org.flowable.entitylink.api.InternalEntityLinkQuery;
import org.flowable.entitylink.api.history.HistoricEntityLink;
import org.flowable.entitylink.api.history.HistoricEntityLinkService;
import org.flowable.entitylink.service.EntityLinkServiceConfiguration;
import org.flowable.entitylink.service.impl.persistence.entity.HistoricEntityLinkEntity;
import org.flowable.entitylink.service.impl.persistence.entity.HistoricEntityLinkEntityManager;

/**
 * @author Tijs Rademakers
 */
public class HistoricEntityLinkServiceImpl extends CommonServiceImpl<EntityLinkServiceConfiguration> implements HistoricEntityLinkService {

    public HistoricEntityLinkServiceImpl(EntityLinkServiceConfiguration entityLinkServiceConfiguration) {
        super(entityLinkServiceConfiguration);
    }
    
    @Override
    public HistoricEntityLink getHistoricEntityLink(String id) {
        return getHistoricEntityLinkEntityManager().findById(id);
    }
    
    // 查询与指定实体共享相同根作用域的历史实体关联
    @Override
    public List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdAndScopeType(String scopeId, String scopeType, String linkType) {
        return getHistoricEntityLinkEntityManager().findHistoricEntityLinksWithSameRootScopeForScopeIdAndScopeType(scopeId, scopeType, linkType);
    }

    // 批量查询与指定实体集合共享相同根作用域的历史实体关联
    @Override
    public List<HistoricEntityLink> findHistoricEntityLinksWithSameRootScopeForScopeIdsAndScopeType(Collection<String> scopeIds, String scopeType, String linkType) {
        return getHistoricEntityLinkEntityManager().findHistoricEntityLinksWithSameRootScopeForScopeIdsAndScopeType(scopeIds, scopeType, linkType);
    }

    // 创建实体关联实例
    @Override
    @SuppressWarnings("unchecked")
    public InternalEntityLinkQuery<HistoricEntityLink> createInternalHistoricEntityLinkQuery() {
        return (InternalEntityLinkQuery) getHistoricEntityLinkEntityManager().createInternalHistoricEntityLinkQuery();
    }
    
    // 创建实体关联实例
    @Override
    public HistoricEntityLink createHistoricEntityLink() {
        return getHistoricEntityLinkEntityManager().create();
    }
    
    @Override
    public void insertHistoricEntityLink(HistoricEntityLink entityLink, boolean fireCreateEvent) {
        getHistoricEntityLinkEntityManager().insert((HistoricEntityLinkEntity) entityLink, fireCreateEvent);
    }
    
    // 删除实体关联
    @Override
    public void deleteHistoricEntityLink(String id) {
        getHistoricEntityLinkEntityManager().delete(id);
    }
    
    // 删除实体关联
    @Override
    public void deleteHistoricEntityLink(HistoricEntityLink entityLink) {
        getHistoricEntityLinkEntityManager().delete((HistoricEntityLinkEntity) entityLink);
    }
    
    // 按作用域ID和类型删除历史实体关联
    @Override
    public void deleteHistoricEntityLinksByScopeIdAndScopeType(String scopeId, String scopeType) {
        getHistoricEntityLinkEntityManager().deleteHistoricEntityLinksByScopeIdAndScopeType(scopeId, scopeType);
    }
    
    // 删除实体关联
    @Override
    public void deleteHistoricEntityLinksByScopeIdOrReferenceScopeIdAndScopeType(String id, String scopeType) {
        getHistoricEntityLinkEntityManager().deleteHistoricEntityLinksByScopeIdOrReferenceScopeIdAndScopeType(id, scopeType);
    }

    // 按作用域定义ID和类型删除历史实体关联
    @Override
    public void deleteHistoricEntityLinksByScopeDefinitionIdAndScopeType(String scopeDefinitionId, String scopeType) {
        getHistoricEntityLinkEntityManager().deleteHistoricEntityLinksByScopeDefinitionIdAndScopeType(scopeDefinitionId, scopeType);
    }
    
    // 批量删除指定作用域类型和ID集合对应的历史实体关联
    @Override
    public void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIds(String scopeType, Collection<String> scopeIds) {
        getHistoricEntityLinkEntityManager().bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIds(scopeType, scopeIds);
    }

    // 批量删除实体关联
    @Override
    public void bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIdsOrReferenceScopeIds(String scopeType, Collection<String> ids) {
        getHistoricEntityLinkEntityManager().bulkDeleteHistoricEntityLinksForScopeTypeAndScopeIdsOrReferenceScopeIds(scopeType, ids);
    }

    // 清理不存在的流程实例对应的历史实体关联
    @Override
    public void deleteHistoricEntityLinksForNonExistingProcessInstances() {
        getHistoricEntityLinkEntityManager().deleteHistoricEntityLinksForNonExistingProcessInstances();
    }
    
    // 清理不存在的案例实例对应的历史实体关联
    @Override
    public void deleteHistoricEntityLinksForNonExistingCaseInstances() {
        getHistoricEntityLinkEntityManager().deleteHistoricEntityLinksForNonExistingCaseInstances();
    }

    public HistoricEntityLinkEntityManager getHistoricEntityLinkEntityManager() {
        return configuration.getHistoricEntityLinkEntityManager();
    }
}
