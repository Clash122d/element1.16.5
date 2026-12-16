// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.MessageError;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteFullResponseItem implements Validable
{
    @SerializedName("conversation_message_id")
    private Integer conversationMessageId;
    @SerializedName("error")
    private MessageError error;
    @SerializedName("message_id")
    private Integer messageId;
    @SerializedName("peer_id")
    private Long peerId;
    @SerializedName("response")
    private BoolInt response;
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public DeleteFullResponseItem setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public MessageError getError() {
        return this.error;
    }
    
    public DeleteFullResponseItem setError(final MessageError error) {
        this.error = error;
        return this;
    }
    
    public Integer getMessageId() {
        return this.messageId;
    }
    
    public DeleteFullResponseItem setMessageId(final Integer messageId) {
        this.messageId = messageId;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public DeleteFullResponseItem setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    public boolean isResponse() {
        return this.response == BoolInt.YES;
    }
    
    public BoolInt getResponse() {
        return this.response;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.peerId, this.conversationMessageId, this.response, this.messageId, this.error);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DeleteFullResponseItem deleteFullResponseItem = (DeleteFullResponseItem)o;
        return Objects.equals(this.response, deleteFullResponseItem.response) && Objects.equals(this.messageId, deleteFullResponseItem.messageId) && Objects.equals(this.error, deleteFullResponseItem.error) && Objects.equals(this.conversationMessageId, deleteFullResponseItem.conversationMessageId) && Objects.equals(this.peerId, deleteFullResponseItem.peerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteFullResponseItem{");
        sb.append("response=").append(this.response);
        sb.append(", messageId=").append(this.messageId);
        sb.append(", error=").append(this.error);
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append(", peerId=").append(this.peerId);
        sb.append('}');
        return sb.toString();
    }
}
