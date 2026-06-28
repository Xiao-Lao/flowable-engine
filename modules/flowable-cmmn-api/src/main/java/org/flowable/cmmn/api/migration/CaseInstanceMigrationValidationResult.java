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

package org.flowable.cmmn.api.migration;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Valentin Zickner
 */
public class CaseInstanceMigrationValidationResult {

    protected List<String> validationMessages = new ArrayList<>();

    // 添加验证消息
    public CaseInstanceMigrationValidationResult addValidationMessage(String message) {
        validationMessages.add(message);
        return this;
    }

    // 合并另一个验证结果
    public CaseInstanceMigrationValidationResult addValidationResult(CaseInstanceMigrationValidationResult result) {
        if (result != null) {
            validationMessages.addAll(result.validationMessages);
        }
        return this;
    }

    // 判断验证结果中是否包含错误
    public boolean hasErrors() {
        return !validationMessages.isEmpty();
    }

    public boolean isMigrationValid() {
        return validationMessages.isEmpty();
    }

    public List<String> getValidationMessages() {
        return validationMessages;
    }
}
