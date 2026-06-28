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
package org.flowable.engine;

import java.sql.Connection;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.flowable.batch.api.Batch;
import org.flowable.batch.api.BatchBuilder;
import org.flowable.batch.api.BatchPart;
import org.flowable.batch.api.BatchPartBuilder;
import org.flowable.batch.api.BatchPartQuery;
import org.flowable.batch.api.BatchQuery;
import org.flowable.batch.api.BatchSummary;
import org.flowable.common.engine.api.FlowableIllegalArgumentException;
import org.flowable.common.engine.api.FlowableObjectNotFoundException;
import org.flowable.common.engine.api.lock.LockManager;
import org.flowable.common.engine.api.management.TableMetaData;
import org.flowable.common.engine.api.management.TablePage;
import org.flowable.common.engine.api.management.TablePageQuery;
import org.flowable.common.engine.api.tenant.ChangeTenantIdBuilder;
import org.flowable.common.engine.impl.cmd.CustomSqlExecution;
import org.flowable.common.engine.impl.interceptor.Command;
import org.flowable.common.engine.impl.interceptor.CommandConfig;
import org.flowable.engine.event.EventLogEntry;
import org.flowable.engine.runtime.ExternalWorkerCompletionBuilder;
import org.flowable.job.api.DeadLetterJobQuery;
import org.flowable.job.api.ExternalWorkerJobAcquireBuilder;
import org.flowable.job.api.ExternalWorkerJobFailureBuilder;
import org.flowable.job.api.ExternalWorkerJobQuery;
import org.flowable.job.api.HistoryJob;
import org.flowable.job.api.HistoryJobQuery;
import org.flowable.job.api.Job;
import org.flowable.job.api.JobQuery;
import org.flowable.job.api.SuspendedJobQuery;
import org.flowable.job.api.TimerJobQuery;
import org.flowable.job.service.impl.persistence.entity.DeadLetterJobEntity;
import org.flowable.job.service.impl.persistence.entity.SuspendedJobEntity;
import org.flowable.job.service.impl.persistence.entity.TimerJobEntity;

/**
 * Service for admin and maintenance operations on the process engine.
 * 
 * These operations will typically not be used in a workflow driven application, but are used in for example the operational console.
 * 
 * @author Tom Baeyens
 * @author Joram Barrez
 * @author Falko Menge
 */
public interface ManagementService {

    /**
     * Get the mapping containing {table name, row count} entries of the database schema.
     */
    // 获取引擎数据库中所有表的记录数统计
    Map<String, Long> getTableCount();

    /**
     * Gets the table name (including any configured prefix) for an entity like Task, Execution or the like.
     */
    // 获取实体类对应的数据库表名
    String getTableName(Class<?> entityClass);

    /**
     * Gets the table name for an entity like Task, Execution or the like.
     */
    // 获取实体类对应的数据库表名
    String getTableName(Class<?> entityClass, boolean includePrefix);

    /**
     * Gets the metadata (column names, column types, etc.) of a certain table. Returns null when no table exists with the given name.
     */
    // 获取指定数据库表的元数据（列名、类型等）
    TableMetaData getTableMetaData(String tableName);

    /**
     * Creates a {@link TablePageQuery} that can be used to fetch {@link TablePage} containing specific sections of table row data.
     */
    // 创建数据库表分页查询对象
    TablePageQuery createTablePageQuery();

    /**
     * Returns a new JobQuery implementation, that can be used to dynamically query the jobs.
     */
    // 创建作业查询对象，用于检索待执行的作业
    JobQuery createJobQuery();

    /**
     * Returns a new ExternalWorkerJobQuery implementation, that can be used to dynamically query the external worker jobs.
     */
    // 创建外部工作者作业查询对象
    ExternalWorkerJobQuery createExternalWorkerJobQuery();

    /**
     * Returns a new TimerJobQuery implementation, that can be used to dynamically query the timer jobs.
     */
    // 创建定时作业查询对象
    TimerJobQuery createTimerJobQuery();

    /**
     * Returns a new SuspendedJobQuery implementation, that can be used to dynamically query the suspended jobs.
     */
    // 创建已挂起作业查询对象
    SuspendedJobQuery createSuspendedJobQuery();

    /**
     * Returns a new DeadLetterJobQuery implementation, that can be used to dynamically query the dead letter jobs.
     */
    // 创建死信作业查询对象，查询重试耗尽的失败作业
    DeadLetterJobQuery createDeadLetterJobQuery();
    
