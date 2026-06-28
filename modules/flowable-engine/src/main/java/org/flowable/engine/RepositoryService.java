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

import java.io.InputStream;
import java.util.Date;
import java.util.List;

import org.flowable.bpmn.model.BpmnModel;
import org.flowable.common.engine.api.FlowableException;
import org.flowable.common.engine.api.FlowableObjectNotFoundException;
import org.flowable.dmn.api.DmnDecision;
import org.flowable.engine.app.AppModel;
import org.flowable.engine.repository.DeploymentBuilder;
import org.flowable.engine.repository.DeploymentMergeStrategy;
import org.flowable.engine.repository.DeploymentQuery;
import org.flowable.engine.repository.DiagramLayout;
import org.flowable.engine.repository.MergeMode;
import org.flowable.engine.repository.Model;
import org.flowable.engine.repository.ModelQuery;
import org.flowable.engine.repository.NativeDeploymentQuery;
import org.flowable.engine.repository.NativeModelQuery;
import org.flowable.engine.repository.NativeProcessDefinitionQuery;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.repository.ProcessDefinitionQuery;
import org.flowable.form.api.FormDefinition;
import org.flowable.identitylink.api.IdentityLink;
import org.flowable.validation.ValidationError;

/**
 * Service providing access to the repository of process definitions and deployments.
 * 
 * @author Tom Baeyens
 * @author Falko Menge
 * @author Tijs Rademakers
 * @author Joram Barrez
 * @author Henry Yan
 * @author Yvo Swillens
 */
public interface RepositoryService {

    /** Starts creating a new deployment */
    // 创建新的部署构建器，用于配置和执行流程定义的部署
    DeploymentBuilder createDeployment();

    /**
     * Deletes the given deployment.
     * 
     * @param deploymentId
     *            id of the deployment, cannot be null.
     * @throws RuntimeException
     *             if there are still runtime or history process instances or jobs.
     */
    // 删除指定部署，若仍有运行中的流程实例或历史数据则抛异常
    void deleteDeployment(String deploymentId);

    /**
     * Deletes the given deployment and cascade deletion to process instances, history process instances and jobs.
     * 
     * @param deploymentId
     *            id of the deployment, cannot be null.
     */
    // 删除指定部署，cascade为true时级联删除关联的流程实例、历史数据和作业
    void deleteDeployment(String deploymentId, boolean cascade);

    /**
     * Sets the category of the deployment. Deployments can be queried by category: see {@link DeploymentQuery#deploymentCategory(String)}.
     * 
     * @throws FlowableObjectNotFoundException
     *             if no deployment with the provided id can be found.
     */
    // 设置部署的分类标签，便于按类别查询和管理部署
    void setDeploymentCategory(String deploymentId, String category);

    /**
     * Sets the key of the deployment. Deployments can be queried by key: see {@link DeploymentQuery#deploymentKey(String)}.
     * 
     * @throws FlowableObjectNotFoundException
     *             if no deployment with the provided id can be found.
     */
    // 设置部署的业务键，便于按key查询和管理部署
    void setDeploymentKey(String deploymentId, String key);

    /**
     * Retrieves a list of deployment resources for the given deployment, ordered alphabetically.
     * 
     * @param deploymentId
     *            id of the deployment, cannot be null.
     */
    // 获取指定部署包含的所有资源文件名列表
    List<String> getDeploymentResourceNames(String deploymentId);

    /**
     * Gives access to a deployment resource through a stream of bytes.
     * 
     * @param deploymentId
     *            id of the deployment, cannot be null.
     * @param resourceName
     *            name of the resource, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the resource doesn't exist in the given deployment or when no deployment exists for the given deploymentId.
     */
    // 以字节流方式读取部署中的指定资源文件
    InputStream getResourceAsStream(String deploymentId, String resourceName);

