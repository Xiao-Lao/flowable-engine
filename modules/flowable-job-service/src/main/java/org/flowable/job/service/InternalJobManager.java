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

import java.util.Map;

import org.flowable.job.api.ExternalWorkerJob;
import org.flowable.job.api.Job;
import org.flowable.job.service.impl.persistence.entity.JobEntity;
import org.flowable.job.service.impl.persistence.entity.TimerJobEntity;
import org.flowable.variable.api.delegate.VariableScope;

/**
 * @author Tijs Rademakers
 */
public interface InternalJobManager {

    // 注册作用域d内部作业管理器
    void registerScopedInternalJobManager(String scopeType, InternalJobManager internalJobManager);

    // 解析变量作用域
    VariableScope resolveVariableScope(Job job);

    // 解析变量For外部工作者作业
    Map<String, Object> resolveVariablesForExternalWorkerJob(ExternalWorkerJob job);
    
    // 处理作业条件sert
    boolean handleJobInsert(Job job);
    
    // 处理作业Delete
    void handleJobDelete(Job job);
    
    // 加锁以防止并发访问
    void lockJobScope(Job job);
    
    // 清空数据
    void clearJobScopeLock(Job job);
    
    void preTimerJobDelete(JobEntity jobEntity, VariableScope variableScope);
    
    void preRepeatedTimerSchedule(TimerJobEntity timerJobEntity, VariableScope variableScope);
    
}
