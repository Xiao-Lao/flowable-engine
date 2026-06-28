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
import java.util.List;
import java.util.Set;

import org.flowable.common.engine.api.query.Query;

/**
 * Allows to query for {@link PlanItemInstance}s.
 *
 * By default, as with other Flowable runtime API's, only runtime (not ended) plan item instances are returned.
 * However, {@link PlanItemInstance} entities are only removed once a case instance has ended.
 * This means that {@link PlanItemInstance} entities can still be queries when the case instance hasn't finished yet.
 * To return the 'ended' (i.e. completed/terminated/exit/occurred) instances, use the {@link #ended()}
 * or {@link #includeEnded()} methods.
 *
 *
 * @author Joram Barrez
 * @author Tijs Rademakers
 */
public interface PlanItemInstanceQuery extends Query<PlanItemInstanceQuery, PlanItemInstance> {

    // 按案例定义ID筛选
    PlanItemInstanceQuery caseDefinitionId(String caseDefinitionId);
    // 按派生的案例定义ID筛选
    PlanItemInstanceQuery derivedCaseDefinitionId(String derivedCaseDefinitionId);
    // 按案例实例ID筛选
    PlanItemInstanceQuery caseInstanceId(String caseInstanceId);
    // 按多个案例实例ID筛选
    PlanItemInstanceQuery caseInstanceIds(Set<String> caseInstanceIds);

    // 按阶段实例ID筛选
    PlanItemInstanceQuery stageInstanceId(String stageInstanceId);

    // 按计划项实例ID筛选
    PlanItemInstanceQuery planItemInstanceId(String planItemInstanceId);
    // 按元素ID筛选
    PlanItemInstanceQuery planItemInstanceElementId(String elementId);
    // 按计划项实例名称筛选
    PlanItemInstanceQuery planItemInstanceName(String name);
    // 按计划项实例状态筛选
    PlanItemInstanceQuery planItemInstanceState(String state);
    // 筛选等待重复的计划项实例
    PlanItemInstanceQuery planItemInstanceStateWaitingForRepetition();
    // 筛选已启用状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateEnabled();
    // 筛选已禁用状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateDisabled();
    // 筛选活跃状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateActive();
    // 筛选异步活跃状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateAsyncActive();
    // 筛选异步活跃离开状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateAsyncActiveLeave();
    // 筛选可用状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateAvailable();
    // 筛选不可用状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateUnavailable();
    // 筛选已完成状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateCompleted();
    // 筛选已终止状态的计划项实例
    PlanItemInstanceQuery planItemInstanceStateTerminated();
    // 筛选在指定时间之前创建的计划项实例
    PlanItemInstanceQuery planItemInstanceCreatedBefore(Date createdBefore);
    // 筛选在指定时间之后创建的计划项实例
    PlanItemInstanceQuery planItemInstanceCreatedAfter(Date createdAfter);
    // 筛选在指定时间之前最后可用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastAvailableBefore(Date availableBefore);
    // 筛选在指定时间之后最后可用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastAvailableAfter(Date availableAfter);
    // 筛选在指定时间之前最后不可用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastUnavailableBefore(Date unavailableBefore);
    // 筛选在指定时间之后最后不可用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastUnavailableAfter(Date unavailableAfter);
    // 筛选在指定时间之前最后启用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastEnabledBefore(Date enabledBefore);
    // 筛选在指定时间之后最后启用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastEnabledAfter(Date enabledAfter);
    // 筛选在指定时间之前最后禁用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastDisabledBefore(Date disabledBefore);
    // 筛选在指定时间之后最后禁用的计划项实例
    PlanItemInstanceQuery planItemInstanceLastDisabledAfter(Date disabledAfter);
    // 筛选在指定时间之前最后启动的计划项实例
    PlanItemInstanceQuery planItemInstanceLastStartedBefore(Date startedBefore);
    // 筛选在指定时间之后最后启动的计划项实例
    PlanItemInstanceQuery planItemInstanceLastStartedAfter(Date startedAfter);
    // 筛选在指定时间之前最后挂起的计划项实例
    PlanItemInstanceQuery planItemInstanceLastSuspendedBefore(Date suspendedBefore);
    // 筛选在指定时间之后最后挂起的计划项实例
    PlanItemInstanceQuery planItemInstanceLastSuspendedAfter(Date suspendedAfter);
    // 筛选在指定时间之前完成的计划项实例
    PlanItemInstanceQuery planItemInstanceCompletedBefore(Date completedBefore);
    // 筛选在指定时间之后完成的计划项实例
    PlanItemInstanceQuery planItemInstanceCompletedAfter(Date completedAfter);
    // 筛选在指定时间之前发生的计划项实例
    PlanItemInstanceQuery planItemInstanceOccurredBefore(Date occurredBefore);
    // 筛选在指定时间之后发生的计划项实例
    PlanItemInstanceQuery planItemInstanceOccurredAfter(Date occurredAfter);
    // 筛选在指定时间之前终止的计划项实例
    PlanItemInstanceQuery planItemInstanceTerminatedBefore(Date terminatedBefore);
    // 筛选在指定时间之后终止的计划项实例
    PlanItemInstanceQuery planItemInstanceTerminatedAfter(Date terminatedAfter);
    // 按计划项实例FailedBefore筛选
    PlanItemInstanceQuery planItemInstanceFailedBefore(Date failedBefore);
    // 按计划项实例FailedAfter筛选
    PlanItemInstanceQuery planItemInstanceFailedAfter(Date failedAfter);
    // 筛选在指定时间之前退出的计划项实例
    PlanItemInstanceQuery planItemInstanceExitBefore(Date exitBefore);
    // 筛选在指定时间之后退出的计划项实例
    PlanItemInstanceQuery planItemInstanceExitAfter(Date exitAfter);
    // 筛选在指定时间之前结束的计划项实例
    PlanItemInstanceQuery planItemInstanceEndedBefore(Date endedBefore);
    // 筛选在指定时间之后结束的计划项实例
    PlanItemInstanceQuery planItemInstanceEndedAfter(Date endedAfter);
    // 按计划项实例StartUserId筛选
    PlanItemInstanceQuery planItemInstanceStartUserId(String startUserId);
    // 按计划项实例Assignee筛选
    PlanItemInstanceQuery planItemInstanceAssignee(String assignee);
    // 按计划项实例CompletedBy筛选
    PlanItemInstanceQuery planItemInstanceCompletedBy(String completedBy);
    // 按引用ID筛选
    PlanItemInstanceQuery planItemInstanceReferenceId(String referenceId);
    // 按引用类型筛选
    PlanItemInstanceQuery planItemInstanceReferenceType(String referenceType);
    // 按进入准则ID筛选
    PlanItemInstanceQuery planItemInstanceEntryCriterionId(String entryCriterionId);
    // 按计划项实例ExitCriterionId筛选
    PlanItemInstanceQuery planItemInstanceExitCriterionId(String exitCriterionId);
    // 按计划项实例FormKey筛选
    PlanItemInstanceQuery planItemInstanceFormKey(String formKey);
    // 按计划项实例ExtraValue筛选
    PlanItemInstanceQuery planItemInstanceExtraValue(String extraValue);
    // 按计划项实例Completable筛选
    PlanItemInstanceQuery planItemInstanceCompletable();
    // 仅返回阶段类型的计划项
    PlanItemInstanceQuery onlyStages();
    // 按参与用户筛选
    PlanItemInstanceQuery involvedUser(String involvedUser);
    // 按参与用户组筛选
    PlanItemInstanceQuery involvedGroups(Collection<String> involvedGroups);
    // 按租户ID筛选
    PlanItemInstanceQuery planItemInstanceTenantId(String tenantId);
    // 筛选无租户ID的记录
    PlanItemInstanceQuery planItemInstanceWithoutTenantId();
    