    /**
     * 
     * EXPERIMENTAL FEATURE!
     * 
     * Changes the tenant identifier of a deployment to match the given tenant identifier. This change will cascade to any related entity: - process definitions related to the deployment - process
     * instances related to those process definitions - executions related to those process instances - tasks related to those process instances - jobs related to the process definitions and process
     * instances
     * 
     * This method can be used in the case that there was no tenant identifier set on the deployment or those entities before.
     * 
     * This method can be used to remove a tenant identifier from the deployment and related entities (simply pass null).
     * 
     * Important: no optimistic locking will be done while executing the tenant identifier change!
     * 
     * This is an experimental feature, mainly because it WILL NOT work properly in a clustered environment without special care: suppose some process instance is in flight. The process definition is
     * in the process definition cache. When a task or job is created when continuing the process instance, the process definition cache will be consulted to get the process definition and from it the
     * tenant identifier. Since it's cached, it will not be the new tenant identifier. This method does clear the cache for this engineinstance , but it will not be cleared on other nodes in a cluster
     * (unless using a shared process definition cache).
     * 
     * @param deploymentId
     *            The id of the deployment of which the tenant identifier will be changed.
     * @param newTenantId
     *            The new tenant identifier.
     */
    // 变更部署的租户标识，级联更新所有关联实体（流程定义、实例、任务、作业等）
    void changeDeploymentTenantId(String deploymentId, String newTenantId);

    /**
     *
     * EXPERIMENTAL FEATURE!
     *
     * See more usage information {@link RepositoryService#changeDeploymentTenantId(String, String)}
     *
     * @param deploymentId
     *            The id of the deployment of which the tenant identifier will be changed.
     * @param newTenantId
     *            The new tenant identifier.
     * @param mergeMode
     *            Mode which is used to merge the deployment into the new tenant, in case the second tenant already has the same deployment key
     */
    // 变更部署的租户标识，级联更新所有关联实体（流程定义、实例、任务、作业等）
    void changeDeploymentTenantId(String deploymentId, String newTenantId, MergeMode mergeMode);

    /**
     *
     * EXPERIMENTAL FEATURE!
     *
     * See more usage information {@link RepositoryService#changeDeploymentTenantId(String, String)}
     *
     * @param deploymentId
     *            The id of the deployment of which the tenant identifier will be changed.
     * @param newTenantId
     *            The new tenant identifier.
     * @param deploymentMergeStrategy
     *            Strategy to be used to merge the deployment into the new tenant, in case the second tenant already has this deployment key
     */
    // 变更部署的租户标识，级联更新所有关联实体（流程定义、实例、任务、作业等）
    void changeDeploymentTenantId(String deploymentId, String newTenantId, DeploymentMergeStrategy deploymentMergeStrategy);

    /**
     * Changes the parent deployment id of a deployment. This is used to move deployments to a different app deployment parent.
     * 
     * @param deploymentId
     *              The id of the deployment of which the parent deployment identifier will be changed.
     * @param newParentDeploymentId
     *              The new parent deployment identifier.
     */
    // 变更部署的父部署ID，用于在不同应用部署间移动部署
    void changeDeploymentParentDeploymentId(String deploymentId, String newParentDeploymentId);

    /** Query process definitions. */
    // 创建流程定义查询对象，支持按各种条件检索流程定义
    ProcessDefinitionQuery createProcessDefinitionQuery();

    /**
     * Returns a new {@link org.flowable.common.engine.api.query.NativeQuery} for process definitions.
     */
    // 创建原生SQL查询对象，用于自定义SQL查询流程定义
    NativeProcessDefinitionQuery createNativeProcessDefinitionQuery();

    /** Query deployment. */
    // 创建部署查询对象，支持按各种条件检索部署记录
    DeploymentQuery createDeploymentQuery();

    /**
     * Returns a new {@link org.flowable.common.engine.api.query.NativeQuery} for deployment.
     */
    // 创建原生SQL查询对象，用于自定义SQL查询部署记录
    NativeDeploymentQuery createNativeDeploymentQuery();

    /**
     * Suspends the process definition with the given id.
     * 
     * If a process definition is in state suspended, it will not be possible to start new process instances based on the process definition.
     * 
     * <strong>Note: all the process instances of the process definition will still be active (ie. not suspended)!</strong>
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found
     * @throws FlowableException
     *             if the process definition is already in state suspended.
     */
    // 按ID挂起流程定义，挂起后不能再基于该定义启动新实例
    void suspendProcessDefinitionById(String processDefinitionId);

    /**
     * Suspends the process definition with the given id.
     * 
     * If a process definition is in state suspended, it will not be possible to start new process instances based on the process definition.
     * 
     * @param suspendProcessInstances
     *            If true, all the process instances of the provided process definition will be suspended too.
     * @param suspensionDate
     *            The date on which the process definition will be suspended. If null, the process definition is suspended immediately. Note: The job executor needs to be active to use this!
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found.
     * @throws FlowableException
     *             if the process definition is already in state suspended.
     */
    // 按ID挂起流程定义，挂起后不能再基于该定义启动新实例
    void suspendProcessDefinitionById(String processDefinitionId, boolean suspendProcessInstances, Date suspensionDate);

