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

import java.util.List;
import java.util.Map;

import org.flowable.common.engine.impl.persistence.entity.EntityManager;
import org.flowable.idm.api.Privilege;
import org.flowable.idm.api.PrivilegeQuery;
import org.flowable.idm.engine.impl.PrivilegeQueryImpl;

/**
 * @author Joram Barrez
 */
public interface PrivilegeEntityManager extends EntityManager<PrivilegeEntity> {

    // 创建权限实例
    PrivilegeQuery createNewPrivilegeQuery();

    // 查询权限
    List<Privilege> findPrivilegeByQueryCriteria(PrivilegeQueryImpl query);

    // 查询权限
    long findPrivilegeCountByQueryCriteria(PrivilegeQueryImpl query);

    // 查询权限
    List<Privilege> findPrivilegeByNativeQuery(Map<String, Object> parameterMap);

    // 查询权限
    long findPrivilegeCountByNativeQuery(Map<String, Object> parameterMap);

}
