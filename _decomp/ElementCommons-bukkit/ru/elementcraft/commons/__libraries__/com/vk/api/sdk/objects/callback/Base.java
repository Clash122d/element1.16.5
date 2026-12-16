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

public class Base implements Validable, CallbackEvent
{
    @SerializedName("event_id")
    @Required
    private String eventId;
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("secret")
    private String secret;
    @SerializedName("type")
    @Required
    private Type type;
    @SerializedName("v")
    @Required
    private String v;
    
    public String getEventId() {
        return this.eventId;
    }
    
    public Base setEventId(final String eventId) {
        this.eventId = eventId;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public Base setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public String getSecret() {
        return this.secret;
    }
    
    public Base setSecret(final String secret) {
        this.secret = secret;
        return this;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public Base setType(final Type type) {
        this.type = type;
        return this;
    }
    
    public String getV() {
        return this.v;
    }
    
    public Base setV(final String v) {
        this.v = v;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.eventId, this.v, this.groupId, this.secret, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Base base = (Base)o;
        return Objects.equals(this.eventId, base.eventId) && Objects.equals(this.groupId, base.groupId) && Objects.equals(this.v, base.v) && Objects.equals(this.secret, base.secret) && Objects.equals(this.type, base.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Base{");
        sb.append("eventId='").append(this.eventId).append("'");
        sb.append(", groupId=").append(this.groupId);
        sb.append(", v='").append(this.v).append("'");
        sb.append(", secret='").append(this.secret).append("'");
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
