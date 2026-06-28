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

package org.flowable.cmmn.api.repository;

import java.util.Collection;
import java.util.Set;

import org.flowable.common.engine.api.query.Query;

/**
 * @author Joram Barrez
 */
public interface CaseDefinitionQuery extends Query<CaseDefinitionQuery, CaseDefinition> {

    // 按案例定义ID筛选
    CaseDefinitionQuery caseDefinitionId(String caseDefinitionId);

    // 按多个案例定义ID筛选
    CaseDefinitionQuery caseDefinitionIds(Set<String> caseDefinitionIds);

    // 按案例定义分类筛选
    CaseDefinitionQuery caseDefinitionCategory(String caseDefinitionCategory);

    // 按案例定义分类模糊筛选
    CaseDefinitionQuery caseDefinitionCategoryLike(String caseDefinitionCategoryLike);

    // 排除指定的案例定义分类
    CaseDefinitionQuery caseDefinitionCategoryNotEquals(String categoryNotEquals);

    // 按案例定义名称筛选
    CaseDefinitionQuery caseDefinitionName(String caseDefinitionName);

    // 按案例定义名称模糊筛选
    CaseDefinitionQuery caseDefinitionNameLike(String caseDefinitionNameLike);

    // 按案例定义名称模糊筛选(忽略大小写)
    CaseDefinitionQuery caseDefinitionNameLikeIgnoreCase(String nameLikeIgnoreCase);

    // 按部署ID筛选
    CaseDefinitionQuery deploymentId(String deploymentId);

    // 按多个部署ID筛选
    CaseDefinitionQuery deploymentIds(Set<String> deploymentIds);

    // 按父部署ID筛选
    CaseDefinitionQuery parentDeploymentId(String parentDeploymentId);

    // 按案例定义Key筛选
    CaseDefinitionQuery caseDefinitionKey(String caseDefinitionKey);

    // 按案例定义Key模糊筛选
    CaseDefinitionQuery caseDefinitionKeyLike(String caseDefinitionKeyLike);

    // 按案例定义版本号筛选
    CaseDefinitionQuery caseDefinitionVersion(Integer caseDefinitionVersion);

    // 筛选版本号大于指定值的案例定义
    CaseDefinitionQuery caseDefinitionVersionGreaterThan(Integer caseDefinitionVersion);

    // 筛选版本号大于等于指定值的案例定义
    CaseDefinitionQuery caseDefinitionVersionGreaterThanOrEquals(Integer caseDefinitionVersion);

    // 筛选版本号小于指定值的案例定义
    CaseDefinitionQuery caseDefinitionVersionLowerThan(Integer caseDefinitionVersion);

    // 筛选版本号小于等于指定值的案例定义
    CaseDefinitionQuery caseDefinitionVersionLowerThanOrEquals(Integer caseDefinitionVersion);

    // 仅返回最新版本
    CaseDefinitionQuery latestVersion();

    // 按案例定义资源名称筛选
    CaseDefinitionQuery caseDefinitionResourceName(String resourceName);

    // 按案例定义资源名称模糊筛选
    CaseDefinitionQuery caseDefinitionResourceNameLike(String resourceNameLike);
    
    // 查询启动表单字段
    CaseDefinitionQuery startableByUser(String userId);

    // 查询启动表单字段
    CaseDefinitionQuery startableByUserOrGroups(String userId, Collection<String> groups);

    // 按案例定义租户ID筛选
    CaseDefinitionQuery caseDefinitionTenantId(String tenantId);

    // 按案例定义租户ID模糊筛选
    CaseDefinitionQuery caseDefinitionTenantIdLike(String tenantIdLike);

    // 筛选无租户ID的案例定义
    CaseDefinitionQuery caseDefinitionWithoutTenantId();

    /**
     * Localize case definition name and description to specified locale.
     */
    CaseDefinitionQuery locale(String locale);

    /**
     * Instruct localization to fallback to more general locales including the default locale of the JVM if the specified locale is not found.
     */
    CaseDefinitionQuery withLocalizationFallback();

    // 按案例定义Category排序
    CaseDefinitionQuery orderByCaseDefinitionCategory();

    // 按案例定义Key排序
    CaseDefinitionQuery orderByCaseDefinitionKey();

    // 按案例定义Id排序
    CaseDefinitionQuery orderByCaseDefinitionId();

    // 按案例定义Version排序
    CaseDefinitionQuery orderByCaseDefinitionVersion();

    // 按案例定义Name排序
    CaseDefinitionQuery orderByCaseDefinitionName();

    // 按部署Id排序
    CaseDefinitionQuery orderByDeploymentId();

    // 按租户ID排序
    CaseDefinitionQuery orderByTenantId();

}
