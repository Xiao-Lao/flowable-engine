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

import java.util.ArrayList;
import java.util.List;

/**
 * @author Tijs Rademakers
 * @author Joram Barrez
 */
public class ScriptTask extends Task implements HasInParameters {

    protected String scriptFormat;
    protected String script;
    protected String resultVariable;
    protected String skipExpression;
    protected boolean autoStoreVariables; // see https://activiti.atlassian.net/browse/ACT-1626

    protected boolean doNotIncludeVariables = false;
    protected List<IOParameter> inParameters;

    public String getScriptFormat() {
        return scriptFormat;
    }

    public void setScriptFormat(String scriptFormat) {
        this.scriptFormat = scriptFormat;
    }

    public String getScript() {
        return script;
    }

    public void setScript(String script) {
        this.script = script;
    }

    public String getResultVariable() {
        return resultVariable;
    }

    public void setResultVariable(String resultVariable) {
        this.resultVariable = resultVariable;
    }

    public String getSkipExpression() {
        return skipExpression;
    }

    public void setSkipExpression(String skipExpression) {
        this.skipExpression = skipExpression;
    }

    public boolean isAutoStoreVariables() {
        return autoStoreVariables;
    }

    public void setAutoStoreVariables(boolean autoStoreVariables) {
        this.autoStoreVariables = autoStoreVariables;
    }

    public boolean isDoNotIncludeVariables() {
        return doNotIncludeVariables;
    }

    public void setDoNotIncludeVariables(boolean doNotIncludeVariables) {
        this.doNotIncludeVariables = doNotIncludeVariables;
    }

    @Override
    public List<IOParameter> getInParameters() {
        return inParameters;
    }
    // 添加输入参数

    @Override
    public void addInParameter(IOParameter inParameter) {
        if (inParameters == null) {
            inParameters = new ArrayList<>();
        }
        inParameters.add(inParameter);
    }

    @Override
    public void setInParameters(List<IOParameter> inParameters) {
        this.inParameters = inParameters;
    }
    // 深拷贝当前对象，确保修改副本不影响原始定义

    @Override
    public ScriptTask clone() {
        ScriptTask clone = new ScriptTask();
        clone.setValues(this);
        return clone;
    }
    // 从另一个同类型对象复制所有属性值到当前对象

    public void setValues(ScriptTask otherElement) {
        super.setValues(otherElement);
        setScriptFormat(otherElement.getScriptFormat());
        setScript(otherElement.getScript());
        setResultVariable(otherElement.getResultVariable());
        setSkipExpression(otherElement.getSkipExpression());
        setAutoStoreVariables(otherElement.isAutoStoreVariables());
        setDoNotIncludeVariables(otherElement.isDoNotIncludeVariables());

        inParameters = null;
        if (otherElement.getInParameters() != null && !otherElement.getInParameters().isEmpty()) {
            inParameters = new ArrayList<>();
            for (IOParameter parameter : otherElement.getInParameters()) {
                inParameters.add(parameter.clone());
            }
        }
    }
}
