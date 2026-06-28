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

package org.flowable.idm.engine.impl.persistence.entity;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;

/**
 * @author Joram Barrez
 */
public interface MembershipEntityManager extends EntityManager<MembershipEntity> {

    // 创建用户与组的成员关系
    void createMembership(String userId, String groupId);

    // 删除用户与组的成员关系
    void deleteMembership(String userId, String groupId);

    // 按组ID删除所有成员关系
    void deleteMembershipByGroupId(String groupId);

    // 按用户ID删除所有成员关系
    void deleteMembershipByUserId(String userId);

}
