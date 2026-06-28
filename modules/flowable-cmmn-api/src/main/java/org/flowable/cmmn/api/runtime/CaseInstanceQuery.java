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
package org.flowable.cmmn.api.runtime;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Set;

import org.flowable.common.engine.api.query.Query;

/**
 * @author Joram Barrez
 * @author Tijs Rademakers
 */
public interface CaseInstanceQuery extends Query<CaseInstanceQuery, CaseInstance> {

    // 按案例定义Key筛选
    CaseInstanceQuery caseDefinitionKey(String caseDefinitionKey);
    // 按案例定义Key模糊筛选
    CaseInstanceQuery caseDefinitionKeyLike(String caseDefinitionKeyLike);
    // 按案例定义Key模糊筛选(忽略大小写)
    CaseInstanceQuery caseDefinitionKeyLikeIgnoreCase(String caseDefinitionKeyLikeIgnoreCase);
    // 按多个案例定义Key筛选
    CaseInstanceQuery caseDefinitionKeys(Set<String> caseDefinitionKeys);
    // 排除指定的案例定义Key列表
    CaseInstanceQuery excludeCaseDefinitionKeys(Set<String> caseDefinitionKeys);
    // 按案例定义ID筛选
    CaseInstanceQuery caseDefinitionId(String caseDefinitionId);
    // 按多个案例定义ID筛选
    CaseInstanceQuery caseDefinitionIds(Set<String> caseDefinitionIds);
    // 按案例定义分类筛选
    CaseInstanceQuery caseDefinitionCategory(String caseDefinitionCategory);
    // 按案例定义分类模糊筛选
    CaseInstanceQuery caseDefinitionCategoryLike(String caseDefinitionCategoryLike);
    // 按案例定义分类模糊筛选(忽略大小写)
    CaseInstanceQuery caseDefinitionCategoryLikeIgnoreCase(String caseDefinitionCategoryLikeIgnoreCase);
    // 按案例定义名称筛选
    CaseInstanceQuery caseDefinitionName(String caseDefinitionName);
    // 按案例定义名称模糊筛选
    CaseInstanceQuery caseDefinitionNameLike(String caseDefinitionNameLike);
    // 按案例定义名称模糊筛选(忽略大小写)
    CaseInstanceQuery caseDefinitionNameLikeIgnoreCase(String caseDefinitionNameLikeIgnoreCase);
    // 按案例定义版本号筛选
    CaseInstanceQuery caseDefinitionVersion(Integer caseDefinitionVersion);
    // 按案例实例ID筛选
    CaseInstanceQuery caseInstanceId(String caseInstanceId);
    // 按多个案例实例ID筛选
    CaseInstanceQuery caseInstanceIds(Set<String> caseInstanceIds);
    // 按案例实例名称筛选
    CaseInstanceQuery caseInstanceName(String caseInstanceName);
    // 按案例实例名称模糊筛选
    CaseInstanceQuery caseInstanceNameLike(String caseInstanceNameLike);
    // 按案例实例名称模糊筛选(忽略大小写)
    CaseInstanceQuery caseInstanceNameLikeIgnoreCase(String caseInstanceNameLikeIgnoreCase);
    // 按根作用域ID筛选
    CaseInstanceQuery caseInstanceRootScopeId(String rootScopeId);
    // 按根作用域ID列表筛选
    CaseInstanceQuery caseInstanceRootScopeIds(Set<String> rootScopeIds);
    // 按父作用域ID筛选
    CaseInstanceQuery caseInstanceParentScopeId(String parentScopeId);
    // 按父作用域ID列表筛选
    CaseInstanceQuery caseInstanceParentScopeIds(Set<String> parentScopeIds);
    // 按案例实例业务键筛选
    CaseInstanceQuery caseInstanceBusinessKey(String caseInstanceBusinessKey);
    // 按案例实例业务键模糊筛选
    CaseInstanceQuery caseInstanceBusinessKeyLike(String caseInstanceBusinessKeyLike);
    // 按案例实例业务键模糊筛选(忽略大小写)
    CaseInstanceQuery caseInstanceBusinessKeyLikeIgnoreCase(String caseInstanceBusinessKeyLikeIgnoreCase);
    // 按案例实例业务状态筛选
    CaseInstanceQuery caseInstanceBusinessStatus(String caseInstanceBusinessStatus);
    // 按案例实例业务状态模糊筛选
    CaseInstanceQuery caseInstanceBusinessStatusLike(String caseInstanceBusinessStatusLike);
    // 按案例实例业务状态模糊筛选(忽略大小写)
    CaseInstanceQuery caseInstanceBusinessStatusLikeIgnoreCase(String caseInstanceBusinessStatusLikeIgnoreCase);
    // 按父案例实例ID筛选
    CaseInstanceQuery caseInstanceParentId(String parentId);
    // 筛选在指定时间之前启动的案例实例
    CaseInstanceQuery caseInstanceStartedBefore(Date beforeTime);
    // 筛选在指定时间之后启动的案例实例
    CaseInstanceQuery caseInstanceStartedAfter(Date afterTime);
    // 按案例实例启动人筛选
    CaseInstanceQuery caseInstanceStartedBy(String userId);
    // 按案例实例状态筛选
    CaseInstanceQuery caseInstanceState(String state);
    // 筛选在指定时间之前重新激活的案例实例
    CaseInstanceQuery caseInstanceLastReactivatedBefore(Date beforeTime);
    // 筛选在指定时间之后重新激活的案例实例
    CaseInstanceQuery caseInstanceLastReactivatedAfter(Date afterTime);
    // 按案例实例重新激活人筛选
    CaseInstanceQuery caseInstanceLastReactivatedBy(String userId);
    // 按回调ID筛选
    CaseInstanceQuery caseInstanceCallbackId(String callbackId);
    // 按回调ID列表筛选
    CaseInstanceQuery caseInstanceCallbackIds(Set<String> callbackIds);
    // 按回调类型筛选
    CaseInstanceQuery caseInstanceCallbackType(String callbackType);
    // 按父案例实例ID筛选
    CaseInstanceQuery parentCaseInstanceId(String parentCaseInstanceId);
    // 按父级流程实例ID筛选
    CaseInstanceQuery parentProcessInstanceId(String parentProcessInstanceId);
    // 按引用ID筛选
    CaseInstanceQuery caseInstanceReferenceId(String referenceId);
    // 按引用类型筛选
    CaseInstanceQuery caseInstanceReferenceType(String referenceType);
    // 筛选可完成的案例实例
    CaseInstanceQuery caseInstanceIsCompleteable();
    // 按案例实例租户ID筛选
    CaseInstanceQuery caseInstanceTenantId(String tenantId);
    // 按案例实例租户ID模糊筛选
    CaseInstanceQuery caseInstanceTenantIdLike(String tenantIdLike);
    // 按案例实例租户ID模糊筛选(忽略大小写)
    CaseInstanceQuery caseInstanceTenantIdLikeIgnoreCase(String tenantIdLikeIgnoreCase);
    // 筛选无租户ID的案例实例
    CaseInstanceQuery caseInstanceWithoutTenantId();
    
