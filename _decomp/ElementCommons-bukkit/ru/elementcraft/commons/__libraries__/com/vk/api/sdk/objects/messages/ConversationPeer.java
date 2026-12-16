// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ConversationPeer implements Validable
{
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("local_id")
    private Integer localId;
    @SerializedName("type")
    @Required
    private ConversationPeerType type;
    
    public Long getId() {
        return this.id;
    }
    
    public ConversationPeer setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Integer getLocalId() {
        return this.localId;
    }
    
    public ConversationPeer setLocalId(final Integer localId) {
        this.localId = localId;
        return this;
    }
    
    public ConversationPeerType getType() {
        return this.type;
    }
    
    public ConversationPeer setType(final ConversationPeerType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.type, this.localId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConversationPeer conversationPeer = (ConversationPeer)o;
        return Objects.equals(this.localId, conversationPeer.localId) && Objects.equals(this.id, conversationPeer.id) && Objects.equals(this.type, conversationPeer.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ConversationPeer{");
        sb.append("localId=").append(this.localId);
        sb.append(", id=").append(this.id);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