    // 按计划项定义ID筛选
    PlanItemInstanceQuery planItemDefinitionId(String planItemDefinitionId);
    // 按计划项定义类型筛选
    PlanItemInstanceQuery planItemDefinitionType(String planItemDefinitionType);
    // 按多个计划项定义类型筛选
    PlanItemInstanceQuery planItemDefinitionTypes(List<String> planItemDefinitionType);

    /**
     * Begin an OR statement. Make sure you invoke the endOr method at the end of your OR statement.
     */
    PlanItemInstanceQuery or();

    /**
     * End an OR statement.
     */
    PlanItemInstanceQuery endOr();

    /**
     * @return The query will only return ended (completed/terminated/occurred/exited) plan item instances.
     *         No runtime instances will be returned.
     */
    PlanItemInstanceQuery ended();

    /**
     * @return The query will include both runtime and ended (completed/terminated/occurred/exited) plan item instances.
     */
    PlanItemInstanceQuery includeEnded();
    
    /**
     * Only select plan item instances which have a local variable with the given value. The type of variable is determined based on the value. 
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     * 
     * @param name
     *            name of the variable, cannot be null.
     */
    PlanItemInstanceQuery variableValueEquals(String name, Object value);

    /**
     * Only select plan item instances which have at least one local variable with the given value. The type of variable is determined based on the value. 
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     */
    PlanItemInstanceQuery variableValueEquals(Object value);

    /**
     * Only select plan item instances which have a local string variable with the given value, case insensitive.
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
    PlanItemInstanceQuery variableValueEqualsIgnoreCase(String name, String value);

    /**
     * Only select plan item instances which have a local variable with the given name, but with a different value than the passed value. Byte-arrays and {@link Serializable} objects (which are not
     * primitive type wrappers) are not supported.
     * 
     * @param name
     *            name of the variable, cannot be null.
     */
    PlanItemInstanceQuery variableValueNotEquals(String name, Object value);