    /**
     * Select the case instances with an active plan item definition id equal to the provided definition id.
     */
    CaseInstanceQuery activePlanItemDefinitionId(String planItemDefinitionId);
    
    /**
     * Select the case instances with an active plan item definition id equal to one of the provided definition ids.
     */
    CaseInstanceQuery activePlanItemDefinitionIds(Set<String> planItemDefinitionIds);

    /**
     * Select the case instances with which the user with the given id is involved.
     */
    CaseInstanceQuery involvedUser(String userId);
    
    /**
     * Select the case instances with which the user with the given id and identity link type are involved.
     */
    CaseInstanceQuery involvedUser(String userId, String identityLinkType);
    
    /**
     * Select the case instances with which the group with the given id and identity link type are involved.
     */
    CaseInstanceQuery involvedGroup(String groupId, String identityLinkType);

    /**
     * Select the case instances with which the groups with the given ids are involved.
     */
    CaseInstanceQuery involvedGroups(Set<String> groupIds);

    /**
     * Only select case instances which have a global variable with the given value. The type of variable is determined based on the value.
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     *
     * @param name
     *            name of the variable, cannot be null.
     */
    CaseInstanceQuery variableValueEquals(String name, Object value);

    /**
     * Only select case instances which have at least one global variable with the given value. The type of variable is determined based on the value.
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     */
    CaseInstanceQuery variableValueEquals(Object value);