    /**
     * Suspends the <strong>all</strong> process definitions with the given key (= id in the bpmn20.xml file).
     * 
     * If a process definition is in state suspended, it will not be possible to start new process instances based on the process definition.
     * 
     * <strong>Note: all the process instances of the process definition will still be active (ie. not suspended)!</strong>
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found
     * @throws FlowableException
     *             if the process definition is already in state suspended.
     */
    // 按key挂起所有版本的流程定义，可选同时挂起关联的流程实例
    void suspendProcessDefinitionByKey(String processDefinitionKey);

    /**
     * Suspends the <strong>all</strong> process definitions with the given key (= id in the bpmn20.xml file).
     * 
     * If a process definition is in state suspended, it will not be possible to start new process instances based on the process definition.
     * 
     * @param suspendProcessInstances
     *            If true, all the process instances of the provided process definition will be suspended too.
     * @param suspensionDate
     *            The date on which the process definition will be suspended. If null, the process definition is suspended immediately. Note: The job executor needs to be active to use this!
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found
     * @throws FlowableException
     *             if the process definition is already in state suspended.
     */
    // 按key挂起所有版本的流程定义，可选同时挂起关联的流程实例
    void suspendProcessDefinitionByKey(String processDefinitionKey, boolean suspendProcessInstances, Date suspensionDate);

    /**
     * Similar to {@link #suspendProcessDefinitionByKey(String)}, but only applicable for the given tenant identifier.
     */
    // 按key挂起所有版本的流程定义，可选同时挂起关联的流程实例
    void suspendProcessDefinitionByKey(String processDefinitionKey, String tenantId);

    /**
     * Similar to {@link #suspendProcessDefinitionByKey(String, boolean, Date)}, but only applicable for the given tenant identifier.
     */
    // 按key挂起所有版本的流程定义，可选同时挂起关联的流程实例
    void suspendProcessDefinitionByKey(String processDefinitionKey, boolean suspendProcessInstances, Date suspensionDate, String tenantId);

    /**
     * Activates the process definition with the given id.
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found or if the process definition is already in state active.
     */
    // 按ID激活已挂起的流程定义，恢复启动新实例的能力
    void activateProcessDefinitionById(String processDefinitionId);

    /**
     * Activates the process definition with the given id.
     * 
     * @param activationDate
     *            The date on which the process definition will be activated. If null, the process definition is activated immediately. Note: The job executor needs to be active to use this!
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found.
     * @throws FlowableException
     *             if the process definition is already in state active.
     */
    // 按ID激活已挂起的流程定义，恢复启动新实例的能力
    void activateProcessDefinitionById(String processDefinitionId, boolean activateProcessInstances, Date activationDate);

    /**
     * Activates the process definition with the given key (=id in the bpmn20.xml file).
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found.
     * @throws FlowableException
     *             if the process definition is already in state active.
     */
    // 按key激活所有版本的流程定义，可选同时激活关联的流程实例
    void activateProcessDefinitionByKey(String processDefinitionKey);

    /**
     * Activates the process definition with the given key (=id in the bpmn20.xml file).
     * 
     * @param activationDate
     *            The date on which the process definition will be activated. If null, the process definition is activated immediately. Note: The job executor needs to be active to use this!
     * 
     * @throws FlowableObjectNotFoundException
     *             if no such processDefinition can be found.
     * @throws FlowableException
     *             if the process definition is already in state active.
     */
    // 按key激活所有版本的流程定义，可选同时激活关联的流程实例
    void activateProcessDefinitionByKey(String processDefinitionKey, boolean activateProcessInstances, Date activationDate);

    /**
     * Similar to {@link #activateProcessDefinitionByKey(String)}, but only applicable for the given tenant identifier.
     */
    // 按key激活所有版本的流程定义，可选同时激活关联的流程实例
    void activateProcessDefinitionByKey(String processDefinitionKey, String tenantId);

