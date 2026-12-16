// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupChangeSettings implements Validable, CallbackEvent
{
    @SerializedName("changes")
    private GroupSettingsChanges changes;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public GroupSettingsChanges getChanges() {
        return this.changes;
    }
    
    public GroupChangeSettings setChanges(final GroupSettingsChanges changes) {
        this.changes = changes;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GroupChangeSettings setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.changes, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupChangeSettings groupChangeSettings = (GroupChangeSettings)o;
        return Objects.equals(this.userId, groupChangeSettings.userId) && Objects.equals(this.changes, groupChangeSettings.changes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupChangeSettings{");
        sb.append("userId=").append(this.userId);
        sb.append(", changes=").append(this.changes);
        sb.append('}');
        return sb.toString();
    }
}
