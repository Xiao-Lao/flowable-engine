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

import org.flowable.common.engine.impl.db.HasRevision;
import org.flowable.common.engine.impl.persistence.entity.Entity;

/**
 * @author Joram Barrez
 */
public interface SentryPartInstanceEntity extends HasRevision, Entity {
    
    // 获取案例定义ID
    String getCaseDefinitionId();
    // 设置案例定义ID
    void setCaseDefinitionId(String caseDefinitionId);
    
    // 获取案例实例ID
    String getCaseInstanceId();
    // 设置案例实例ID
    void setCaseInstanceId(String caseInstanceId);
    
    // 获取计划项实例ID
    String getPlanItemInstanceId();
    // 设置计划项实例ID
    void setPlanItemInstanceId(String planItemId);
    
    String getOnPartId();
    void setOnPartId(String onPartId);
    
    String getIfPartId();
    void setIfPartId(String ifPartId);

    Date getTimeStamp();
    void setTimeStamp(Date timeStamp);
    
}
