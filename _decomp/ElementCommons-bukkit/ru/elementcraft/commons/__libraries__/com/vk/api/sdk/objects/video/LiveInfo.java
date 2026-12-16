// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LiveInfo implements Validable
{
    @SerializedName("enabled")
    @Required
    private BoolInt enabled;
    @SerializedName("is_notifications_blocked")
    private BoolInt isNotificationsBlocked;
    
    public boolean isEnabled() {
        return this.enabled == BoolInt.YES;
    }
    
    public BoolInt getEnabled() {
        return this.enabled;
    }
    
    public boolean isNotificationsBlocked() {
        return this.isNotificationsBlocked == BoolInt.YES;
    }
    
    public BoolInt getIsNotificationsBlocked() {
        return this.isNotificationsBlocked;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isNotificationsBlocked, this.enabled);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LiveInfo liveInfo = (LiveInfo)o;
        return Objects.equals(this.isNotificationsBlocked, liveInfo.isNotificationsBlocked) && Objects.equals(this.enabled, liveInfo.enabled);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LiveInfo{");
        sb.append("isNotificationsBlocked=").append(this.isNotificationsBlocked);
        sb.append(", enabled=").append(this.enabled);
        sb.append('}');
        return sb.toString();
    }
}
