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

package org.flowable.batch.service.impl.persistence.entity;

import java.util.List;

import org.flowable.batch.api.BatchPart;
import org.flowable.batch.api.BatchPartQuery;
import org.flowable.batch.api.BatchSummary;
import org.flowable.batch.service.BatchServiceConfiguration;
import org.flowable.batch.service.impl.BatchPartQueryImpl;
import org.flowable.batch.service.impl.persistence.entity.data.BatchPartDataManager;
import org.flowable.common.engine.impl.persistence.entity.AbstractServiceEngineEntityManager;
import org.flowable.common.engine.impl.persistence.entity.ByteArrayRef;

public class BatchPartEntityManagerImpl
    extends AbstractServiceEngineEntityManager<BatchServiceConfiguration, BatchPartEntity, BatchPartDataManager>
    implements BatchPartEntityManager {

    public BatchPartEntityManagerImpl(BatchServiceConfiguration batchServiceConfiguration, BatchPartDataManager batchPartDataManager) {
        super(batchServiceConfiguration, batchServiceConfiguration.getEngineName(), batchPartDataManager);
    }

    // 查找指定批处理下的所有分片
    @Override
    public List<BatchPart> findBatchPartsByBatchId(String batchId) {
        return dataManager.findBatchPartsByBatchId(batchId);
    }
    
    // 查找指定批处理下特定状态的分片
    @Override
    public List<BatchPart> findBatchPartsByBatchIdAndStatus(String batchId, String status) {
        return dataManager.findBatchPartsByBatchIdAndStatus(batchId, status);
    }
    
    // 按作用域ID和类型查找批处理分片
    @Override
    public List<BatchPart> findBatchPartsByScopeIdAndType(String scopeId, String scopeType) {
        return dataManager.findBatchPartsByScopeIdAndType(scopeId, scopeType);
    }

    // 查找符合查询条件的批处理分片列表
    @Override
    public List<BatchPart> findBatchPartsByQueryCriteria(BatchPartQuery batchPartQuery) {
        return dataManager.findBatchPartsByQueryCriteria((BatchPartQueryImpl) batchPartQuery);
    }

    // 查找符合查询条件的批处理分片数量
    @Override
    public long findBatchPartCountByQueryCriteria(BatchPartQuery batchPartQuery) {
        return dataManager.findBatchPartCountByQueryCriteria((BatchPartQueryImpl) batchPartQuery);
    }

    // 查找指定批处理下分片的统计摘要
    @Override
    public BatchSummary findBatchPartCountSummaryByBatchId(String batchId) {
        return dataManager.findBatchPartCountSummaryByBatchId(batchId);
    }

    // 创建批处理分片
    @Override
    public BatchPartEntity createBatchPart(BatchEntity parentBatch, String status, String scopeId, String subScopeId, String scopeType) {
        BatchPartEntity batchPartEntity = dataManager.create();
        batchPartEntity.setBatchId(parentBatch.getId());
        batchPartEntity.setType(parentBatch.getBatchType());
        batchPartEntity.setBatchType(parentBatch.getBatchType());
        batchPartEntity.setScopeId(scopeId);
        batchPartEntity.setSubScopeId(subScopeId);
        batchPartEntity.setScopeType(scopeType);
        batchPartEntity.setSearchKey(parentBatch.getBatchSearchKey());
        batchPartEntity.setSearchKey2(parentBatch.getBatchSearchKey2());
        batchPartEntity.setBatchSearchKey(parentBatch.getBatchSearchKey());
        batchPartEntity.setBatchSearchKey2(parentBatch.getBatchSearchKey2());
        batchPartEntity.setStatus(status);
        if (parentBatch.getTenantId() != null) {
            batchPartEntity.setTenantId(parentBatch.getTenantId());
        }
        batchPartEntity.setCreateTime(getClock().getCurrentTime());
        insert(batchPartEntity);
        
        return batchPartEntity;
    }
    
    @Override
    public BatchPartEntity completeBatchPart(String batchPartId, String status, String resultJson) {
        BatchPartEntity batchPartEntity = getBatchPartEntityManager().findById(batchPartId);
        batchPartEntity.setCompleteTime(getClock().getCurrentTime());
        batchPartEntity.setStatus(status);
        batchPartEntity.setResultDocumentJson(resultJson, serviceConfiguration.getEngineName());
        
        return batchPartEntity;
    }

    // 删除批处理分片实体及其关联资源
    @Override
    public void deleteBatchPartEntityAndResources(BatchPartEntity batchPartEntity) {
        ByteArrayRef resultDocRefId = batchPartEntity.getResultDocRefId();

        if (resultDocRefId != null && resultDocRefId.getId() != null) {
            resultDocRefId.delete(serviceConfiguration.getEngineName());
        }

        delete(batchPartEntity);
    }

    protected BatchPartEntityManager getBatchPartEntityManager() {
        return serviceConfiguration.getBatchPartEntityManager();
    }
}