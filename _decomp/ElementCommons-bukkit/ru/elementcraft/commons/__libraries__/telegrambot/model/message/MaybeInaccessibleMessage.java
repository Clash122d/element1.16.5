// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;

public class MaybeInaccessibleMessage
{
    protected Chat chat;
    protected Integer message_id;
    protected Integer date;
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer messageId() {
        return this.message_id;
    }
    
    public Integer date() {
        return this.date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MaybeInaccessibleMessage that = (MaybeInaccessibleMessage)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.message_id, that.message_id) && Objects.equals(this.date, that.date);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.message_id);
    }
    
    @Override
    public String toString() {
        return "MaybeInaccessibleMessage{chat=" + this.chat + ", message_id=" + this.message_id + ", date=" + this.date + '}';
    }
}
