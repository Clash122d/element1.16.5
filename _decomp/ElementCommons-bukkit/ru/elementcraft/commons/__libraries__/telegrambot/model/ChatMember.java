// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatMember implements Serializable
{
    private static final long serialVersionUID = 0L;
    private User user;
    private Status status;
    private String custom_title;
    private Boolean is_anonymous;
    private Integer until_date;
    private Boolean can_be_edited;
    private Boolean can_manage_chat;
    private Boolean can_post_messages;
    private Boolean can_edit_messages;
    private Boolean can_delete_messages;
    private Boolean can_manage_video_chats;
    private Boolean can_restrict_members;
    private Boolean can_promote_members;
    private Boolean can_change_info;
    private Boolean can_invite_users;
    private Boolean can_pin_messages;
    private Boolean can_post_stories;
    private Boolean can_edit_stories;
    private Boolean can_delete_stories;
    private Boolean can_manage_topics;
    private Boolean is_member;
    private Boolean can_send_messages;
    private Boolean can_send_audios;
    private Boolean can_send_documents;
    private Boolean can_send_photos;
    private Boolean can_send_videos;
    private Boolean can_send_video_notes;
    private Boolean can_send_voice_notes;
    private Boolean can_send_polls;
    private Boolean can_send_other_messages;
    private Boolean can_add_web_page_previews;
    
    public User user() {
        return this.user;
    }
    
    public Status status() {
        return this.status;
    }
    
    public String customTitle() {
        return this.custom_title;
    }
    
    public Boolean isAnonymous() {
        return this.is_anonymous != null && this.is_anonymous;
    }
    
    public Integer untilDate() {
        return this.until_date;
    }
    
    public Boolean canBeEdited() {
        return this.can_be_edited != null && this.can_be_edited;
    }
    
    public Boolean canManageChat() {
        return this.can_manage_chat != null && this.can_manage_chat;
    }
    
    public Boolean canPostMessages() {
        return this.can_post_messages != null && this.can_post_messages;
    }
    
    public Boolean canEditMessages() {
        return this.can_edit_messages != null && this.can_edit_messages;
    }
    
    public Boolean canDeleteMessages() {
        return this.can_delete_messages != null && this.can_delete_messages;
    }
    
    @Deprecated
    public Boolean canManageVoiceChats() {
        return this.canManageVideoChats();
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
    
    public Boolean isMember() {
        return this.is_member != null && this.is_member;
    }
    
    public Boolean canSendMessages() {
        return this.can_send_messages != null && this.can_send_messages;
    }
    
    public Boolean canSendAudios() {
        return this.can_send_audios != null && this.can_send_audios;
    }
    
    public Boolean canSendDocuments() {
        return this.can_send_documents != null && this.can_send_documents;
    }
    
    public Boolean canSendPhotos() {
        return this.can_send_photos != null && this.can_send_photos;
    }
    
    public Boolean canSendVideos() {
        return this.can_send_videos != null && this.can_send_videos;
    }
    
    public Boolean canSendVideoNotes() {
        return this.can_send_video_notes != null && this.can_send_video_notes;
    }
    
    public Boolean canSendVoiceNotes() {
        return this.can_send_voice_notes != null && this.can_send_voice_notes;
    }
    
    public Boolean canSendPolls() {
        return this.can_send_polls != null && this.can_send_polls;
    }
    
    public Boolean canSendOtherMessages() {
        return this.can_send_other_messages != null && this.can_send_other_messages;
    }
    
    public Boolean canAddWebPagePreviews() {
        return this.can_add_web_page_previews != null && this.can_add_web_page_previews;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatMember that = (ChatMember)o;
        return Objects.equals(this.user, that.user) && this.status == that.status && Objects.equals(this.custom_title, that.custom_title) && Objects.equals(this.is_anonymous, that.is_anonymous) && Objects.equals(this.until_date, that.until_date) && Objects.equals(this.can_be_edited, that.can_be_edited) && Objects.equals(this.can_manage_chat, that.can_manage_chat) && Objects.equals(this.can_post_messages, that.can_post_messages) && Objects.equals(this.can_edit_messages, that.can_edit_messages) && Objects.equals(this.can_delete_messages, that.can_delete_messages) && Objects.equals(this.can_manage_video_chats, that.can_manage_video_chats) && Objects.equals(this.can_restrict_members, that.can_restrict_members) && Objects.equals(this.can_promote_members, that.can_promote_members) && Objects.equals(this.can_change_info, that.can_change_info) && Objects.equals(this.can_invite_users, that.can_invite_users) && Objects.equals(this.can_pin_messages, that.can_pin_messages) && Objects.equals(this.can_post_stories, that.can_post_stories) && Objects.equals(this.can_edit_stories, that.can_edit_stories) && Objects.equals(this.can_delete_stories, that.can_delete_stories) && Objects.equals(this.can_manage_topics, that.can_manage_topics) && Objects.equals(this.is_member, that.is_member) && Objects.equals(this.can_send_messages, that.can_send_messages) && Objects.equals(this.can_send_audios, that.can_send_audios) && Objects.equals(this.can_send_documents, that.can_send_documents) && Objects.equals(this.can_send_photos, that.can_send_photos) && Objects.equals(this.can_send_videos, that.can_send_videos) && Objects.equals(this.can_send_video_notes, that.can_send_video_notes) && Objects.equals(this.can_send_voice_notes, that.can_send_voice_notes) && Objects.equals(this.can_send_polls, that.can_send_polls) && Objects.equals(this.can_send_other_messages, that.can_send_other_messages) && Objects.equals(this.can_add_web_page_previews, that.can_add_web_page_previews);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.user, this.status, this.custom_title, this.is_anonymous, this.until_date, this.can_be_edited, this.can_manage_chat, this.can_post_messages, this.can_edit_messages, this.can_delete_messages, this.can_manage_video_chats, this.can_restrict_members, this.can_promote_members, this.can_change_info, this.can_invite_users, this.can_pin_messages, this.can_post_stories, this.can_edit_stories, this.can_delete_stories, this.can_manage_topics, this.is_member, this.can_send_messages, this.can_send_audios, this.can_send_documents, this.can_send_photos, this.can_send_videos, this.can_send_video_notes, this.can_send_voice_notes, this.can_send_polls, this.can_send_other_messages, this.can_add_web_page_previews);
    }
    
    @Override
    public String toString() {
        return "ChatMember{user=" + this.user + ", status=" + this.status + ", custom_title='" + this.custom_title + '\'' + ", is_anonymous=" + this.is_anonymous + ", until_date=" + this.until_date + ", can_be_edited=" + this.can_be_edited + ", can_manage_chat=" + this.can_manage_chat + ", can_post_messages=" + this.can_post_messages + ", can_edit_messages=" + this.can_edit_messages + ", can_delete_messages=" + this.can_delete_messages + ", can_manage_video_chats=" + this.can_manage_video_chats + ", can_restrict_members=" + this.can_restrict_members + ", can_promote_members=" + this.can_promote_members + ", can_change_info=" + this.can_change_info + ", can_invite_users=" + this.can_invite_users + ", can_pin_messages=" + this.can_pin_messages + ", can_post_stories=" + this.can_post_stories + ", can_edit_stories=" + this.can_edit_stories + ", can_delete_stories=" + this.can_delete_stories + ", can_manage_topics=" + this.can_manage_topics + ", is_member=" + this.is_member + ", can_send_messages=" + this.can_send_messages + ", can_send_audios=" + this.can_send_audios + ", can_send_documents=" + this.can_send_documents + ", can_send_photos=" + this.can_send_photos + ", can_send_videos=" + this.can_send_videos + ", can_send_video_notes=" + this.can_send_video_notes + ", can_send_voice_notes=" + this.can_send_voice_notes + ", can_send_polls=" + this.can_send_polls + ", can_send_other_messages=" + this.can_send_other_messages + ", can_add_web_page_previews=" + this.can_add_web_page_previews + '}';
    }
    
    public enum Status
    {
        creator, 
        administrator, 
        member, 
        restricted, 
        left, 
        kicked;
    }
}
