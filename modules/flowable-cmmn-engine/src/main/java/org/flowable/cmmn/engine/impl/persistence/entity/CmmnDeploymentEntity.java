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

package org.flowable.cmmn.engine.impl.persistence.entity;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.flowable.cmmn.api.repository.CmmnDeployment;
import org.flowable.cmmn.engine.impl.persistence.entity.deploy.CaseDefinitionCacheEntry;
import org.flowable.common.engine.api.repository.EngineResource;
import org.flowable.common.engine.impl.persistence.entity.Entity;

/**
 * @author Tijs Rademakers
 * @author Joram Barrez
 */
public interface CmmnDeploymentEntity extends CmmnDeployment, Entity {

    // 添加资源
    void addResource(CmmnResourceEntity resource);

    void addDeployedArtifact(Object deployedArtifact);

    <T> List<T> getDeployedArtifacts(Class<T> clazz);
    
    // 添加案例定义缓存进入
    void addCaseDefinitionCacheEntry(String caseDefinitionId, CaseDefinitionCacheEntry caseDefinitionCacheEntry);

    // 获取案例定义缓存进入
    CaseDefinitionCacheEntry getCaseDefinitionCacheEntry(String caseDefinitionId);

    // 设置名称
    void setName(String name);

    // 设置分类
    void setCategory(String category);
    
    // 设置键
    void setKey(String key);

    // 设置租户ID
    void setTenantId(String tenantId);

    // 设置父级部署ID
    void setParentDeploymentId(String parentDeploymentId);

    // 设置资源
    void setResources(Map<String, EngineResource> resources);

    // 设置部署时间
    void setDeploymentTime(Date deploymentTime);

    // 判断是否为新
    @Override
    boolean isNew();

    // 设置新
    void setNew(boolean isNew);
}