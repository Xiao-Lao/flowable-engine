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
package org.flowable.job.service.impl.asyncexecutor;

/**
 * @author Filip Hrisafov
 */
public interface JobExecutionObservation {

    JobExecutionObservation NOOP = new NoopJobExecutionObservationProvider.NoopJobExecutionObservation();

    // 启动
    void start();

    // 停止并清理资源
    void stop();

    // 加锁以防止并发访问
    Scope lockScope();

    // 加锁以防止并发访问
    void lockError(Throwable lockException);

    Scope executionScope();

    void executionError(Throwable exception);

    interface Scope extends AutoCloseable {

        // 关闭并释放资源
        @Override
        void close();
    }
}
