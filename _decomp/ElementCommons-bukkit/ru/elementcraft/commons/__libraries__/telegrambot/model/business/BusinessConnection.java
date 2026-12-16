// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;

public class BusinessConnection
{
    private String id;
    private User user;
    private Long user_chat_id;
    private Integer date;
    private Boolean can_reply;
    private Boolean is_enabled;
    
    public String id() {
        return this.id;
    }
    
    public User user() {
        return this.user;
    }
    
    public Long userChatId() {
        return this.user_chat_id;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public Boolean canReply() {
        return this.can_reply;
    }
    
    public Boolean isEnabled() {
        return this.is_enabled;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessConnection that = (BusinessConnection)o;
        return Objects.equals(this.id, that.id) && Objects.equals(this.user, that.user) && Objects.equals(this.user_chat_id, that.user_chat_id) && Objects.equals(this.date, that.date) && Objects.equals(this.can_reply, that.can_reply) && Objects.equals(this.is_enabled, that.is_enabled);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.user, this.user_chat_id, this.date, this.can_reply, this.is_enabled);
    }
    
    @Override
    public String toString() {
        return "BusinessConnection{id='" + this.id + '\'' + ", user=" + this.user + ", user_chat_id=" + this.user_chat_id + ", date=" + this.date + ", can_reply=" + this.can_reply + ", is_enabled=" + this.is_enabled + '}';
    }
}
