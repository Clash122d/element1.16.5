// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatAdministratorRights implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Boolean is_anonymous;
    private Boolean can_manage_chat;
    private Boolean can_delete_messages;
    private Boolean can_manage_video_chats;
    private Boolean can_restrict_members;
    private Boolean can_promote_members;
    private Boolean can_change_info;
    private Boolean can_invite_users;
    private Boolean can_post_messages;
    private Boolean can_edit_messages;
    private Boolean can_pin_messages;
    private Boolean can_post_stories;
    private Boolean can_edit_stories;
    private Boolean can_delete_stories;
    private Boolean can_manage_topics;
    
    public Boolean isAnonymous() {
        return this.is_anonymous != null && this.is_anonymous;
    }
    
    public Boolean canManageChat() {
        return this.can_manage_chat != null && this.can_manage_chat;
    }
    
    public Boolean canDeleteMessages() {
        return this.can_delete_messages != null && this.can_delete_messages;
    }
    
    public Boolean canManageVideoChats() {
        return this.can_manage_video_chats != null && this.can_manage_video_chats;
    }
    
    public Boolean canRestrictMembers() {
        return this.can_restrict_members != null && this.can_restrict_members;
    }
    
    public Boolean canPromoteMembers() {
        return this.can_promote_members != null && this.can_promote_members;
    }
    
    public Boolean canChangeInfo() {
        return this.can_change_info != null && this.can_change_info;
    }
    
    public Boolean canInviteUsers() {
        return this.can_invite_users != null && this.can_invite_users;
    }
    
    public Boolean canPostMessages() {
        return this.can_post_messages != null && this.can_post_messages;
    }
    
    public Boolean canEditMessages() {
        return this.can_edit_messages != null && this.can_edit_messages;
    }
    
    public Boolean canPinMessages() {
        return this.can_pin_messages != null && this.can_pin_messages;
    }
    
    public Boolean canPostStories() {
        return this.can_post_stories != null && this.can_post_stories;
    }
    
    public Boolean canEditStories() {
        return this.can_edit_stories != null && this.can_edit_stories;
    }
    
    public Boolean canDeleteStories() {
        return this.can_delete_stories != null && this.can_delete_stories;
    }
    
    public Boolean canManageTopics() {
        return this.can_manage_topics != null && this.can_manage_topics;
    }
    
    public ChatAdministratorRights canManageChat(final boolean canManageChat) {
        this.can_manage_chat = canManageChat;
        return this;
    }
    
    public ChatAdministratorRights canDeleteMessages(final boolean canDeleteMessages) {
        this.can_delete_messages = canDeleteMessages;
        return this;
    }
    
    public ChatAdministratorRights canManageVideoChats(final boolean canManageVideoChats) {
        this.can_manage_video_chats = canManageVideoChats;
        return this;
    }
    
    public ChatAdministratorRights canRestrictMembers(final boolean canRestrictMembers) {
        this.can_restrict_members = canRestrictMembers;
        return this;
    }
    
    public ChatAdministratorRights canPromoteMembers(final boolean canPromoteMembers) {
        this.can_promote_members = canPromoteMembers;
        return this;
    }
    
    public ChatAdministratorRights canChangeInfo(final boolean canChangeInfo) {
        this.can_change_info = canChangeInfo;
        return this;
    }
    
    public ChatAdministratorRights canInviteUsers(final boolean canInviteUsers) {
        this.can_invite_users = canInviteUsers;
        return this;
    }
    
    public ChatAdministratorRights canPostMessages(final boolean canPostMessages) {
        this.can_post_messages = canPostMessages;
        return this;
    }
    
    public ChatAdministratorRights canEditMessages(final boolean canEditMessages) {
        this.can_edit_messages = canEditMessages;
        return this;
    }
    
    public ChatAdministratorRights canPinMessages(final boolean canPinMessages) {
        this.can_pin_messages = canPinMessages;
        return this;
    }
    
    public ChatAdministratorRights canPostStories(final boolean canPostStories) {
        this.can_post_stories = canPostStories;
        return this;
    }
    
    public ChatAdministratorRights canEditStories(final boolean canEditStories) {
        this.can_edit_stories = canEditStories;
        return this;
    }
    
    public ChatAdministratorRights canDeleteStories(final boolean canDeleteStories) {
        this.can_delete_stories = canDeleteStories;
        return this;
    }
    
    public ChatAdministratorRights canManageTopics(final boolean canManageTopics) {
        this.can_manage_topics = canManageTopics;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatAdministratorRights that = (ChatAdministratorRights)o;
        return Objects.equals(this.is_anonymous, that.is_anonymous) && Objects.equals(this.can_manage_chat, that.can_manage_chat) && Objects.equals(this.can_delete_messages, that.can_delete_messages) && Objects.equals(this.can_manage_video_chats, that.can_manage_video_chats) && Objects.equals(this.can_restrict_members, that.can_restrict_members) && Objects.equals(this.can_promote_members, that.can_promote_members) && Objects.equals(this.can_change_info, that.can_change_info) && Objects.equals(this.can_invite_users, that.can_invite_users) && Objects.equals(this.can_post_messages, that.can_post_messages) && Objects.equals(this.can_edit_messages, that.can_edit_messages) && Objects.equals(this.can_pin_messages, that.can_pin_messages) && Objects.equals(this.can_post_stories, that.can_post_stories) && Objects.equals(this.can_edit_stories, that.can_edit_stories) && Objects.equals(this.can_delete_stories, that.can_delete_stories) && Objects.equals(this.can_manage_topics, that.can_manage_topics);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.is_anonymous, this.can_manage_chat, this.can_delete_messages, this.can_manage_video_chats, this.can_restrict_members, this.can_promote_members, this.can_change_info, this.can_invite_users, this.can_post_messages, this.can_edit_messages, this.can_pin_messages, this.can_post_stories, this.can_edit_stories, this.can_delete_stories, this.can_manage_topics);
    }
    
    @Override
    public String toString() {
        return "ChatAdministratorRights{is_anonymous=" + this.is_anonymous + ", can_manage_chat=" + this.can_manage_chat + ", can_delete_messages='" + this.can_delete_messages + '\'' + ", can_manage_video_chats=" + this.can_manage_video_chats + ", can_restrict_members=" + this.can_restrict_members + ", can_promote_members=" + this.can_promote_members + ", can_change_info=" + this.can_change_info + ", can_invite_users=" + this.can_invite_users + ", can_post_messages=" + this.can_post_messages + ", can_edit_messages=" + this.can_edit_messages + ", can_pin_messages=" + this.can_pin_messages + ", can_post_stories=" + this.can_post_stories + ", can_edit_stories=" + this.can_edit_stories + ", can_delete_stories=" + this.can_delete_stories + ", can_manage_topics=" + this.can_manage_topics + '}';
    }
}
