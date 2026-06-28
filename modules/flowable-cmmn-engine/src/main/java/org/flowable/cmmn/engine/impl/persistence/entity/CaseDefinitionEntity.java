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

import java.util.List;

import org.flowable.cmmn.api.repository.CaseDefinition;
import org.flowable.common.engine.impl.persistence.entity.Entity;
import org.flowable.identitylink.service.impl.persistence.entity.IdentityLinkEntity;

public interface CaseDefinitionEntity extends Entity, CaseDefinition {
    
    // 设置名称
    void setName(String name);
    
    // 设置描述
    void setDescription(String description);
    
    // 设置分类
    void setCategory(String category);

    // 设置版本
    void setVersion(int version);
    
    // 设置键
    void setKey(String key);
    
    // 设置资源名称
    void setResourceName(String resourceName);
    
    // 设置部署ID
    void setDeploymentId(String deploymentId);
    
    void setHasGraphicalNotation(boolean hasGraphicalNotation);
    
    // 设置图资源名称
    void setDiagramResourceName(String diagramResourceName);
    
    // 设置是否有启动表单键
    void setHasStartFormKey(boolean hasStartFormKey);
    
    // 设置租户ID
    void setTenantId(String tenantId);

    // 获取身份关联
    List<IdentityLinkEntity> getIdentityLinks();
}
