// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ConversationCanWrite implements Validable
{
    @SerializedName("allowed")
    @Required
    private Boolean allowed;
    @SerializedName("reason")
    private Integer reason;
    @SerializedName("until")
    private Integer until;
    
    public Boolean getAllowed() {
        return this.allowed;
    }
    
    public ConversationCanWrite setAllowed(final Boolean allowed) {
        this.allowed = allowed;
        return this;
    }
    
    public Integer getReason() {
        return this.reason;
    }
    
    public ConversationCanWrite setReason(final Integer reason) {
        this.reason = reason;
        return this;
    }
    
    public Integer getUntil() {
        return this.until;
    }
    
    public ConversationCanWrite setUntil(final Integer until) {
        this.until = until;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reason, this.allowed, this.until);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConversationCanWrite conversationCanWrite = (ConversationCanWrite)o;
        return Objects.equals(this.reason, conversationCanWrite.reason) && Objects.equals(this.allowed, conversationCanWrite.allowed) && Objects.equals(this.until, conversationCanWrite.until);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ConversationCanWrite{");
        sb.append("reason=").append(this.reason);
        sb.append(", allowed=").append(this.allowed);
        sb.append(", until=").append(this.until);
        sb.append('}');
        return sb.toString();
    }
}
