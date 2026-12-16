// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatPermissions implements Serializable
{
    private static final long serialVersionUID = 0L;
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
    private Boolean can_change_info;
    private Boolean can_invite_users;
    private Boolean can_pin_messages;
    private Boolean can_manage_topics;
    private Boolean can_post_stories;
    private Boolean can_edit_stories;
    private Boolean can_delete_stories;
    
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
    
    public Boolean canChangeInfo() {
        return this.can_change_info != null && this.can_change_info;
    }
    
    public Boolean canInviteUsers() {
        return this.can_invite_users != null && this.can_invite_users;
    }
    
    public Boolean canPinMessages() {
        return this.can_pin_messages != null && this.can_pin_messages;
    }
    
    public Boolean canManageTopics() {
        return this.can_manage_topics != null && this.can_manage_topics;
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
    
    public ChatPermissions canSendMessages(final boolean canSendMessages) {
        this.can_send_messages = canSendMessages;
        return this;
    }
    
    public ChatPermissions canSendAudios(final boolean canSendAudios) {
        this.can_send_audios = canSendAudios;
        return this;
    }
    
    public ChatPermissions canSendDocuments(final boolean canSendDocuments) {
        this.can_send_documents = canSendDocuments;
        return this;
    }
    
    public ChatPermissions canSendPhotos(final boolean canSendPhotos) {
        this.can_send_photos = canSendPhotos;
        return this;
    }
    
    public ChatPermissions canSendVideos(final boolean canSendVideos) {
        this.can_send_videos = canSendVideos;
        return this;
    }
    
    public ChatPermissions canSendVideoNotes(final boolean canSendVideoNotes) {
        this.can_send_video_notes = canSendVideoNotes;
        return this;
    }
    
    public ChatPermissions canSendVoiceNotes(final boolean canSendVoiceNotes) {
        this.can_send_voice_notes = canSendVoiceNotes;
        return this;
    }
    
    public ChatPermissions canSendPolls(final boolean canSendPolls) {
        this.can_send_polls = canSendPolls;
        return this;
    }
    
    public ChatPermissions canSendOtherMessages(final boolean canSendOtherMessages) {
        this.can_send_other_messages = canSendOtherMessages;
        return this;
    }
    
    public ChatPermissions canAddWebPagePreviews(final boolean canAddWebPagePreviews) {
        this.can_add_web_page_previews = canAddWebPagePreviews;
        return this;
    }
    
    public ChatPermissions canChangeInfo(final boolean canChangeInfo) {
        this.can_change_info = canChangeInfo;
        return this;
    }
    
    public ChatPermissions canInviteUsers(final boolean canInviteUsers) {
        this.can_invite_users = canInviteUsers;
        return this;
    }
    
    public ChatPermissions canPinMessages(final boolean canPinMessages) {
        this.can_pin_messages = canPinMessages;
        return this;
    }
    
    public ChatPermissions canManageTopics(final boolean canManageTopics) {
        this.can_manage_topics = canManageTopics;
        return this;
    }
    
    public ChatPermissions canPostStories(final Boolean canPostStories) {
        this.can_post_stories = canPostStories;
        return this;
    }
    
    public ChatPermissions canEditStories(final Boolean canEditStories) {
        this.can_edit_stories = canEditStories;
        return this;
    }
    
    public ChatPermissions canDeleteStories(final Boolean canDeleteStories) {
        this.can_delete_stories = canDeleteStories;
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
        final ChatPermissions that = (ChatPermissions)o;
        return Objects.equals(this.can_send_messages, that.can_send_messages) && Objects.equals(this.can_send_audios, that.can_send_audios) && Objects.equals(this.can_send_documents, that.can_send_documents) && Objects.equals(this.can_send_photos, that.can_send_photos) && Objects.equals(this.can_send_videos, that.can_send_videos) && Objects.equals(this.can_send_video_notes, that.can_send_video_notes) && Objects.equals(this.can_send_voice_notes, that.can_send_voice_notes) && Objects.equals(this.can_send_polls, that.can_send_polls) && Objects.equals(this.can_send_other_messages, that.can_send_other_messages) && Objects.equals(this.can_add_web_page_previews, that.can_add_web_page_previews) && Objects.equals(this.can_change_info, that.can_change_info) && Objects.equals(this.can_invite_users, that.can_invite_users) && Objects.equals(this.can_pin_messages, that.can_pin_messages) && Objects.equals(this.can_manage_topics, that.can_manage_topics) && Objects.equals(this.can_post_stories, that.can_post_stories) && Objects.equals(this.can_edit_stories, that.can_edit_stories) && Objects.equals(this.can_delete_stories, that.can_delete_stories);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.can_send_messages, this.can_send_audios, this.can_send_documents, this.can_send_photos, this.can_send_videos, this.can_send_video_notes, this.can_send_voice_notes, this.can_send_polls, this.can_send_other_messages, this.can_add_web_page_previews, this.can_change_info, this.can_invite_users, this.can_pin_messages, this.can_manage_topics, this.can_post_stories, this.can_edit_stories, this.can_delete_stories);
    }
    
    @Override
    public String toString() {
        return "ChatPermissions{can_send_messages=" + this.can_send_messages + ", can_send_audios=" + this.can_send_audios + ", can_send_documents=" + this.can_send_documents + ", can_send_photos=" + this.can_send_photos + ", can_send_videos=" + this.can_send_videos + ", can_send_video_notes=" + this.can_send_video_notes + ", can_send_voice_notes=" + this.can_send_voice_notes + ", can_send_polls=" + this.can_send_polls + ", can_send_other_messages=" + this.can_send_other_messages + ", can_add_web_page_previews=" + this.can_add_web_page_previews + ", can_change_info=" + this.can_change_info + ", can_invite_users=" + this.can_invite_users + ", can_pin_messages=" + this.can_pin_messages + ", can_manage_topics=" + this.can_manage_topics + ", can_post_stories=" + this.can_post_stories + ", can_edit_stories=" + this.can_edit_stories + ", can_delete_stories=" + this.can_delete_stories + '}';
    }
}
