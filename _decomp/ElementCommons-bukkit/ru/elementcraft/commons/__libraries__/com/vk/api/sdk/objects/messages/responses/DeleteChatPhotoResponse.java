// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Chat;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteChatPhotoResponse implements Validable
{
    @SerializedName("chat")
    private Chat chat;
    @SerializedName("message_id")
    private Integer messageId;
    
    public Chat getChat() {
        return this.chat;
    }
    
    public DeleteChatPhotoResponse setChat(final Chat chat) {
        this.chat = chat;
        return this;
    }
    
    public Integer getMessageId() {
        return this.messageId;
    }
    
    public DeleteChatPhotoResponse setMessageId(final Integer messageId) {
        this.messageId = messageId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.messageId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DeleteChatPhotoResponse deleteChatPhotoResponse = (DeleteChatPhotoResponse)o;
        return Objects.equals(this.chat, deleteChatPhotoResponse.chat) && Objects.equals(this.messageId, deleteChatPhotoResponse.messageId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteChatPhotoResponse{");
        sb.append("chat=").append(this.chat);
        sb.append(", messageId=").append(this.messageId);
        sb.append('}');
        return sb.toString();
    }
}
