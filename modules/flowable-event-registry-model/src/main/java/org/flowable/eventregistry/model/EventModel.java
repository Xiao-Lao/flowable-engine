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

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonSetter;

@JsonInclude(Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class EventModel {

    protected String key;
    protected String name;
    protected Map<String, EventPayload> payload = new LinkedHashMap<>();

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // 从所有载荷中筛选出标记为header的条目
    @JsonIgnore
    public Collection<EventPayload> getHeaders() {
        return payload.values()
                .stream()
                .filter(EventPayload::isHeader)
                .collect(Collectors.toList());
    }
    
    // 从所有载荷中筛选出关联参数，用于事件与流程实例的匹配
    @JsonIgnore
    public Collection<EventPayload> getCorrelationParameters() {
        return payload.values()
                .stream()
                .filter(EventPayload::isCorrelationParameter)
                .collect(Collectors.toList());
    }

    // 根据名称获取指定的载荷定义
    public EventPayload getPayload(String name) {
        return payload.get(name);
    }

    @JsonGetter
    public Collection<EventPayload> getPayload() {
        return payload.values();
    }

    // 反序列化时将载荷集合按名称索引存入map，便于按名称快速查找
    @JsonSetter
    public void setPayload(Collection<EventPayload> payload) {
        for (EventPayload eventPayload : payload) {
            this.payload.put(eventPayload.getName(), eventPayload);
        }
    }
    
    // 添加或标记一个载荷为header；若已存在则只设置header标志
    public void addHeader(String name, String type) {
        EventPayload eventPayload = payload.get(name);
        if (eventPayload != null) {
            eventPayload.setHeader(true);
        } else {
            payload.put(name, EventPayload.header(name, type));
        }
    }

    // 添加或更新一个载荷条目；若已存在则更新其类型
    public void addPayload(String name, String type) {
        EventPayload eventPayload = payload.get(name);
        if (eventPayload != null) {
            eventPayload.setType(type);
        } else {
            payload.put(name, new EventPayload(name, type));
        }
    }

    public void addPayload(EventPayload payload) {
        this.payload.put(payload.getName(), payload);
    }

    // 添加或标记一个载荷为关联参数，用于事件与流程实例的匹配
    public EventPayload addCorrelation(String name, String type) {
        EventPayload eventPayload = payload.get(name);
        if (eventPayload != null) {
            eventPayload.setCorrelationParameter(true);
        } else {
            eventPayload = EventPayload.correlation(name, type);
            payload.put(name, eventPayload);
        }
        
        return eventPayload;
    }
    
    // 将指定载荷标记为全量载荷，同时清除其关联参数和header标志
    public void addFullPayload(String name) {
        EventPayload eventPayload = payload.get(name);
        if (eventPayload != null) {
            eventPayload.setFullPayload(true);
            eventPayload.setCorrelationParameter(false);
            eventPayload.setHeader(false);
        } else {
            payload.put(name, EventPayload.fullPayload(name));
        }
    }
}
