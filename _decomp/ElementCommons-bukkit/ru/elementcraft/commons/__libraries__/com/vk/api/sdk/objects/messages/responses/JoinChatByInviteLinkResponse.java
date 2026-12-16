// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class JoinChatByInviteLinkResponse implements Validable
{
    @SerializedName("chat_id")
    private Integer chatId;
    
    public Integer getChatId() {
        return this.chatId;
    }
    
    public JoinChatByInviteLinkResponse setChatId(final Integer chatId) {
        this.chatId = chatId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chatId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final JoinChatByInviteLinkResponse joinChatByInviteLinkResponse = (JoinChatByInviteLinkResponse)o;
        return Objects.equals(this.chatId, joinChatByInviteLinkResponse.chatId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("JoinChatByInviteLinkResponse{");
        sb.append("chatId=").append(this.chatId);
        sb.append('}');
        return sb.toString();
    }
}
