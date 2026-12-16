// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateChatWithPeerIdsResponse implements Validable
{
    @SerializedName("chat_id")
    private Integer chatId;
    @SerializedName("peer_ids")
    private List<Long> peerIds;
    
    public Integer getChatId() {
        return this.chatId;
    }
    
    public CreateChatWithPeerIdsResponse setChatId(final Integer chatId) {
        this.chatId = chatId;
        return this;
    }
    
    public List<Long> getPeerIds() {
        return this.peerIds;
    }
    
    public CreateChatWithPeerIdsResponse setPeerIds(final List<Long> peerIds) {
        this.peerIds = peerIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.peerIds, this.chatId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateChatWithPeerIdsResponse createChatWithPeerIdsResponse = (CreateChatWithPeerIdsResponse)o;
        return Objects.equals(this.peerIds, createChatWithPeerIdsResponse.peerIds) && Objects.equals(this.chatId, createChatWithPeerIdsResponse.chatId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateChatWithPeerIdsResponse{");
        sb.append("peerIds=").append(this.peerIds);
        sb.append(", chatId=").append(this.chatId);
        sb.append('}');
        return sb.toString();
    }
}