    /**
     * Only select case instances which have a local string variable with the given value, case insensitive.
     * <p>
     * This method only works if your database has encoding/collation that supports case-sensitive queries. For example, use "collate UTF-8" on MySQL and for MSSQL, select one of the case-sensitive
     * Collations available (<a href="http://msdn.microsoft.com/en-us/library/ms144250(v=sql.105).aspx" >MSDN Server Collation Reference</a>).
     * </p>
     *
     * @param name
     *            name of the variable, cannot be null.
     * @param value
     *            value of the variable, cannot be null.
     */
    CaseInstanceQuery variableValueEqualsIgnoreCase(String name, String value);

    /**
     * Only select case instances which have a global variable with the given name, but with a different value than the passed value. Byte-arrays and {@link Serializable} objects (which are not
     * primitive type wrappers) are not supported.
     *
     * @param name
     *            name of the variable, cannot be null.
     */
    CaseInstanceQuery variableValueNotEquals(String name, Object value);

    /**
     * Only select case instances which have a local string variable which is not the given value, case insensitive.
     * <p>
     * This method only works if your database has encoding/collation that supports case-sensitive queries. For example, use "collate UTF-8" on MySQL and for MSSQL, select one of the case-sensitive
     * Collations available (<a href="http://msdn.microsoft.com/en-us/library/ms144250(v=sql.105).aspx" >MSDN Server Collation Reference</a>).
     * </p>
     *
     * @param name
     *            name of the variable, cannot be null.
     * @param value
     *            value of the variable, cannot be null.
     */
    CaseInstanceQuery variableValueNotEqualsIgnoreCase(String name, String value);

    /**
     * Only select case instances which have a variable value greater than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not
     * supported.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    CaseInstanceQuery variableValueGreaterThan(String name, Object value);

    /**
     * Only select case instances which have a global variable value greater than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    CaseInstanceQuery variableValueGreaterThanOrEqual(String name, Object value);

    /**
     * Only select case instances which have a global variable value less than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are
     * not supported.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    CaseInstanceQuery variableValueLessThan(String name, Object value);

    /**
     * Only select case instances which have a global variable value less than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    CaseInstanceQuery variableValueLessThanOrEqual(String name, Object value);

    /**
     * Only select case instances which have a global variable value like the given value. This be used on string variables only.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    CaseInstanceQuery variableValueLike(String name, String value);

    /**
     * Only select case instances which have a global variable value like the given value (case insensitive). This be used on string variables only.
     *
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    CaseInstanceQuery variableValueLikeIgnoreCase(String name, String value);

    /**
     * Only select case instances which have a variable with the given name.
     *
     * @param name
     *            cannot be null.
     */
    CaseInstanceQuery variableExists(String name);

    /**
     * Only select case instances which don't have a variable with the given name.
     *
     * @param name
     *            cannot be null.
     */
    CaseInstanceQuery variableNotExists(String name);

    /**
     * Includes case variables into the query result.
     *
     * @return caseInstanceQuery with the flag to retrieve case variables into the response.
     */
    CaseInstanceQuery includeCaseVariables();

    /**
     * Include the case variables with the given names into the query result.
     */
    CaseInstanceQuery includeCaseVariables(Collection<String> variableNames);

    /**
     * Begin an OR statement. Make sure you invoke the endOr method at the end of your OR statement.
     */
    CaseInstanceQuery or();

    /**
     * End an OR statement.
     */
    CaseInstanceQuery endOr();

    /**
     * Localize case name to specified locale.
     */
    CaseInstanceQuery locale(String locale);

    /**
     * Instruct localization to fallback to more general locales including the default locale of the JVM if the specified locale is not found.
     */
    CaseInstanceQuery withLocalizationFallback();

    // 按案例实例Id排序
    CaseInstanceQuery orderByCaseInstanceId();
    // 按案例定义Key排序
    CaseInstanceQuery orderByCaseDefinitionKey();
    // 按案例定义Id排序
    CaseInstanceQuery orderByCaseDefinitionId();
    // 按启动时间排序
    CaseInstanceQuery orderByStartTime();
    // 按租户ID排序
    CaseInstanceQuery orderByTenantId();

}
