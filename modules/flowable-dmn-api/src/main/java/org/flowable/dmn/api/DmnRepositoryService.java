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
package org.flowable.dmn.api;

import java.io.InputStream;
import java.util.List;

import org.flowable.dmn.model.DmnDefinition;

/**
 * Service providing access to the repository of decision(services) and deployments.
 *
 * @author Tijs Rademakers
 * @author Yvo Swillens
 */
public interface DmnRepositoryService {

    // 创建DMN部署构建器，用于组装和部署决策资源
    DmnDeploymentBuilder createDeployment();

    // 删除指定的部署及其关联的决策定义
    void deleteDeployment(String deploymentId);

    // 创建决策定义查询器
    DmnDecisionQuery createDecisionQuery();

    // 创建原生SQL决策定义查询器
    NativeDecisionQuery createNativeDecisionQuery();

    /**
     * Changes the category of a deployment.
     * 
     * @param deploymentId
     *              The id of the deployment of which the category will be changed.
     * @param category
     *              The new category.
     */
    void setDeploymentCategory(String deploymentId, String category);

    /**
     * Changes the tenant id of a deployment.
     * 
     * @param deploymentId
     *              The id of the deployment of which the tenant identifier will be changed.
     * @param newTenantId
     *              The new tenant identifier.
     */
    void setDeploymentTenantId(String deploymentId, String newTenantId);
    
    /**
     * Changes the parent deployment id of a deployment. This is used to move deployments to a different app deployment parent.
     * 
     * @param deploymentId
     *              The id of the deployment of which the parent deployment identifier will be changed.
     * @param newParentDeploymentId
     *              The new parent deployment identifier.
     */
    void changeDeploymentParentDeploymentId(String deploymentId, String newParentDeploymentId);

    // 获取指定部署中包含的所有资源名称列表
    List<String> getDeploymentResourceNames(String deploymentId);

    // 以输入流形式获取部署中的指定资源
    InputStream getResourceAsStream(String deploymentId, String resourceName);

    // 创建部署查询器
    DmnDeploymentQuery createDeploymentQuery();

    // 创建原生SQL部署查询器
    NativeDmnDeploymentQuery createNativeDeploymentQuery();

    // 根据ID获取决策定义
    DmnDecision getDecision(String decisionId);

    // 获取决策定义对应的DMN XML资源流
    InputStream getDmnResource(String decisionId);

    // 修改决策定义的分类
    void setDecisionCategory(String decisionId, String category);

    // 获取解析后的DMN定义模型对象
    DmnDefinition getDmnDefinition(String decisionId);

    // 获取决策需求图（DRD）的图片流
    InputStream getDecisionRequirementsDiagram(String decisionId);
}
