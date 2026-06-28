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
package org.flowable.cmmn.api.history;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.flowable.common.engine.api.query.Query;

/**
 * @author Dennis Federico
 * @author Joram Barrez
 */
public interface HistoricPlanItemInstanceQuery extends Query<HistoricPlanItemInstanceQuery, HistoricPlanItemInstance> {

    // 按计划项实例ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceId(String planItemInstanceId);
    // 按计划项实例名称筛选
    HistoricPlanItemInstanceQuery planItemInstanceName(String planItemInstanceName);
    // 按计划项实例状态筛选
    HistoricPlanItemInstanceQuery planItemInstanceState(String state);
    // 按案例定义ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceCaseDefinitionId(String caseDefinitionId);
    // 按派生的案例定义ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceDerivedCaseDefinitionId(String derivedCaseDefinitionId);
    // 按案例实例ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceCaseInstanceId(String caseInstanceId);

    // 按多个案例实例ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceCaseInstanceIds(Set<String> caseInstanceIds);
    // 按阶段实例ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceStageInstanceId(String stageInstanceId);
    // 按元素ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceElementId(String elementId);
    // 按计划项实例DefinitionId筛选
    HistoricPlanItemInstanceQuery planItemInstanceDefinitionId(String planItemDefinitionId);
    // 按计划项实例DefinitionType筛选
    HistoricPlanItemInstanceQuery planItemInstanceDefinitionType(String planItemDefinitionType);
    // 按计划项实例DefinitionTypes筛选
    HistoricPlanItemInstanceQuery planItemInstanceDefinitionTypes(List<String> planItemDefinitionTypes);
    // 按计划项实例StartUserId筛选
    HistoricPlanItemInstanceQuery planItemInstanceStartUserId(String startUserId);
    // 按计划项实例Assignee筛选
    HistoricPlanItemInstanceQuery planItemInstanceAssignee(String assignee);
    // 按计划项实例CompletedBy筛选
    HistoricPlanItemInstanceQuery planItemInstanceCompletedBy(String completedBy);
    // 按引用ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceReferenceId(String referenceId);
    // 按引用类型筛选
    HistoricPlanItemInstanceQuery planItemInstanceReferenceType(String referenceType);
    // 按进入准则ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceEntryCriterionId(String entryCriterionId);
    // 按计划项实例ExitCriterionId筛选
    HistoricPlanItemInstanceQuery planItemInstanceExitCriterionId(String exitCriterionId);
    // 按计划项实例FormKey筛选
    HistoricPlanItemInstanceQuery planItemInstanceFormKey(String formKey);
    // 按计划项实例ExtraValue筛选
    HistoricPlanItemInstanceQuery planItemInstanceExtraValue(String extraValue);
    // 按参与用户筛选
    HistoricPlanItemInstanceQuery involvedUser(String involvedUser);
    // 按参与用户组筛选
    HistoricPlanItemInstanceQuery involvedGroups(Collection<String> involvedGroups);
    // 仅返回阶段类型的计划项
    HistoricPlanItemInstanceQuery onlyStages();
    // 按租户ID筛选
    HistoricPlanItemInstanceQuery planItemInstanceTenantId(String tenantId);
    // 筛选无租户ID的记录
    HistoricPlanItemInstanceQuery planItemInstanceWithoutTenantId();
    // 按租户ID模糊筛选
    HistoricPlanItemInstanceQuery planItemInstanceTenantIdLike(String tenantIdLike);
    // 筛选在指定时间之前创建的记录
    HistoricPlanItemInstanceQuery createdBefore(Date createdBefore);
    // 筛选在指定时间之后创建的记录
    HistoricPlanItemInstanceQuery createdAfter(Date createdAfter);
    // 筛选在指定时间之前可用的记录
    HistoricPlanItemInstanceQuery lastAvailableBefore(Date availableBefore);
    // 筛选在指定时间之后可用的记录
    HistoricPlanItemInstanceQuery lastAvailableAfter(Date availableAfter);
    // 筛选在指定时间之前不可用的记录
    HistoricPlanItemInstanceQuery lastUnavailableBefore(Date unavailableBefore);
    // 筛选在指定时间之后不可用的记录
    HistoricPlanItemInstanceQuery lastUnavailableAfter(Date unavailableAfter);
    // 筛选在指定时间之前启用的记录
    HistoricPlanItemInstanceQuery lastEnabledBefore(Date enabledBefore);
    // 筛选在指定时间之后启用的记录
    HistoricPlanItemInstanceQuery lastEnabledAfter(Date enabledAfter);
    // 筛选在指定时间之前禁用的记录
    HistoricPlanItemInstanceQuery lastDisabledBefore(Date disabledBefore);
    // 筛选在指定时间之后禁用的记录
    HistoricPlanItemInstanceQuery lastDisabledAfter(Date disabledAfter);
    // 筛选在指定时间之前启动的记录
    HistoricPlanItemInstanceQuery lastStartedBefore(Date startedBefore);
    // 筛选在指定时间之后启动的记录
    HistoricPlanItemInstanceQuery lastStartedAfter(Date startedAfter);
    // 筛选在指定时间之前挂起的记录
    HistoricPlanItemInstanceQuery lastSuspendedBefore(Date suspendedBefore);
    // 筛选在指定时间之后挂起的记录
    HistoricPlanItemInstanceQuery lastSuspendedAfter(Date suspendedAfter);
    // 完成指定任务
    HistoricPlanItemInstanceQuery completedBefore(Date completedBefore);
    // 完成指定任务
    HistoricPlanItemInstanceQuery completedAfter(Date completedAfter);
    // 筛选在指定时间之前发生的记录
    HistoricPlanItemInstanceQuery occurredBefore(Date occurredBefore);
    // 筛选在指定时间之后发生的记录
    HistoricPlanItemInstanceQuery occurredAfter(Date occurredAfter);
    // 终止指定实例
    HistoricPlanItemInstanceQuery terminatedBefore(Date terminatedBefore);
    // 终止指定实例
    HistoricPlanItemInstanceQuery terminatedAfter(Date terminatedAfter);
    // 筛选在指定时间之前失败的记录
    HistoricPlanItemInstanceQuery failedBefore(Date failedBefore);
    // 筛选在指定时间之后失败的记录
    HistoricPlanItemInstanceQuery failedAfter(Date failedAfter);
    // 筛选在指定时间之前退出的记录
    HistoricPlanItemInstanceQuery exitBefore(Date exitBefore);
    // 筛选在指定时间之后退出的记录
    HistoricPlanItemInstanceQuery exitAfter(Date exitAfter);
    // 筛选在指定时间之前结束的记录
    HistoricPlanItemInstanceQuery endedBefore(Date endedBefore);
    // 筛选在指定时间之后结束的记录
    HistoricPlanItemInstanceQuery endedAfter(Date endedAfter);
    // 仅返回已结束的记录
    HistoricPlanItemInstanceQuery ended();
    // 仅返回未结束的记录
    HistoricPlanItemInstanceQuery notEnded();

