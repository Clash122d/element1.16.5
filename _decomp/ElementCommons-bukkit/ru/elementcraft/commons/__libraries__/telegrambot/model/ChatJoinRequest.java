// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatJoinRequest implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Chat chat;
    private User from;
    private Long user_chat_id;
    private Integer date;
    private String bio;
    private ChatInviteLink invite_link;
    
    public Chat chat() {
        return this.chat;
    }
    
    public User from() {
        return this.from;
    }
    
    public Long userChatId() {
        return this.user_chat_id;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public String bio() {
        return this.bio;
    }
    
    public ChatInviteLink inviteLink() {
        return this.invite_link;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatJoinRequest that = (ChatJoinRequest)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.from, that.from) && Objects.equals(this.user_chat_id, that.user_chat_id) && Objects.equals(this.date, that.date) && Objects.equals(this.bio, that.bio) && Objects.equals(this.invite_link, that.invite_link);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.from, this.user_chat_id, this.date, this.bio, this.invite_link);
    }
    
    @Override
    public String toString() {
        return "ChatJoinRequest{chat=" + this.chat + ", from=" + this.from + ", user_chat_id=" + this.user_chat_id + ", date=" + this.date + ", bio=" + this.bio + ", invite_link=" + this.invite_link + '}';
    }
}
