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
package org.flowable.eventregistry.model;

import java.util.Map;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * @author Joram Barrez
 * @author Filip Hrisafov
 */
public class EventPayload {

    protected String name;
    protected String type;
    protected boolean header;
    protected boolean correlationParameter;
    protected boolean isFullPayload;
    protected boolean metaParameter;
    protected Map<String, String> extensionProperties;

    public EventPayload() {}

    public EventPayload(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public boolean isHeader() {
        return header;
    }

    public void setHeader(boolean header) {
        this.header = header;
    }
    
    // 工厂方法：创建一个标记为header的载荷
    public static EventPayload header(String name, String type) {
        EventPayload payload = new EventPayload(name, type);
        payload.setHeader(true);
        return payload;
    }
    
    // 工厂方法：创建同时标记为header和关联参数的载荷
    public static EventPayload headerWithCorrelation(String name, String type) {
        EventPayload payload = new EventPayload(name, type);
        payload.setHeader(true);
        payload.setCorrelationParameter(true);
        return payload;
    }

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public boolean isCorrelationParameter() {
        return correlationParameter;
    }

    public void setCorrelationParameter(boolean correlationParameter) {
        this.correlationParameter = correlationParameter;
    }

    // 工厂方法：创建一个标记为关联参数的载荷
    public static EventPayload correlation(String name, String type) {
        EventPayload payload = new EventPayload(name, type);
        payload.setCorrelationParameter(true);
        return payload;
    }

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public boolean isFullPayload() {
        return isFullPayload;
    }

    public void setFullPayload(boolean isFullPayload) {
        this.isFullPayload = isFullPayload;
    }
    
    // 工厂方法：创建一个标记为全量载荷的条目，不设类型
    public static EventPayload fullPayload(String name) {
        EventPayload payload = new EventPayload();
        payload.name = name;
        payload.setFullPayload(true);
        return payload;
    }

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public boolean isMetaParameter() {
        return metaParameter;
    }

    public void setMetaParameter(boolean metaParameter) {
        this.metaParameter = metaParameter;
    }

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public Map<String, String> getExtensionProperties() {
        return extensionProperties;
    }

    public void setExtensionProperties(Map<String, String> extensionProperties) {
        this.extensionProperties = extensionProperties;
    }

    // 判断该载荷是否不属于事件体（header、全量载荷或元参数不放入body）
    @JsonIgnore
    public boolean isNotForBody() {
        return header || isFullPayload || metaParameter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EventPayload that = (EventPayload) o;
        return Objects.equals(name, that.name) && Objects.equals(type, that.type) && correlationParameter == that.correlationParameter
                && header == that.header && isFullPayload == that.isFullPayload && metaParameter == that.metaParameter;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}
