// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatMemberUpdated implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Chat chat;
    private User from;
    private Integer date;
    private ChatMember old_chat_member;
    private ChatMember new_chat_member;
    private ChatInviteLink invite_link;
    private Boolean via_chat_folder_invite_link;
    private Boolean via_join_request;
    
    public Chat chat() {
        return this.chat;
    }
    
    public User from() {
        return this.from;
    }
    
    public Integer date() {
        return this.date;
    }
    
    public ChatMember oldChatMember() {
        return this.old_chat_member;
    }
    
    public ChatMember newChatMember() {
        return this.new_chat_member;
    }
    
    public ChatInviteLink inviteLink() {
        return this.invite_link;
    }
    
    public Boolean viaChatFolderInviteLink() {
        return this.via_chat_folder_invite_link;
    }
    
    public Boolean viaJoinRequest() {
        return this.via_join_request;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatMemberUpdated that = (ChatMemberUpdated)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.from, that.from) && Objects.equals(this.date, that.date) && Objects.equals(this.old_chat_member, that.old_chat_member) && Objects.equals(this.new_chat_member, that.new_chat_member) && Objects.equals(this.invite_link, that.invite_link) && Objects.equals(this.via_chat_folder_invite_link, that.via_chat_folder_invite_link) && Objects.equals(this.via_join_request, that.via_join_request);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.from, this.date, this.old_chat_member, this.new_chat_member, this.invite_link, this.via_chat_folder_invite_link, this.via_join_request);
    }
    
    @Override
    public String toString() {
        return "ChatMemberUpdated{chat=" + this.chat + ", from=" + this.from + ", date=" + this.date + ", old_chat_member=" + this.old_chat_member + ", new_chat_member=" + this.new_chat_member + ", invite_link=" + this.invite_link + ", via_chat_folder_invite_link=" + this.via_chat_folder_invite_link + ", via_join_request=" + this.via_join_request + '}';
    }
}
