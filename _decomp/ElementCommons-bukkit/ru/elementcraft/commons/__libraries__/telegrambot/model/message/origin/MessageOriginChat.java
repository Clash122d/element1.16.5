// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class MessageOriginChat extends MessageOrigin
{
    public static final String MESSAGE_ORIGIN_TYPE = "chat";
    private Chat sender_chat;
    private String author_signature;
    
    public MessageOriginChat() {
        super("chat");
    }
    
    public Chat senderChat() {
        return this.sender_chat;
    }
    
    public String authorSignature() {
        return this.author_signature;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageOriginChat that = (MessageOriginChat)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.date, that.date) && Objects.equals(this.sender_chat, that.sender_chat) && Objects.equals(this.author_signature, that.author_signature);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.date, this.sender_chat, this.author_signature);
    }
    
    @Override
    public String toString() {
        return "MessageOriginChat{type='" + this.type + "',date='" + this.date + "',sender_chat='" + this.sender_chat + "',author_signature='" + this.author_signature + "'" + '}';
    }
}
