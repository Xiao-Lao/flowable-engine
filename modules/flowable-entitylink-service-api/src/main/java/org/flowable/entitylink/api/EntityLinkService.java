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
package org.flowable.entitylink.api;

import java.util.List;

/**
 * Service which provides access to entity links.
 * 
 * @author Tijs Rademakers
 */
public interface EntityLinkService {
    
    // 按作用域ID和类型查询实体关联
    default List<EntityLink> findEntityLinksByScopeIdAndType(String scopeId, String scopeType, String linkType) {
        return createInternalEntityLinkQuery()
                .scopeId(scopeId)
                .scopeType(scopeType)
                .linkType(linkType)
                .list();
    }

    // 查询实体关联
    default List<EntityLink> findEntityLinksByRootScopeIdAndRootType(String scopeId, String scopeType) {
        return createInternalEntityLinkQuery()
                .rootScopeId(scopeId)
                .rootScopeType(scopeType)
                .list();
    }

    // 查询与指定实体共享相同根作用域的实体关联
    List<EntityLink> findEntityLinksWithSameRootScopeForScopeIdAndScopeType(String scopeId, String scopeType, String linkType);
    
    // 按引用作用域ID和类型查询实体关联
    default List<EntityLink> findEntityLinksByReferenceScopeIdAndType(String referenceScopeId, String scopeType, String linkType) {
        return createInternalEntityLinkQuery()
                .referenceScopeId(referenceScopeId)
                .referenceScopeType(scopeType)
                .linkType(linkType)
                .list();
    }

    // 创建实体关联实例
    InternalEntityLinkQuery<EntityLink> createInternalEntityLinkQuery();
    
    // 创建实体关联实例
    EntityLink createEntityLink();
    
    void insertEntityLink(EntityLink entityLink);
    
    // 按作用域ID和类型删除实体关联
    void deleteEntityLinksByScopeIdAndType(String scopeId, String scopeType);

    // 按根作用域ID和类型删除实体关联
    void deleteEntityLinksByRootScopeIdAndType(String scopeId, String scopeType);
    
}