    /**
     * Similar to {@link #activateProcessDefinitionByKey(String, boolean, Date)} , but only applicable for the given tenant identifier.
     */
    // 按key激活所有版本的流程定义，可选同时激活关联的流程实例
    void activateProcessDefinitionByKey(String processDefinitionKey, boolean activateProcessInstances, Date activationDate, String tenantId);

    /**
     * Sets the category of the process definition. Process definitions can be queried by category: see {@link ProcessDefinitionQuery#processDefinitionCategory(String)}.
     * 
     * @throws FlowableObjectNotFoundException
     *             if no process definition with the provided id can be found.
     */
    // 设置流程定义的分类，便于按类别组织和查询流程定义
    void setProcessDefinitionCategory(String processDefinitionId, String category);

    /**
     * Gives access to a deployed process model, e.g., a BPMN 2.0 XML file, through a stream of bytes.
     * 
     * @param processDefinitionId
     *            id of a {@link ProcessDefinition}, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the process model doesn't exist.
     */
    // 获取已部署的流程模型文件（如BPMN 2.0 XML）的字节流
    InputStream getProcessModel(String processDefinitionId);

    /**
     * Gives access to a deployed process diagram, e.g., a PNG image, through a stream of bytes.
     * 
     * @param processDefinitionId
     *            id of a {@link ProcessDefinition}, cannot be null.
     * @return null when the diagram resource name of a {@link ProcessDefinition} is null.
     * @throws FlowableObjectNotFoundException
     *             when the process diagram doesn't exist.
     */
    // 获取已部署的流程图（如PNG图片）的字节流
    InputStream getProcessDiagram(String processDefinitionId);

    /**
     * Returns the {@link ProcessDefinition} including all BPMN information like additional Properties (e.g. documentation).
     */
    // 获取指定ID的流程定义对象，包含BPMN模型的完整信息
    ProcessDefinition getProcessDefinition(String processDefinitionId);

    /**
     * Checks if the process definition should be executed by the V5 engine.
     */
    // 检查指定流程定义是否需要由V5兼容引擎执行
    Boolean isFlowable5ProcessDefinition(String processDefinitionId);

    /**
     * Checks if the process definition is suspended.
     */
    // 检查指定流程定义当前是否处于挂起状态
    boolean isProcessDefinitionSuspended(String processDefinitionId);

    /**
     * Returns the {@link BpmnModel} corresponding with the process definition with the provided process definition id. The {@link BpmnModel} is a pojo versions of the BPMN 2.0 xml and can be used to
     * introspect the process definition using regular Java.
     */
    // 获取流程定义对应的BpmnModel对象，可用Java方式内省流程结构
    BpmnModel getBpmnModel(String processDefinitionId);

    /**
     * Provides positions and dimensions of elements in a process diagram as provided by {@link RepositoryService#getProcessDiagram(String)}.
     * 
     * This method requires a process model and a diagram image to be deployed.
     * 
     * @param processDefinitionId
     *            id of a {@link ProcessDefinition}, cannot be null.
     * @return DiagramLayout instance containing diagram info, null when the input stream of a process diagram is null.
     * @throws FlowableObjectNotFoundException
     *             when the process model or diagram doesn't exist.
     */
    // 获取流程图中各元素的位置和尺寸信息
    DiagramLayout getProcessDiagramLayout(String processDefinitionId);

    /**
     * Returns the app resource object (.app file) for a deployment.
     */
    // 获取部署中的.app资源文件的原始对象
    Object getAppResourceObject(String deploymentId);

    /**
     * Returns the app model object (.app file) for a deployment.
     */
    // 获取部署中的.app资源文件解析后的AppModel对象
    AppModel getAppResourceModel(String deploymentId);

    /**
     * Creates a new model. The model is transient and must be saved using {@link #saveModel(Model)}.
     */
    // 创建一个新的瞬态模型对象，需调用saveModel持久化
    Model newModel();

    /**
     * Saves the model. If the model already existed, the model is updated otherwise a new model is created.
     * 
     * @param model
     *            model to save, cannot be null.
     */
    // 保存或更新模型到持久化存储
    void saveModel(Model model);

    /**
     * @param modelId
     *            id of model to delete, cannot be null. When an id is passed for a non-existent model, this operation is ignored.
     */
    // 删除指定ID的模型
    void deleteModel(String modelId);

    /**
     * Saves the model editor source for a model
     * 
     * @param modelId
     *            id of model to delete, cannot be null. When an id is passed for a non-existent model, this operation is ignored.
     */
    // 保存模型的编辑器源数据（如JSON格式的模型定义）
    void addModelEditorSource(String modelId, byte[] bytes);

