// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.MessageError;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SendUserIdsResponseItem implements Validable
{
    @SerializedName("conversation_message_id")
    @Required
    private Integer conversationMessageId;
    @SerializedName("error")
    private MessageError error;
    @SerializedName("message_id")
    @Required
    private Integer messageId;
    @SerializedName("peer_id")
    @Required
    private Long peerId;
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public SendUserIdsResponseItem setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public MessageError getError() {
        return this.error;
    }
    
    public SendUserIdsResponseItem setError(final MessageError error) {
        this.error = error;
        return this;
    }
    
    public Integer getMessageId() {
        return this.messageId;
    }
    
    public SendUserIdsResponseItem setMessageId(final Integer messageId) {
        this.messageId = messageId;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public SendUserIdsResponseItem setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.peerId, this.conversationMessageId, this.messageId, this.error);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SendUserIdsResponseItem sendUserIdsResponseItem = (SendUserIdsResponseItem)o;
        return Objects.equals(this.messageId, sendUserIdsResponseItem.messageId) && Objects.equals(this.error, sendUserIdsResponseItem.error) && Objects.equals(this.conversationMessageId, sendUserIdsResponseItem.conversationMessageId) && Objects.equals(this.peerId, sendUserIdsResponseItem.peerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SendUserIdsResponseItem{");
        sb.append("messageId=").append(this.messageId);
        sb.append(", error=").append(this.error);
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append(", peerId=").append(this.peerId);
        sb.append('}');
        return sb.toString();
    }
}
