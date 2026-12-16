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

public class MessageAllowObject implements Validable, CallbackEvent
{
    @SerializedName("key")
    @Required
    private String key;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public String getKey() {
        return this.key;
    }
    
    public MessageAllowObject setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public MessageAllowObject setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageAllowObject messageAllowObject = (MessageAllowObject)o;
        return Objects.equals(this.userId, messageAllowObject.userId) && Objects.equals(this.key, messageAllowObject.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageAllowObject{");
        sb.append("userId=").append(this.userId);
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
