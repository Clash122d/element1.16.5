// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.messages;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.Events;

public class CallbackMessage
{
    @SerializedName("type")
    private Events type;
    @SerializedName("group_id")
    private Integer groupId;
    @SerializedName("object")
    private JsonObject object;
    @SerializedName("secret")
    private String secret;
    
    public Events getType() {
        return this.type;
    }
    
    public Integer getGroupId() {
        return this.groupId;
    }
    
    public JsonObject getObject() {
        return this.object;
    }
    
    public String getSecret() {
        return this.secret;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CallbackMessage that = (CallbackMessage)o;
        return this.type == that.type && Objects.equals(this.groupId, that.groupId) && Objects.equals(this.object, that.object) && Objects.equals(this.secret, that.secret);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.groupId, this.object);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("CallbackMessage{");
        sb.append("type=").append(this.type);
        sb.append(", groupId=").append(this.groupId);
        sb.append(", object=").append(this.object);
        sb.append(", secret='").append(this.secret).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
