// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ConversationWithMessage implements Validable
{
    @SerializedName("conversation")
    @Required
    private Conversation conversation;
    @SerializedName("last_message")
    private Message lastMessage;
    
    public Conversation getConversation() {
        return this.conversation;
    }
    
    public ConversationWithMessage setConversation(final Conversation conversation) {
        this.conversation = conversation;
        return this;
    }
    
    public Message getLastMessage() {
        return this.lastMessage;
    }
    
    public ConversationWithMessage setLastMessage(final Message lastMessage) {
        this.lastMessage = lastMessage;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastMessage, this.conversation);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConversationWithMessage conversationWithMessage = (ConversationWithMessage)o;
        return Objects.equals(this.lastMessage, conversationWithMessage.lastMessage) && Objects.equals(this.conversation, conversationWithMessage.conversation);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ConversationWithMessage{");
        sb.append("lastMessage=").append(this.lastMessage);
        sb.append(", conversation=").append(this.conversation);
        sb.append('}');
        return sb.toString();
    }
}
