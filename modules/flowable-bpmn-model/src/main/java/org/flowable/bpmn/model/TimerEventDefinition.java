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

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * @author Tijs Rademakers
 */
public class TimerEventDefinition extends EventDefinition {

    private static final Set<EventDefinitionLocation> SUPPORTED_LOCATIONS = Collections.unmodifiableSet(EnumSet.of(
            EventDefinitionLocation.START_EVENT,
            EventDefinitionLocation.EVENT_SUBPROCESS_START_EVENT,
            EventDefinitionLocation.INTERMEDIATE_CATCH_EVENT,
            EventDefinitionLocation.BOUNDARY_EVENT));

    @Override
    public Set<EventDefinitionLocation> getSupportedLocations() {
        return SUPPORTED_LOCATIONS;
    }

    protected String timeDate;
    protected String timeDuration;
    protected String timeCycle;
    protected String endDate;
    protected String calendarName;

    public String getTimeDate() {
        return timeDate;
    }

    public void setTimeDate(String timeDate) {
        this.timeDate = timeDate;
    }

    public String getTimeDuration() {
        return timeDuration;
    }

    public void setTimeDuration(String timeDuration) {
        this.timeDuration = timeDuration;
    }

    public String getTimeCycle() {
        return timeCycle;
    }

    public void setTimeCycle(String timeCycle) {
        this.timeCycle = timeCycle;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getCalendarName() {
        return calendarName;
    }

    public void setCalendarName(String calendarName) {
        this.calendarName = calendarName;
    }
    // 深拷贝当前对象，确保修改副本不影响原始定义

    @Override
    public TimerEventDefinition clone() {
        TimerEventDefinition clone = new TimerEventDefinition();
        clone.setValues(this);
        return clone;
    }
    // 从另一个同类型对象复制所有属性值到当前对象

    public void setValues(TimerEventDefinition otherDefinition) {
        super.setValues(otherDefinition);
        setTimeDate(otherDefinition.getTimeDate());
        setTimeDuration(otherDefinition.getTimeDuration());
        setTimeCycle(otherDefinition.getTimeCycle());
        setEndDate(otherDefinition.getEndDate());
        setCalendarName(otherDefinition.getCalendarName());
    }
}
