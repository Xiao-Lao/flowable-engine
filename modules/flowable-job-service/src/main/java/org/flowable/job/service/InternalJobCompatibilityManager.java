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

package org.flowable.job.service;

import org.flowable.job.api.Job;
import org.flowable.job.service.impl.persistence.entity.AbstractRuntimeJobEntity;

/**
 * @author Tijs Rademakers
 * @author Joram Barrez
 */
public interface InternalJobCompatibilityManager {
    
    boolean isFlowable5Job(Job job);

    // 执行操作
    void executeV5Job(Job job);
    
    // 执行操作
    void executeV5JobWithLockAndRetry(Job job);
    
    // 删除V5作业
    void deleteV5Job(String jobId);
    
    // 处理失败V5作业
    void handleFailedV5Job(AbstractRuntimeJobEntity job, Throwable exception);
    
}
