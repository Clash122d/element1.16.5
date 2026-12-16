// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OnlineInfo implements Validable
{
    @SerializedName("app_id")
    private Integer appId;
    @SerializedName("is_mobile")
    private Boolean isMobile;
    @SerializedName("is_online")
    private Boolean isOnline;
    @SerializedName("last_seen")
    private Integer lastSeen;
    @SerializedName("status")
    private OnlineInfoStatus status;
    @SerializedName("visible")
    @Required
    private Boolean visible;
    
    public Integer getAppId() {
        return this.appId;
    }
    
    public OnlineInfo setAppId(final Integer appId) {
        this.appId = appId;
        return this;
    }
    
    public Boolean getIsMobile() {
        return this.isMobile;
    }
    
    public OnlineInfo setIsMobile(final Boolean isMobile) {
        this.isMobile = isMobile;
        return this;
    }
    
    public Boolean getIsOnline() {
        return this.isOnline;
    }
    
    public OnlineInfo setIsOnline(final Boolean isOnline) {
        this.isOnline = isOnline;
        return this;
    }
    
    public Integer getLastSeen() {
        return this.lastSeen;
    }
    
    public OnlineInfo setLastSeen(final Integer lastSeen) {
        this.lastSeen = lastSeen;
        return this;
    }
    
    public OnlineInfoStatus getStatus() {
        return this.status;
    }
    
    public OnlineInfo setStatus(final OnlineInfoStatus status) {
        this.status = status;
        return this;
    }
    
    public Boolean getVisible() {
        return this.visible;
    }
    
    public OnlineInfo setVisible(final Boolean visible) {
        this.visible = visible;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.visible, this.lastSeen, this.appId, this.isOnline, this.isMobile, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OnlineInfo onlineInfo = (OnlineInfo)o;
        return Objects.equals(this.visible, onlineInfo.visible) && Objects.equals(this.isMobile, onlineInfo.isMobile) && Objects.equals(this.lastSeen, onlineInfo.lastSeen) && Objects.equals(this.isOnline, onlineInfo.isOnline) && Objects.equals(this.appId, onlineInfo.appId) && Objects.equals(this.status, onlineInfo.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OnlineInfo{");
        sb.append("visible=").append(this.visible);
        sb.append(", isMobile=").append(this.isMobile);
        sb.append(", lastSeen=").append(this.lastSeen);
        sb.append(", isOnline=").append(this.isOnline);
        sb.append(", appId=").append(this.appId);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
