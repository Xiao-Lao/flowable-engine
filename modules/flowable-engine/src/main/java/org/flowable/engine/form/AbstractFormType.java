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

package org.flowable.engine.form;

/**
 * Custom form types should extend this abstract class.
 * 
 * @author Tom Baeyens
 * @author Joram Barrez
 */
public abstract class AbstractFormType implements FormType {

    private static final long serialVersionUID = 1L;

    // 将表单提交的字符串值转换为流程变量的Java对象
    public abstract Object convertFormValueToModelValue(String propertyValue);

    // 将流程变量的Java对象转换为表单显示的字符串值
    public abstract String convertModelValueToFormValue(Object modelValue);

    @Override
    public Object getInformation(String key) {
        return null;
    }

}