    /**
     * Localize plan item name to specified locale.
     */
    HistoricPlanItemInstanceQuery locale(String locale);

    /**
     * Instruct localization to fallback to more general locales including the default locale of the JVM if the specified locale is not found.
     */
    HistoricPlanItemInstanceQuery withLocalizationFallback();

    // 在结果中包含局部变量
    HistoricPlanItemInstanceQuery includeLocalVariables();

    // 按创建时间排序
    HistoricPlanItemInstanceQuery orderByCreateTime();
    // 按EndedTime排序
    HistoricPlanItemInstanceQuery orderByEndedTime();
    // 按最后可用时间排序
    HistoricPlanItemInstanceQuery orderByLastAvailableTime();
    // 按LastEnabledTime排序
    HistoricPlanItemInstanceQuery orderByLastEnabledTime();
    // 按LastDisabledTime排序
    HistoricPlanItemInstanceQuery orderByLastDisabledTime();
    // 按LastStartedTime排序
    HistoricPlanItemInstanceQuery orderByLastStartedTime();
    // 按LastSuspendedTime排序
    HistoricPlanItemInstanceQuery orderByLastSuspendedTime();
    // 按LastUpdatedTime排序
    HistoricPlanItemInstanceQuery orderByLastUpdatedTime();
    // 按CompletedTime排序
    HistoricPlanItemInstanceQuery orderByCompletedTime();
    // 按OccurredTime排序
    HistoricPlanItemInstanceQuery orderByOccurredTime();
    // 按TerminatedTime排序
    HistoricPlanItemInstanceQuery orderByTerminatedTime();
    // 按ExitTime排序
    HistoricPlanItemInstanceQuery orderByExitTime();
    // 按名称排序
    HistoricPlanItemInstanceQuery orderByName();
}
