// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Forward implements Validable
{
    @SerializedName("cmids")
    private List<Integer> cmids;
    @SerializedName("conversation_message_ids")
    private List<Integer> conversationMessageIds;
    @SerializedName("is_reply")
    private Boolean isReply;
    @SerializedName("message_ids")
    private List<Integer> messageIds;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("peer_id")
    private Long peerId;
    
    public List<Integer> getCmids() {
        return this.cmids;
    }
    
    public Forward setCmids(final List<Integer> cmids) {
        this.cmids = cmids;
        return this;
    }
    
    public List<Integer> getConversationMessageIds() {
        return this.conversationMessageIds;
    }
    
    public Forward setConversationMessageIds(final List<Integer> conversationMessageIds) {
        this.conversationMessageIds = conversationMessageIds;
        return this;
    }
    
    public Boolean getIsReply() {
        return this.isReply;
    }
    
    public Forward setIsReply(final Boolean isReply) {
        this.isReply = isReply;
        return this;
    }
    
    public List<Integer> getMessageIds() {
        return this.messageIds;
    }
    
    public Forward setMessageIds(final List<Integer> messageIds) {
        this.messageIds = messageIds;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Forward setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public Forward setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.peerId, this.cmids, this.messageIds, this.conversationMessageIds, this.ownerId, this.isReply);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Forward forward = (Forward)o;
        return Objects.equals(this.conversationMessageIds, forward.conversationMessageIds) && Objects.equals(this.ownerId, forward.ownerId) && Objects.equals(this.cmids, forward.cmids) && Objects.equals(this.messageIds, forward.messageIds) && Objects.equals(this.isReply, forward.isReply) && Objects.equals(this.peerId, forward.peerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Forward{");
        sb.append("conversationMessageIds=").append(this.conversationMessageIds);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", cmids=").append(this.cmids);
        sb.append(", messageIds=").append(this.messageIds);
        sb.append(", isReply=").append(this.isReply);
        sb.append(", peerId=").append(this.peerId);
        sb.append('}');
        return sb.toString();
    }
}