    /**
     * Returns a new HistoryJobQuery implementation, that can be used to dynamically query the history jobs.
     */
    // 创建历史作业查询对象
    HistoryJobQuery createHistoryJobQuery();

    /**
     * Find a job by a correlation id.
     */
    // 根据关联ID查找作业
    Job findJobByCorrelationId(String jobCorrelationId);

    /**
     * Forced synchronous execution of a job (eg. for administration or testing).
     * The job will be executed, even if the process definition and/or the process instance is in suspended state.
     * 
     * @param jobId
     *            id of the job to execute, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 强制同步执行指定作业，即使流程定义或实例已挂起
    void executeJob(String jobId);
    
    /**
     * Forced synchronous execution of a history job (eg. for administration or testing).
     * 
     * @param historyJobId
     *            id of the history job to execute, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no historyJob with the given id.
     */
    // 强制同步执行指定的历史作业
    void executeHistoryJob(String historyJobId);

    /**
     * Get the advanced configuration (storing the history json data) of a {@link HistoryJob}.
     *
     * @param historyJobId
     *            id of the history job to execute, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no historyJob with the given id.
     *
     */
    // 获取历史作业存储的历史JSON数据
    String getHistoryJobHistoryJson(String historyJobId);

    /**
     * Moves a timer job to the executable job table (eg. for administration or testing). The timer job will be moved, even if the process definition and/or the process instance is in suspended state.
     * 
     * @param jobId
     *            id of the timer job to move, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 将定时作业移动到可执行作业表，使其立即可被执行
    Job moveTimerToExecutableJob(String jobId);

    /**
     * Moves a job to the dead letter job table (eg. for administration or testing). The job will be moved, even if the process definition and/or the process instance has retries left.
     * 
     * @param jobId
     *            id of the job to move, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 将作业移入死信队列，不再自动重试
    Job moveJobToDeadLetterJob(String jobId);

    /**
     * Moves a job that is in the dead letter job table back to be an executable job,
     * and resetting the retries (as the retries was 0 when it was put into the dead letter job table).
     *
     * @param jobId
     *            id of the job to move, cannot be null.
     * @param retries
     *            the number of retries (value greater than 0) which will be set on the job.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     * @throws FlowableIllegalArgumentException
     *              when the job cannot be moved to be an executable job (e.g. because it's a history job)
     */
    // 将死信作业恢复为可执行作业并重置重试次数
    Job moveDeadLetterJobToExecutableJob(String jobId, int retries);

    /**
     * Moves a job that is in the dead letter job table back to be a history job,
     * and resetting the retries (as the retries was 0 when it was put into the dead letter job table).
     *
     * @param jobId
     *            id of the job to move, cannot be null.
     * @param retries
     *            the number of retries (value greater than 0) which will be set on the job.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     * @throws FlowableIllegalArgumentException
     *              when the job cannot be moved to be a history job (e.g. because it's not history job)
     */
    // 将死信作业恢复为历史作业并重置重试次数
    HistoryJob moveDeadLetterJobToHistoryJob(String jobId, int retries);

    /**
     * Moves a job that is in the dead letter job table back to be a history job,
     * and resetting the retries (as the retries was 0 when it was put into the dead letter job table).
     *
     * @param jobIds ids of the jobs to move, cannot be null.
     * @param retries the number of retries (value greater than 0) which will be set on the jobs.
     * @throws FlowableObjectNotFoundException when there is no job with the given id.
     * @throws FlowableIllegalArgumentException when the job cannot be moved to be a history job (e.g. because it's not history job)
     */
    // 批量将死信作业恢复为可执行作业
    void bulkMoveDeadLetterJobs(Collection<String> jobIds, int retries);

    /**
     * Moves a job that is in the dead letter job table back to be a history job,
     * and resetting the retries (as the retries was 0 when it was put into the dead letter job table).
     *
     * @param jobIds ids of the jobs to move, cannot be null.
     * @param retries the number of retries (value greater than 0) which will be set on the jobs.
     * @throws FlowableObjectNotFoundException when one job with of the given ids is not found.
     * @throws FlowableIllegalArgumentException when the job cannot be moved to be a history job (e.g. because it's not history job)
     */
    // 批量将死信作业恢复为历史作业
    void bulkMoveDeadLetterJobsToHistoryJobs(Collection<String> jobIds, int retries);

