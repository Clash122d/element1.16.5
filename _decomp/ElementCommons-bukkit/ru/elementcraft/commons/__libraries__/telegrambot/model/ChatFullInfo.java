// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionType;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessOpeningHours;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessLocation;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessIntro;
import java.io.Serializable;

public class ChatFullInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Long id;
    private Type type;
    private String title;
    private String username;
    private String first_name;
    private String last_name;
    private Boolean is_forum;
    private ChatPhoto photo;
    private String[] active_usernames;
    private Birthdate birthdate;
    private BusinessIntro business_intro;
    private BusinessLocation business_location;
    private BusinessOpeningHours business_opening_hours;
    private Chat personal_chat;
    private ReactionType[] available_reactions;
    private Integer accent_color_id;
    private Integer max_reaction_count;
    private String background_custom_emoji_id;
    private Integer profile_accent_color_id;
    private String profile_background_custom_emoji_id;
    private String emoji_status_custom_emoji_id;
    private Integer emoji_status_expiration_date;
    private String bio;
    private Boolean has_private_forwards;
    private Boolean has_restricted_voice_and_video_messages;
    private Boolean has_hidden_members;
    private Boolean has_aggressive_anti_spam_enabled;
    private Boolean join_to_send_messages;
    private Boolean join_by_request;
    private String description;
    private String invite_link;
    private Message pinned_message;
    private ChatPermissions permissions;
    private Boolean can_send_paid_media;
    private Integer slow_mode_delay;
    private Integer unrestrict_boost_count;
    private Integer message_auto_delete_time;
    private Boolean has_protected_content;
    private Boolean has_visible_history;
    private String sticker_set_name;
    private Boolean can_set_sticker_set;
    private String custom_emoji_sticker_set_name;
    private Long linked_chat_id;
    private ChatLocation location;
    
    public Long id() {
        return this.id;
    }
    
    public Type type() {
        return this.type;
    }
    
    public String firstName() {
        return this.first_name;
    }
    
    public String lastName() {
        return this.last_name;
    }
    
    public String username() {
        return this.username;
    }
    
    public Boolean isForum() {
        return this.is_forum != null && this.is_forum;
    }
    
    public String title() {
        return this.title;
    }
    
    public ChatPhoto photo() {
        return this.photo;
    }
    
    @Deprecated
    public String[] getActiveUsernames() {
        return this.active_usernames;
    }
    
    public String[] activeUsernames() {
        return this.active_usernames;
    }
    
    public Birthdate birthdate() {
        return this.birthdate;
    }
    
    public BusinessIntro businessIntro() {
        return this.business_intro;
    }
    
    public BusinessLocation businessLocation() {
        return this.business_location;
    }
    
    public BusinessOpeningHours businessOpeningHours() {
        return this.business_opening_hours;
    }
    
    public Chat personalChat() {
        return this.personal_chat;
    }
    
    public ReactionType[] availableReactions() {
        return this.available_reactions;
    }
    
    public Integer accentColorId() {
        return this.accent_color_id;
    }
    
    public Integer maxReactionCount() {
        return this.max_reaction_count;
    }
    
    public String backgroundCustomEmojiId() {
        return this.background_custom_emoji_id;
    }
    
    public Integer profileAccentColorId() {
        return this.profile_accent_color_id;
    }
    
    public String profileBackgroundCustomEmojiId() {
        return this.profile_background_custom_emoji_id;
    }
    
    @Deprecated
    public String getEmojiStatusCustomEmojiId() {
        return this.emoji_status_custom_emoji_id;
    }
    
    public String emojiStatusCustomEmojiId() {
        return this.emoji_status_custom_emoji_id;
    }
    
    public Integer emojiStatusExpirationDate() {
        return this.emoji_status_expiration_date;
    }
    
    public String bio() {
        return this.bio;
    }
    
    public Boolean hasPrivateForwards() {
        return this.has_private_forwards != null && this.has_private_forwards;
    }
    
    public Boolean hasRestrictedVoiceAndVideoMessages() {
        return this.has_restricted_voice_and_video_messages != null && this.has_restricted_voice_and_video_messages;
    }
    
    public Boolean hasHiddenMembers() {
        return this.has_hidden_members != null && this.has_hidden_members;
    }
    
    public Boolean hasAggressiveAntiSpamEnabled() {
        return this.has_aggressive_anti_spam_enabled != null && this.has_aggressive_anti_spam_enabled;
    }
    
    public Boolean joinToSendMessages() {
        return this.join_to_send_messages != null && this.join_to_send_messages;
    }
    
    public Boolean joinByRequest() {
        return this.join_by_request != null && this.join_by_request;
    }
    
    public String description() {
        return this.description;
    }
    
    public String inviteLink() {
        return this.invite_link;
    }
    
    public Message pinnedMessage() {
        return this.pinned_message;
    }
    
    public ChatPermissions permissions() {
        return this.permissions;
    }
    
    public Boolean canSendPaidMedia() {
        return this.can_send_paid_media;
    }
    
    public Integer slowModeDelay() {
        return this.slow_mode_delay;
    }
    
    public Integer unrestrictBoostCount() {
        return this.unrestrict_boost_count;
    }
    
    public Integer messageAutoDeleteTime() {
        return this.message_auto_delete_time;
    }
    
    public Boolean hasProtectedContent() {
        return this.has_protected_content != null && this.has_protected_content;
    }
    
    public Boolean hasVisibleHistory() {
        return this.has_visible_history != null && this.has_visible_history;
    }
    
    public String stickerSetName() {
        return this.sticker_set_name;
    }
    
    public Boolean canSetStickerSet() {
        return this.can_set_sticker_set != null && this.can_set_sticker_set;
    }
    
    public String customEmojiStickerSetName() {
        return this.custom_emoji_sticker_set_name;
    }
    
    public Long linkedChatId() {
        return this.linked_chat_id;
    }
    
    public ChatLocation location() {
        return this.location;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatFullInfo chat = (ChatFullInfo)o;
        return Objects.equals(this.id, chat.id) && this.type == chat.type && Objects.equals(this.first_name, chat.first_name) && Objects.equals(this.last_name, chat.last_name) && Objects.equals(this.is_forum, chat.is_forum) && Objects.equals(this.username, chat.username) && Objects.equals(this.title, chat.title) && Objects.equals(this.photo, chat.photo) && Arrays.equals(this.active_usernames, chat.active_usernames) && Objects.equals(this.birthdate, chat.birthdate) && Objects.equals(this.business_intro, chat.business_intro) && Objects.equals(this.business_location, chat.business_location) && Objects.equals(this.business_opening_hours, chat.business_opening_hours) && Objects.equals(this.personal_chat, chat.personal_chat) && Arrays.equals(this.available_reactions, chat.available_reactions) && Objects.equals(this.accent_color_id, chat.accent_color_id) && Objects.equals(this.max_reaction_count, chat.max_reaction_count) && Objects.equals(this.background_custom_emoji_id, chat.background_custom_emoji_id) && Objects.equals(this.profile_accent_color_id, chat.profile_accent_color_id) && Objects.equals(this.profile_background_custom_emoji_id, chat.profile_background_custom_emoji_id) && Objects.equals(this.emoji_status_custom_emoji_id, chat.emoji_status_custom_emoji_id) && Objects.equals(this.emoji_status_expiration_date, chat.emoji_status_expiration_date) && Objects.equals(this.bio, chat.bio) && Objects.equals(this.has_private_forwards, chat.has_private_forwards) && Objects.equals(this.has_restricted_voice_and_video_messages, chat.has_restricted_voice_and_video_messages) && Objects.equals(this.has_hidden_members, chat.has_hidden_members) && Objects.equals(this.has_aggressive_anti_spam_enabled, chat.has_aggressive_anti_spam_enabled) && Objects.equals(this.join_to_send_messages, chat.join_to_send_messages) && Objects.equals(this.join_by_request, chat.join_by_request) && Objects.equals(this.description, chat.description) && Objects.equals(this.invite_link, chat.invite_link) && Objects.equals(this.pinned_message, chat.pinned_message) && Objects.equals(this.permissions, chat.permissions) && Objects.equals(this.can_send_paid_media, chat.can_send_paid_media) && Objects.equals(this.slow_mode_delay, chat.slow_mode_delay) && Objects.equals(this.unrestrict_boost_count, chat.unrestrict_boost_count) && Objects.equals(this.message_auto_delete_time, chat.message_auto_delete_time) && Objects.equals(this.has_protected_content, chat.has_protected_content) && Objects.equals(this.has_visible_history, chat.has_visible_history) && Objects.equals(this.sticker_set_name, chat.sticker_set_name) && Objects.equals(this.can_set_sticker_set, chat.can_set_sticker_set) && Objects.equals(this.custom_emoji_sticker_set_name, chat.custom_emoji_sticker_set_name) && Objects.equals(this.linked_chat_id, chat.linked_chat_id) && Objects.equals(this.location, chat.location);
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ChatFullInfo{id=" + this.id + ", type=" + this.type + ", first_name='" + this.first_name + '\'' + ", last_name='" + this.last_name + '\'' + ", is_forum=" + this.is_forum + ", username='" + this.username + '\'' + ", title='" + this.title + '\'' + ", photo=" + this.photo + ", active_usernames=" + Arrays.toString(this.active_usernames) + ", birthdate=" + this.birthdate + ", business_intro=" + this.business_intro + ", business_location=" + this.business_location + ", business_opening_hours=" + this.business_opening_hours + ", personal_chat=" + this.personal_chat + ", available_reactions=" + Arrays.toString(this.available_reactions) + ", accent_color_id=" + this.accent_color_id + ", max_reaction_count=" + this.max_reaction_count + ", background_custom_emoji_id='" + this.background_custom_emoji_id + '\'' + ", profile_accent_color_id=" + this.profile_accent_color_id + ", profile_background_custom_emoji_id='" + this.profile_background_custom_emoji_id + '\'' + ", emoji_status_custom_emoji_id='" + this.emoji_status_custom_emoji_id + '\'' + ", emoji_status_expiration_date='" + this.emoji_status_expiration_date + '\'' + ", bio='" + this.bio + '\'' + ", has_private_forwards=" + this.has_private_forwards + ", has_restricted_voice_and_video_messages=" + this.has_restricted_voice_and_video_messages + ", has_hidden_members=" + this.has_hidden_members + ", has_aggressive_anti_spam_enabled=" + this.has_aggressive_anti_spam_enabled + ", join_to_send_messages=" + this.join_to_send_messages + ", join_by_request=" + this.join_by_request + ", description='" + this.description + '\'' + ", invite_link='" + this.invite_link + '\'' + ", pinned_message=" + this.pinned_message + ", permissions=" + this.permissions + ", can_send_paid_media=" + this.can_send_paid_media + ", slow_mode_delay=" + this.slow_mode_delay + ", unrestrict_boost_count=" + this.unrestrict_boost_count + ", message_auto_delete_time=" + this.message_auto_delete_time + ", has_protected_content=" + this.has_protected_content + ", has_visible_history=" + this.has_visible_history + ", sticker_set_name='" + this.sticker_set_name + '\'' + ", can_set_sticker_set=" + this.can_set_sticker_set + ", custom_emoji_sticker_set_name=" + this.custom_emoji_sticker_set_name + ", linked_chat_id=" + this.linked_chat_id + ", location=" + this.location + '}';
    }
    
    public enum Type
    {
        @SerializedName("private")
        Private, 
        group, 
        supergroup, 
        channel;
    }
}
