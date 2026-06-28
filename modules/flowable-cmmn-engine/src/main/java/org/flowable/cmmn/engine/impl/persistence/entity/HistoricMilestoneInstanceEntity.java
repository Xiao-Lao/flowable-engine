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

import org.flowable.cmmn.api.history.HistoricMilestoneInstance;
import org.flowable.common.engine.impl.db.HasRevision;
import org.flowable.common.engine.impl.persistence.entity.Entity;

/**
 * @author Joram Barrez
 */
public interface HistoricMilestoneInstanceEntity extends Entity, HasRevision, HistoricMilestoneInstance {
    
    // 设置名称
    void setName(String name);
    void setTimeStamp(Date timeStamp);
    // 设置案例实例ID
    void setCaseInstanceId(String caseInstanceId);
    // 设置案例定义ID
    void setCaseDefinitionId(String caseDefinitionId);
    // 设置元素ID
    void setElementId(String elementId);
    // 设置租户ID
    void setTenantId(String tenantId);

}
