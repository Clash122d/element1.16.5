// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupSettingsChangesStringValues implements Validable, CallbackEvent
{
    @SerializedName("new_value")
    private String newValue;
    @SerializedName("old_value")
    private String oldValue;
    
    public String getNewValue() {
        return this.newValue;
    }
    
    public GroupSettingsChangesStringValues setNewValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }
    
    public String getOldValue() {
        return this.oldValue;
    }
    
    public GroupSettingsChangesStringValues setOldValue(final String oldValue) {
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
        final GroupSettingsChangesStringValues groupSettingsChangesStringValues = (GroupSettingsChangesStringValues)o;
        return Objects.equals(this.oldValue, groupSettingsChangesStringValues.oldValue) && Objects.equals(this.newValue, groupSettingsChangesStringValues.newValue);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupSettingsChangesStringValues{");
        sb.append("oldValue='").append(this.oldValue).append("'");
        sb.append(", newValue='").append(this.newValue).append("'");
        sb.append('}');
        return sb.toString();
    }
}
