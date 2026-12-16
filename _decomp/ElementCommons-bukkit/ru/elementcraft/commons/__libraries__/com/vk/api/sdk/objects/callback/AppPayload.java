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

public class AppPayload implements Validable, CallbackEvent
{
    @SerializedName("app_id")
    @Required
    private Long appId;
    @SerializedName("payload")
    @Required
    private String payload;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getAppId() {
        return this.appId;
    }
    
    public AppPayload setAppId(final Long appId) {
        this.appId = appId;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public AppPayload setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public AppPayload setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.appId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AppPayload appPayload = (AppPayload)o;
        return Objects.equals(this.payload, appPayload.payload) && Objects.equals(this.userId, appPayload.userId) && Objects.equals(this.appId, appPayload.appId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AppPayload{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", userId=").append(this.userId);
        sb.append(", appId=").append(this.appId);
        sb.append('}');
        return sb.toString();
    }
}