    /**
     * Only select plan item instances which have a local string variable which is not the given value, case insensitive.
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
    PlanItemInstanceQuery variableValueNotEqualsIgnoreCase(String name, String value);

    /**
     * Only select plan item instances which have a local variable value greater than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not
     * supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery variableValueGreaterThan(String name, Object value);

    /**
     * Only select plan item instances which have a local variable value greater than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery variableValueGreaterThanOrEqual(String name, Object value);

    /**
     * Only select plan item instances which have a local variable value less than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are
     * not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery variableValueLessThan(String name, Object value);

    /**
     * Only select plan item instances which have a local variable value less than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery variableValueLessThanOrEqual(String name, Object value);

    /**
     * Only select plan item instances which have a local variable value like the given value. This be used on string variables only.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    PlanItemInstanceQuery variableValueLike(String name, String value);

    /**
     * Only select plan item instances which have a local variable value like the given value (case insensitive). This be used on string variables only.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    PlanItemInstanceQuery variableValueLikeIgnoreCase(String name, String value);
    
    /**
     * Only select plan item instances which have a local variable with the given name.
     * 
     * @param name
     *            cannot be null.
     */
    PlanItemInstanceQuery variableExists(String name);
    
    /**
     * Only select plan item instances which don't have a local variable with the given name.
     * 
     * @param name
     *            cannot be null.
     */
    PlanItemInstanceQuery variableNotExists(String name);
    
    /**
     * Only select plan item instances which have a global variable with the given value. The type of variable is determined based on the value. 
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     * 
     * @param name
     *            name of the variable, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueEquals(String name, Object value);

    /**
     * Only select plan item instances which have at least one global variable with the given value. The type of variable is determined based on the value. 
     * Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not supported.
     */
    PlanItemInstanceQuery caseVariableValueEquals(Object value);

    /**
     * Only select plan item instances which have a global string variable with the given value, case insensitive.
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
    PlanItemInstanceQuery caseVariableValueEqualsIgnoreCase(String name, String value);

    /**
     * Only select plan item instances which have a global variable with the given name, but with a different value than the passed value. Byte-arrays and {@link Serializable} objects (which are not
     * primitive type wrappers) are not supported.
     * 
     * @param name
     *            name of the variable, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueNotEquals(String name, Object value);

    /**
     * Only select plan item instances which have a global string variable which is not the given value, case insensitive.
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
    PlanItemInstanceQuery caseVariableValueNotEqualsIgnoreCase(String name, String value);

    /**
     * Only select plan item instances which have a global variable value greater than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are not
     * supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueGreaterThan(String name, Object value);

    /**
     * Only select plan item instances which have a global variable value greater than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueGreaterThanOrEqual(String name, Object value);

    /**
     * Only select plan item instances which have a global variable value less than the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type wrappers) are
     * not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueLessThan(String name, Object value);

    /**
     * Only select plan item instances which have a global variable value less than or equal to the passed value. Booleans, Byte-arrays and {@link Serializable} objects (which are not primitive type
     * wrappers) are not supported.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null.
     */
    PlanItemInstanceQuery caseVariableValueLessThanOrEqual(String name, Object value);

    /**
     * Only select plan item instances which have a global variable value like the given value. This be used on string variables only.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    PlanItemInstanceQuery caseVariableValueLike(String name, String value);

    /**
     * Only select plan item instances which have a global variable value like the given value (case insensitive). This be used on string variables only.
     * 
     * @param name
     *            variable name, cannot be null.
     * @param value
     *            variable value, cannot be null. The string can include the wildcard character '%' to express like-strategy: starts with (string%), ends with (%string) or contains (%string%).
     */
    PlanItemInstanceQuery caseVariableValueLikeIgnoreCase(String name, String value);
    
    /**
     * Only select plan item instances which have a global variable with the given name.
     * 
     * @param name
     *            cannot be null.
     */
    PlanItemInstanceQuery caseVariableExists(String name);
    
    /**
     * Only select plan item instances which don't have a global variable with the given name.
     * 
     * @param name
     *            cannot be null.
     */
    PlanItemInstanceQuery caseVariableNotExists(String name);

    /**
     *
     * Include local plan item instance variables in the query result
     */
    PlanItemInstanceQuery includeLocalVariables();

    /**
     * Localize plan item name to specified locale.
     */
    PlanItemInstanceQuery locale(String locale);

    /**
     * Instruct localization to fallback to more general locales including the default locale of the JVM if the specified locale is not found.
     */
    PlanItemInstanceQuery withLocalizationFallback();
    
    // 按创建时间排序
    PlanItemInstanceQuery orderByCreateTime();
    // 按EndTime排序
    PlanItemInstanceQuery orderByEndTime();
    // 按名称排序
    PlanItemInstanceQuery orderByName();
    
}
