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

import org.flowable.cmmn.api.repository.CmmnDeployment;
import org.flowable.cmmn.api.repository.CmmnDeploymentQuery;
import org.flowable.common.engine.impl.persistence.entity.EntityManager;

/**
 * @author Joram Barrez
 */
public interface CmmnDeploymentEntityManager extends EntityManager<CmmnDeploymentEntity> {

    CmmnDeploymentEntity findLatestDeploymentByName(String deploymentName);
    
    // 获取部署资源名称
    List<String> getDeploymentResourceNames(String deploymentId);

    void deleteDeploymentAndRelatedData(String deploymentId, boolean cascade);
    
    // 创建部署查询
    CmmnDeploymentQuery createDeploymentQuery();
    
    // 查找部署查询条件
    List<CmmnDeployment> findDeploymentsByQueryCriteria(CmmnDeploymentQuery deploymentQuery);
    
    // 查找部署数量查询条件
    long findDeploymentCountByQueryCriteria(CmmnDeploymentQuery deploymentQuery);

}