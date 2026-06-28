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
package org.flowable.idm.engine.impl.persistence.entity.data;

import java.util.List;

import org.flowable.common.engine.impl.persistence.entity.data.DataManager;
import org.flowable.idm.api.PrivilegeMapping;
import org.flowable.idm.engine.impl.persistence.entity.PrivilegeMappingEntity;

public interface PrivilegeMappingDataManager extends DataManager<PrivilegeMappingEntity> {

    // 按权限ID删除所有权限映射
    void deleteByPrivilegeId(String privilegeId);

    // 按权限ID和用户ID删除权限映射
    void deleteByPrivilegeIdAndUserId(String privilegeId, String userId);

    // 按权限ID和组ID删除权限映射
    void deleteByPrivilegeIdAndGroupId(String privilegeId, String groupId);
    
    List<PrivilegeMapping> getPrivilegeMappingsByPrivilegeId(String privilegeId);

}
