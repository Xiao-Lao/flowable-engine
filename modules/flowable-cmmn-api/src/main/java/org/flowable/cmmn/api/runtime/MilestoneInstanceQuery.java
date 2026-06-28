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

import java.util.Date;

import org.flowable.common.engine.api.query.Query;

/**
 * @author Joram Barrez
 */
public interface MilestoneInstanceQuery extends Query<MilestoneInstanceQuery, MilestoneInstance> {
    
    // 按里程碑InstanceId筛选
    MilestoneInstanceQuery milestoneInstanceId(String milestoneInstanceId);
    // 按里程碑实例名称筛选
    MilestoneInstanceQuery milestoneInstanceName(String name);
    // 按案例实例ID筛选
    MilestoneInstanceQuery milestoneInstanceCaseInstanceId(String caseInstanceId);
    // 按案例定义ID筛选
    MilestoneInstanceQuery milestoneInstanceCaseDefinitionId(String caseDefinitionId);
    // 筛选在指定时间之前达到的里程碑
    MilestoneInstanceQuery milestoneInstanceReachedBefore(Date reachedBefore);
    // 筛选在指定时间之后达到的里程碑
    MilestoneInstanceQuery milestoneInstanceReachedAfter(Date reachedAfter);
    // 按租户ID筛选
    MilestoneInstanceQuery milestoneInstanceTenantId(String tenantId);
    // 按租户ID模糊筛选
    MilestoneInstanceQuery milestoneInstanceTenantIdLike(String tenantIdLike);
    // 筛选无租户ID的记录
    MilestoneInstanceQuery milestoneInstanceWithoutTenantId();
    
    // 按里程碑Name排序
    MilestoneInstanceQuery orderByMilestoneName();
    // 按时间戳排序
    MilestoneInstanceQuery orderByTimeStamp();
    
}