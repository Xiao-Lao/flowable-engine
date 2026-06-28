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
package org.flowable.engine.interceptor;

/**
 * @author Filip Hrisafov
 */
public interface CreateExternalWorkerJobInterceptor {

    // 在创建外部工作者作业之前的拦截处理
    void beforeCreateExternalWorkerJob(CreateExternalWorkerJobBeforeContext beforeContext);

    // 在创建外部工作者作业之后的拦截处理
    void afterCreateExternalWorkerJob(CreateExternalWorkerJobAfterContext createExternalWorkerJobAfterContext);

}
