// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupSettingsChangesIntegerValues implements Validable, CallbackEvent
{
    @SerializedName("new_value")
    private Integer newValue;
    @SerializedName("old_value")
    private Integer oldValue;
    
    public Integer getNewValue() {
        return this.newValue;
    }
    
    public GroupSettingsChangesIntegerValues setNewValue(final Integer newValue) {
        this.newValue = newValue;
        return this;
    }
    
    public Integer getOldValue() {
        return this.oldValue;
    }
    
    public GroupSettingsChangesIntegerValues setOldValue(final Integer oldValue) {
        this.oldValue = oldValue;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.newValue, this.oldValue);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupSettingsChangesIntegerValues groupSettingsChangesIntegerValues = (GroupSettingsChangesIntegerValues)o;
        return Objects.equals(this.oldValue, groupSettingsChangesIntegerValues.oldValue) && Objects.equals(this.newValue, groupSettingsChangesIntegerValues.newValue);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupSettingsChangesIntegerValues{");
        sb.append("oldValue=").append(this.oldValue);
        sb.append(", newValue=").append(this.newValue);
        sb.append('}');
        return sb.toString();
    }
}