    /**
     * Moves a suspended job from the suspended letter job table back to be an executable job. The retries are untouched.
     * 
     * @param jobId
     *            id of the job to move, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 将已挂起的作业恢复为可执行作业
    Job moveSuspendedJobToExecutableJob(String jobId);

    /**
     * Delete the job with the provided id.
     * 
     * @param jobId
     *            id of the job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 删除指定的可执行作业
    void deleteJob(String jobId);

    /**
     * Delete the timer job with the provided id.
     * 
     * @param jobId
     *            id of the timer job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 删除指定的定时作业
    void deleteTimerJob(String jobId);
    
    /**
     * Delete the suspended job with the provided id.
     * 
     * @param jobId
     *            id of the suspended job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 删除指定的已挂起作业
    void deleteSuspendedJob(String jobId);

    /**
     * Delete the dead letter job with the provided id.
     * 
     * @param jobId
     *            id of the dead letter job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 删除指定的死信作业
    void deleteDeadLetterJob(String jobId);
    
    /**
     * Delete the external worker job with the provided id.
     *
     * @param jobId id of the external worker job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException when there is no job with the given id.
     */
    // 删除指定的外部工作者作业
    void deleteExternalWorkerJob(String jobId);

    /**
     * Delete the history job with the provided id.
     * 
     * @param jobId
     *            id of the history job to delete, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when there is no job with the given id.
     */
    // 删除指定的历史作业
    void deleteHistoryJob(String jobId);

    /**
     * Sets the number of retries that a job has left.
     * 
     * Whenever the JobExecutor fails to execute a job, this value is decremented. When it hits zero, the job is supposed to be dead and not retried again. In that case, this method can be used to
     * increase the number of retries.
     * 
     * @param jobId
     *            id of the job to modify, cannot be null.
     * @param retries
     *            number of retries.
     */
    // 设置作业的剩余重试次数，用于失败作业的人工干预
    void setJobRetries(String jobId, int retries);

    /**
     * Sets the number of retries that a timer job has left.
     * 
     * Whenever the JobExecutor fails to execute a timer job, this value is decremented. When it hits zero, the job is supposed to be dead and not retried again. In that case, this method can be used
     * to increase the number of retries.
     * 
     * @param jobId
     *            id of the timer job to modify, cannot be null.
     * @param retries
     *            number of retries.
     */
    // 设置定时作业的剩余重试次数
    void setTimerJobRetries(String jobId, int retries);

    /**
     * Reschedule a timer job with a time date.
     * 
     * @param jobId
     *            id of the timer job to reschedule, cannot be null.
     * @param timeDate
     *            A fixed date in ISO 8601 format, when job will be fired
     */
    // 重新调度定时作业，指定固定触发时间
    Job rescheduleTimeDateJob(String jobId, String timeDate);

    /**
     * Reschedule a timer job with a time duration.
     * 
     * @param jobId
     *            id of the timer job to reschedule, cannot be null.
     * @param timeDuration
     *            How long the timer should run before it is fired in ISO 8601 format. For example, PT10D means the timer will run for 10 days before it fires.
     */
    // 重新调度定时作业，指定延迟时长
    Job rescheduleTimeDurationJob(String jobId, String timeDuration);

    /**
     * Reschedule a timer job with a time cycle.
     * 
     * @param jobId
     *            id of the timer job to reschedule, cannot be null.
     * @param timeCycle
     *            Specifies a repeating interval at which the timer will fire in ISO 8601 format. For example R3/PT10H means the timer will fire three timers in intervals of 10 hours.
     */
    // 重新调度定时作业，指定重复周期
    Job rescheduleTimeCycleJob(String jobId, String timeCycle);

    /**
     * Reschedule a timer job.
     * 
     * @param jobId
     *            id of the timer job to reschedule, cannot be null.
     * @param timeDate
     *            A fixed date in ISO 8601 format, when job will be fired
     * @param timeDuration
     *            How long the timer should run before it is fired in ISO 8601 format. For example, PT10D means the timer will run for 10 days before it fires.
     * @param timeCycle
     *            Specifies a repeating interval at which the timer will fire in ISO 8601 format. For example R3/PT10H means the timer will fire three timers in intervals of 10 hours.
     * @param endDate
     *            The date at which the application will stop creating additional jobs. The value should be provided in ISO8601 format. For example "2015-02-25T16:42:11+00:00".
     * @param calendarName
     *            The name of a business calendar defined in the process engine configuration. If null the default business calendars is used.
     */
    // 重新调度定时作业，支持固定时间/延迟/周期多种模式
    Job rescheduleTimerJob(String jobId, String timeDate, String timeDuration, String timeCycle, String endDate, String calendarName);

