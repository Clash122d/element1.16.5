// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin;

import java.util.Objects;

public class MessageOriginHiddenUser extends MessageOrigin
{
    public static final String MESSAGE_ORIGIN_TYPE = "hidden_user";
    private String sender_user_name;
    
    public MessageOriginHiddenUser() {
        super("hidden_user");
    }
    
    public String senderUserName() {
        return this.sender_user_name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageOriginHiddenUser that = (MessageOriginHiddenUser)o;
        return Objects.equals(this.type, that.type) && Objects.equals(this.date, that.date) && Objects.equals(this.sender_user_name, that.sender_user_name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.date, this.sender_user_name);
    }
    
    @Override
    public String toString() {
        return "MessageOriginHiddenUser{type='" + this.type + "',date='" + this.date + "',sender_user_name='" + this.sender_user_name + "'" + '}';
    }
}