    /**
     * Saves the model editor source extra for a model
     * 
     * @param modelId
     *            id of model to delete, cannot be null. When an id is passed for an unexisting model, this operation is ignored.
     */
    // 保存模型的额外编辑器源数据（如缩略图等）
    void addModelEditorSourceExtra(String modelId, byte[] bytes);

    /** Query models. */
    // 创建模型查询对象，支持按各种条件检索模型
    ModelQuery createModelQuery();

    /**
     * Returns a new {@link org.flowable.common.engine.api.query.NativeQuery} for process definitions.
     */
    // 创建原生SQL查询对象，用于自定义SQL查询模型
    NativeModelQuery createNativeModelQuery();

    /**
     * Returns the {@link Model}
     * 
     * @param modelId
     *            id of model
     */
    // 获取指定ID的模型对象
    Model getModel(String modelId);

    /**
     * Returns the model editor source as a byte array
     * 
     * @param modelId
     *            id of model
     */
    // 获取模型的编辑器源数据字节数组
    byte[] getModelEditorSource(String modelId);

    /**
     * Returns the model editor source extra as a byte array
     * 
     * @param modelId
     *            id of model
     */
    // 获取模型的额外编辑器源数据字节数组
    byte[] getModelEditorSourceExtra(String modelId);

    /**
     * Authorizes a candidate user for a process definition.
     * 
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     * @param userId
     *            id of the user involve, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the process definition or user doesn't exist.
     */
    // 授权指定用户为流程定义的候选启动人
    void addCandidateStarterUser(String processDefinitionId, String userId);

    /**
     * Authorizes a candidate group for a process definition.
     * 
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     * @param groupId
     *            id of the group involve, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the process definition or group doesn't exist.
     */
    // 授权指定用户组为流程定义的候选启动组
    void addCandidateStarterGroup(String processDefinitionId, String groupId);

    /**
     * Removes the authorization of a candidate user for a process definition.
     * 
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     * @param userId
     *            id of the user involve, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the process definition or user doesn't exist.
     */
    // 移除用户对流程定义的候选启动权限
    void deleteCandidateStarterUser(String processDefinitionId, String userId);

    /**
     * Removes the authorization of a candidate group for a process definition.
     * 
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     * @param groupId
     *            id of the group involve, cannot be null.
     * @throws FlowableObjectNotFoundException
     *             when the process definition or group doesn't exist.
     */
    // 移除用户组对流程定义的候选启动权限
    void deleteCandidateStarterGroup(String processDefinitionId, String groupId);
    
    /**
     * Retrieves the {@link IdentityLink}s associated with the given process definition. Such an {@link IdentityLink} informs how a certain identity (eg. group or user) is authorized for a certain
     * process definition
     */
    // 获取流程定义关联的所有身份关系，表明哪些用户/组有启动权限
    List<IdentityLink> getIdentityLinksForProcessDefinition(String processDefinitionId);

    /**
     * Validates the given process definition against the rules for executing a process definition on the process engine.
     * 
     * To create such a {@link BpmnModel} from a String, following code may be used:
     * 
     * XMLInputFactory xif = XMLInputFactory.newInstance(); InputStreamReader in = new InputStreamReader(new ByteArrayInputStream(myProcess.getBytes()), "UTF-8"); // Change to other streams for eg
     * from classpath XMLStreamReader xtr = xif.createXMLStreamReader(in); bpmnModel = new BpmnXMLConverter().convertToBpmnModel(xtr);
     * 
     */
    // 校验BPMN模型是否符合引擎执行规范，返回验证错误列表
    List<ValidationError> validateProcess(BpmnModel bpmnModel);

    /**
     * Retrieves the {@link DmnDecision}s associated with the given process definition.
     *
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     *
     */
    // 获取流程定义中关联的所有DMN决策表
    List<DmnDecision> getDecisionsForProcessDefinition(String processDefinitionId);

    /**
     * Retrieves the {@link FormDefinition}s associated with the given process definition.
     *
     * @param processDefinitionId
     *            id of the process definition, cannot be null.
     *
     */
    // 获取流程定义中关联的所有表单定义
    List<FormDefinition> getFormDefinitionsForProcessDefinition(String processDefinitionId);

}