    /**
     * Returns the full stacktrace of the exception that occurs when the job with the given id was last executed. Returns null when the job has no exception stacktrace.
     * 
     * @param jobId
     *            id of the job, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when no job exists with the given id.
     */
    // 获取作业最近一次执行失败的异常堆栈信息
    String getJobExceptionStacktrace(String jobId);

    /**
     * Returns the full stacktrace of the exception that occurs when the {@link TimerJobEntity} with the given id was last executed. Returns null when the job has no exception stacktrace.
     * 
     * @param jobId
     *            id of the job, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when no job exists with the given id.
     */
    // 获取定时作业最近一次执行失败的异常堆栈信息
    String getTimerJobExceptionStacktrace(String jobId);

    /**
     * Returns the full stacktrace of the exception that occurs when the {@link SuspendedJobEntity} with the given id was last executed. Returns null when the job has no exception stacktrace.
     * 
     * @param jobId
     *            id of the job, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when no job exists with the given id.
     */
    // 获取已挂起作业的异常堆栈信息
    String getSuspendedJobExceptionStacktrace(String jobId);

    /**
     * Returns the full stacktrace of the exception that occurs when the {@link DeadLetterJobEntity} with the given id was last executed. Returns null when the job has no exception stacktrace.
     * 
     * @param jobId
     *            id of the job, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when no job exists with the given id.
     */
    // 获取死信作业的异常堆栈信息
    String getDeadLetterJobExceptionStacktrace(String jobId);
    
    /**
     * Returns the full error details that were passed to the {@link org.flowable.job.service.impl.persistence.entity.ExternalWorkerJobEntity} when the job was last failed. Returns null when the job has no error details.
     *
     * @param jobId id of the job, cannot be null.
     * @throws FlowableObjectNotFoundException when no job exists with the given id.
     */
    // 获取外部工作者作业的错误详情
    String getExternalWorkerJobErrorDetails(String jobId);

    // 触发或重新安排历史数据清理定时作业
    void handleHistoryCleanupTimerJob();
    
    // 获取所有批处理记录
    List<Batch> getAllBatches();
    
    // 根据搜索键查找批处理记录
    List<Batch> findBatchesBySearchKey(String searchKey);
    
    // 获取批处理的文档数据
    String getBatchDocument(String batchId);
    
    // 获取批处理分片对象
    BatchPart getBatchPart(String batchPartId);
    
    // 获取指定批处理的所有分片
    List<BatchPart> findBatchPartsByBatchId(String batchId);
    
    // 根据状态获取指定批处理的分片
    List<BatchPart> findBatchPartsByBatchIdAndStatus(String batchId, String status);
    
    // 获取批处理分片的文档数据
    String getBatchPartDocument(String batchPartId);
    
    /**
     * Returns a new BatchQuery implementation, that can be used to dynamically query the batches.
     */
    // 创建批处理查询对象
    BatchQuery createBatchQuery();
    
    // 创建批处理构建器
    BatchBuilder createBatchBuilder();
    
    /**
     * Returns a new BatchPartQuery implementation, that can be used to dynamically query the batch parts.
     */
    // 创建批处理分片查询对象
    BatchPartQuery createBatchPartQuery();

    // 创建批处理分片构建器
    BatchPartBuilder createBatchPartBuilder(Batch batch);

    // 删除指定的批处理记录
    void deleteBatch(String batchId);

    // 获取批处理的执行摘要信息
    BatchSummary getBatchSummary(String batchId);

    /** get the list of properties. */
    Map<String, String> getProperties();

    /**
     * programmatic schema update on a given connection returning feedback about what happened
     */
    // 执行数据库结构升级
    String databaseSchemaUpgrade(Connection connection, String catalog, String schema);

    /**
     * Executes a given command with the default {@link CommandConfig}.
     * 
     * @param command
     *            the command, cannot be null.
     * @return the result of command execution
     */
    // 直接执行引擎命令，绕过拦截器链
    <T> T executeCommand(Command<T> command);

