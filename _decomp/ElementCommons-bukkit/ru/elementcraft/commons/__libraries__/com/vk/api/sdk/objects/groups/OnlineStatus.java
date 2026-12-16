// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OnlineStatus implements Validable
{
    @SerializedName("minutes")
    private Integer minutes;
    @SerializedName("status")
    @Required
    private OnlineStatusType status;
    
    public Integer getMinutes() {
        return this.minutes;
    }
    
    public OnlineStatus setMinutes(final Integer minutes) {
        this.minutes = minutes;
        return this;
    }
    
    public OnlineStatusType getStatus() {
        return this.status;
    }
    
    public OnlineStatus setStatus(final OnlineStatusType status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.minutes, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OnlineStatus onlineStatus = (OnlineStatus)o;
        return Objects.equals(this.minutes, onlineStatus.minutes) && Objects.equals(this.status, onlineStatus.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OnlineStatus{");
        sb.append("minutes=").append(this.minutes);
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
