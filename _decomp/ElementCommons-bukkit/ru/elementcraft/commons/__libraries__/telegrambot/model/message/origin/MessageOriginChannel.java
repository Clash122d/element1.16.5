// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class MessageOriginChannel extends MessageOrigin
{
    public static final String MESSAGE_ORIGIN_TYPE = "channel";
    private Chat chat;
    private Integer message_id;
    private String author_signature;
    
    public MessageOriginChannel() {
        super("channel");
    }
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer messageId() {
        return this.message_id;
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
        final MessageOriginChannel that = (MessageOriginChannel)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.date, that.date) && Objects.equals(this.chat, that.chat) && Objects.equals(this.message_id, that.message_id) && Objects.equals(this.author_signature, that.author_signature);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.date, this.chat, this.message_id, this.author_signature);
    }
    
    @Override
    public String toString() {
        return "MessageOriginChannel{type='" + this.type + "',date='" + this.date + "',chat='" + this.chat + "',message_id='" + this.message_id + "',author_signature='" + this.author_signature + "'" + '}';
    }
}