    /**
     * Executes a given command with the specified {@link CommandConfig}.
     * 
     * @param config
     *            the command execution configuration, cannot be null.
     * @param command
     *            the command, cannot be null.
     * @return the result of command execution
     */
    // 直接执行引擎命令，绕过拦截器链
    <T> T executeCommand(CommandConfig config, Command<T> command);

    /**
     * Acquire a lock manager for the requested lock.
     * This is a stateless call, this means that every time a lock manager
     * is requested a new one would be created. Make sure that you release the lock
     * once you are done.
     *
     * @param lockName the name of the lock that is being requested
     *
     * @return the lock manager for the given lock
     */
    // 获取指定名称的分布式锁管理器
    LockManager getLockManager(String lockName);

    /**
     * Executes the sql contained in the {@link CustomSqlExecution} parameter.
     */
    // 执行自定义SQL查询
    <MapperType, ResultType> ResultType executeCustomSql(CustomSqlExecution<MapperType, ResultType> customSqlExecution);

    /**
     * Returns a list of event log entries, describing everything the engine has processed. Note that the event logging must specifically must be enabled in the process engine configuration.
     * 
     * Passing null as arguments will effectively fetch ALL event log entries. Be careful, as this list might be huge!
     */
    // 获取事件日志条目列表
    List<EventLogEntry> getEventLogEntries(Long startLogNr, Long pageSize);

    /**
     * Returns a list of event log entries for a specific process instance id. Note that the event logging must specifically must be enabled in the process engine configuration.
     * 
     * Passing null as arguments will effectively fetch ALL event log entries. Be careful, as this list might be huge!
     */
    // 获取指定流程实例的事件日志条目
    List<EventLogEntry> getEventLogEntriesByProcessInstanceId(String processInstanceId);

    /**
     * Delete a EventLogEntry. Typically only used in testing, as deleting log entries defeats the whole purpose of keeping a log.
     */
    // 删除指定事件日志条目
    void deleteEventLogEntry(long logNr);

    // External Worker

    /**
     * Create an {@link ExternalWorkerJobAcquireBuilder} that can be used to acquire jobs for an external worker.
     */
    // 创建外部工作者作业获取构建器，用于拉取待处理的外部作业
    ExternalWorkerJobAcquireBuilder createExternalWorkerJobAcquireBuilder();

    /**
     * Create an {@link ExternalWorkerJobFailureBuilder} that can be used to fail an external worker job.
     *
     * @param externalJobId the id of the external worker job
     * @param workerId the id of the worker doing the action
     */
    // 创建外部工作者作业失败构建器，用于报告作业执行失败
    ExternalWorkerJobFailureBuilder createExternalWorkerJobFailureBuilder(String externalJobId, String workerId);

    /**
     * Create an {@link ExternalWorkerCompletionBuilder} that can be used to transition the status of the external worker job.
     */
    // 创建外部工作者作业完成构建器，用于报告作业执行结果
    ExternalWorkerCompletionBuilder createExternalWorkerCompletionBuilder(String externalJobId, String workerId);

    /**
     * Unaquire a locked external worker job.
     */
    // 释放已获取的外部工作者作业锁定
    void unacquireExternalWorkerJob(String jobId, String workerId);
    
    /**
     * Unaquire all locked external worker jobs for worker.
     */
    // 释放指定工作者已获取的所有外部作业锁定
    void unacquireAllExternalWorkerJobsForWorker(String workerId);
    
    /**
     * Unaquire all locked external worker jobs for worker and tenant.
     */
    // 释放指定工作者在指定租户下已获取的所有外部作业锁定
    void unacquireAllExternalWorkerJobsForWorker(String workerId, String tenantId);
    
    /**
     * Create a {@link ChangeTenantIdBuilder} that can be used to change the tenant id of the process instances
     * and all the related instances. See {@link BpmnChangeTenantIdEntityTypes} for related instances.
     * <p>
     * You must provide the source tenant id and the destination tenant id. All instances from the source tenant id in the BPMN scope
     * will be changed to the target tenant id.
     */
    // 创建租户ID变更构建器，用于将BPMN相关实例从一个租户迁移到另一个
    ChangeTenantIdBuilder createChangeTenantIdBuilder(String fromTenantId, String toTenantId);

}
