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
package org.flowable.bpmn.model;

public class Import extends BaseElement {

    protected String importType;
    protected String location;
    protected String namespace;

    public String getImportType() {
        return importType;
    }

    public void setImportType(String importType) {
        this.importType = importType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }
    // 深拷贝当前对象，确保修改副本不影响原始定义

    @Override
    public Import clone() {
        Import clone = new Import();
        clone.setValues(this);
        return clone;
    }
    // 从另一个同类型对象复制所有属性值到当前对象

    public void setValues(Import otherElement) {
        super.setValues(otherElement);
        setImportType(otherElement.getImportType());
        setLocation(otherElement.getLocation());
        setNamespace(otherElement.getNamespace());
    }
}
