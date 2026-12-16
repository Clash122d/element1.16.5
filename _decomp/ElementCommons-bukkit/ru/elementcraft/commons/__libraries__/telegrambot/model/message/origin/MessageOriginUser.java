// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;

public class MessageOriginUser extends MessageOrigin
{
    public static final String MESSAGE_ORIGIN_TYPE = "user";
    private User sender_user;
    
    public MessageOriginUser() {
        super("user");
    }
    
    public User senderUser() {
        return this.sender_user;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageOriginUser that = (MessageOriginUser)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.date, that.date) && Objects.equals(this.sender_user, that.sender_user);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.date, this.sender_user);
    }
    
    @Override
    public String toString() {
        return "MessageOriginUser{type='" + this.type + "',date='" + this.date + "',sender_user='" + this.sender_user + "'" + '}';
    }
}
