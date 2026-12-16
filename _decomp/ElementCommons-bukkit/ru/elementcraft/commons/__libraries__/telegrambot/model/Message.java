// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginHiddenUser;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginChannel;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginChat;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOriginUser;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.GiveawayCompleted;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.GiveawayWinners;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.Giveaway;
import ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway.GiveawayCreated;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.ChatBackground;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.ChatBoostAdded;
import ru.elementcraft.commons.__libraries__.telegrambot.passport.PassportData;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaInfo;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOrigin;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.MaybeInaccessibleMessage;

public class Message extends MaybeInaccessibleMessage implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer message_thread_id;
    private User from;
    private Chat sender_chat;
    private Integer sender_boost_count;
    private User sender_business_bot;
    private String business_connection_id;
    private MessageOrigin forward_origin;
    private Boolean is_topic_message;
    private Boolean is_automatic_forward;
    private Message reply_to_message;
    private ExternalReplyInfo external_reply;
    private TextQuote quote;
    private Story reply_to_story;
    private User via_bot;
    private Integer edit_date;
    private Boolean has_protected_content;
    private Boolean is_from_offline;
    private Boolean has_media_spoiler;
    private String media_group_id;
    private String author_signature;
    private String text;
    private MessageEntity[] entities;
    private MessageEntity[] caption_entities;
    private Boolean show_caption_above_media;
    private LinkPreviewOptions link_preview_options;
    private String effect_id;
    private Audio audio;
    private PaidMediaInfo paid_media;
    private Document document;
    private Animation animation;
    private Game game;
    private PhotoSize[] photo;
    private Sticker sticker;
    private Video video;
    private Voice voice;
    private VideoNote video_note;
    private String caption;
    private Contact contact;
    private Location location;
    private Venue venue;
    private Poll poll;
    private Dice dice;
    private User[] new_chat_members;
    private User left_chat_member;
    private String new_chat_title;
    private PhotoSize[] new_chat_photo;
    private Boolean delete_chat_photo;
    private Boolean group_chat_created;
    private Boolean supergroup_chat_created;
    private Boolean channel_chat_created;
    private MessageAutoDeleteTimerChanged message_auto_delete_timer_changed;
    private Long migrate_to_chat_id;
    private Long migrate_from_chat_id;
    private MaybeInaccessibleMessage pinned_message;
    private Invoice invoice;
    private SuccessfulPayment successful_payment;
    private RefundedPayment refunded_payment;
    private Story story;
    private UserShared user_shared;
    private UsersShared users_shared;
    private ChatShared chat_shared;
    private String connected_website;
    private PassportData passport_data;
    private ProximityAlertTriggered proximity_alert_triggered;
    private ChatBoostAdded boost_added;
    private ChatBackground chat_background_set;
    private ForumTopicCreated forum_topic_created;
    private ForumTopicEdited forum_topic_edited;
    private ForumTopicClosed forum_topic_closed;
    private ForumTopicReopened forum_topic_reopened;
    private GeneralForumTopicHidden general_forum_topic_hidden;
    private GeneralForumTopicUnhidden general_forum_topic_unhidden;
    private GiveawayCreated giveaway_created;
    private Giveaway giveaway;
    private GiveawayWinners giveaway_winners;
    private GiveawayCompleted giveaway_completed;
    private WriteAccessAllowed write_access_allowed;
    private VideoChatStarted video_chat_started;
    private VideoChatEnded video_chat_ended;
    private VideoChatParticipantsInvited video_chat_participants_invited;
    private VideoChatScheduled video_chat_scheduled;
    private InlineKeyboardMarkup reply_markup;
    private WebAppData web_app_data;
    
    public Integer messageThreadId() {
        return this.message_thread_id;
    }
    
    public User from() {
        return this.from;
    }
    
    public Chat senderChat() {
        return this.sender_chat;
    }
    
    public Integer senderBoostCount() {
        return this.sender_boost_count;
    }
    
    public User senderBusinessBot() {
        return this.sender_business_bot;
    }
    
    public String businessConnectionId() {
        return this.business_connection_id;
    }
    
    public MessageOrigin forwardOrigin() {
        return this.forward_origin;
    }
    
    @Deprecated
    public User forwardFrom() {
        if (this.forward_origin instanceof MessageOriginUser) {
            return ((MessageOriginUser)this.forward_origin).senderUser();
        }
        return null;
    }
    
    @Deprecated
    public Chat forwardFromChat() {
        if (this.forward_origin instanceof MessageOriginChat) {
            return ((MessageOriginChat)this.forward_origin).senderChat();
        }
        if (this.forward_origin instanceof MessageOriginChannel) {
            return ((MessageOriginChannel)this.forward_origin).chat();
        }
        return null;
    }
    
    @Deprecated
    public Integer forwardFromMessageId() {
        if (this.forward_origin instanceof MessageOriginChannel) {
            return ((MessageOriginChannel)this.forward_origin).messageId();
        }
        return null;
    }
    
    @Deprecated
    public String forwardSignature() {
        if (this.forward_origin instanceof MessageOriginChat) {
            return ((MessageOriginChat)this.forward_origin).authorSignature();
        }
        if (this.forward_origin instanceof MessageOriginChannel) {
            return ((MessageOriginChannel)this.forward_origin).authorSignature();
        }
        return null;
    }
    
    @Deprecated
    public String forwardSenderName() {
        if (this.forward_origin instanceof MessageOriginHiddenUser) {
            return ((MessageOriginHiddenUser)this.forward_origin).senderUserName();
        }
        return null;
    }
    
    @Deprecated
    public Integer forwardDate() {
        return this.forward_origin.date();
    }
    
    public Boolean isTopicMessage() {
        return this.is_topic_message != null && this.is_topic_message;
    }
    
    public Boolean isAutomaticForward() {
        return this.is_automatic_forward;
    }
    
    public Message replyToMessage() {
        return this.reply_to_message;
    }
    
    public ExternalReplyInfo externalReply() {
        return this.external_reply;
    }
    
    public TextQuote quote() {
        return this.quote;
    }
    
    public Story replyToStory() {
        return this.reply_to_story;
    }
    
    public User viaBot() {
        return this.via_bot;
    }
    
    public Integer editDate() {
        return this.edit_date;
    }
    
    public Boolean hasProtectedContent() {
        return this.has_protected_content != null && this.has_protected_content;
    }
    
    public Boolean isFromOffline() {
        return this.is_from_offline != null && this.is_from_offline;
    }
    
    public Boolean hasMediaSpoiler() {
        return this.has_media_spoiler != null && this.has_media_spoiler;
    }
    
    public String mediaGroupId() {
        return this.media_group_id;
    }
    
    public String authorSignature() {
        return this.author_signature;
    }
    
    public String text() {
        return this.text;
    }
    
    public MessageEntity[] entities() {
        return this.entities;
    }
    
    public MessageEntity[] captionEntities() {
        return this.caption_entities;
    }
    
    public Boolean showCaptionAboveMedia() {
        return this.show_caption_above_media;
    }
    
    public LinkPreviewOptions linkPreviewOptions() {
        return this.link_preview_options;
    }
    
    public String effectId() {
        return this.effect_id;
    }
    
    public Audio audio() {
        return this.audio;
    }
    
    public PaidMediaInfo paidMedia() {
        return this.paid_media;
    }
    
    public Document document() {
        return this.document;
    }
    
    public Animation animation() {
        return this.animation;
    }
    
    public Game game() {
        return this.game;
    }
    
    public PhotoSize[] photo() {
        return this.photo;
    }
    
    public Sticker sticker() {
        return this.sticker;
    }
    
    public Video video() {
        return this.video;
    }
    
    public Voice voice() {
        return this.voice;
    }
    
    public VideoNote videoNote() {
        return this.video_note;
    }
    
    public String caption() {
        return this.caption;
    }
    
    public Contact contact() {
        return this.contact;
    }
    
    public Location location() {
        return this.location;
    }
    
    public Venue venue() {
        return this.venue;
    }
    
    public Poll poll() {
        return this.poll;
    }
    
    public Dice dice() {
        return this.dice;
    }
    
    public User[] newChatMembers() {
        return this.new_chat_members;
    }
    
    public User leftChatMember() {
        return this.left_chat_member;
    }
    
    public String newChatTitle() {
        return this.new_chat_title;
    }
    
    public PhotoSize[] newChatPhoto() {
        return this.new_chat_photo;
    }
    
    public Boolean deleteChatPhoto() {
        return this.delete_chat_photo;
    }
    
    public Boolean groupChatCreated() {
        return this.group_chat_created;
    }
    
    public Boolean supergroupChatCreated() {
        return this.supergroup_chat_created;
    }
    
    public Boolean channelChatCreated() {
        return this.channel_chat_created;
    }
    
    public MessageAutoDeleteTimerChanged messageAutoDeleteTimerChanged() {
        return this.message_auto_delete_timer_changed;
    }
    
    public Long migrateToChatId() {
        return this.migrate_to_chat_id;
    }
    
    public Long migrateFromChatId() {
        return this.migrate_from_chat_id;
    }
    
    public MaybeInaccessibleMessage pinnedMessage() {
        return this.pinned_message;
    }
    
    public Invoice invoice() {
        return this.invoice;
    }
    
    public SuccessfulPayment successfulPayment() {
        return this.successful_payment;
    }
    
    public RefundedPayment refundedPayment() {
        return this.refunded_payment;
    }
    
    public Story story() {
        return this.story;
    }
    
    @Deprecated
    public UserShared userShared() {
        return this.user_shared;
    }
    
    public UsersShared usersShared() {
        return this.users_shared;
    }
    
    public ChatShared chatShared() {
        return this.chat_shared;
    }
    
    public String connectedWebsite() {
        return this.connected_website;
    }
    
    public PassportData passportData() {
        return this.passport_data;
    }
    
    public ProximityAlertTriggered proximityAlertTriggered() {
        return this.proximity_alert_triggered;
    }
    
    public ChatBoostAdded boostAdded() {
        return this.boost_added;
    }
    
    public ChatBackground chatBackgroundSet() {
        return this.chat_background_set;
    }
    
    public ForumTopicCreated forumTopicCreated() {
        return this.forum_topic_created;
    }
    
    public ForumTopicEdited forumTopicEdited() {
        return this.forum_topic_edited;
    }
    
    public ForumTopicClosed forumTopicClosed() {
        return this.forum_topic_closed;
    }
    
    public ForumTopicReopened forumTopicReopened() {
        return this.forum_topic_reopened;
    }
    
    public GeneralForumTopicHidden generalForumTopicHidden() {
        return this.general_forum_topic_hidden;
    }
    
    public GeneralForumTopicUnhidden generalForumTopicUnhidden() {
        return this.general_forum_topic_unhidden;
    }
    
    public GiveawayCreated giveawayCreated() {
        return this.giveaway_created;
    }
    
    public Giveaway giveaway() {
        return this.giveaway;
    }
    
    public GiveawayWinners giveawayWinners() {
        return this.giveaway_winners;
    }
    
    public GiveawayCompleted giveawayCompleted() {
        return this.giveaway_completed;
    }
    
    public WriteAccessAllowed writeAccessAllowed() {
        return this.write_access_allowed;
    }
    
    public VideoChatStarted videoChatStarted() {
        return this.video_chat_started;
    }
    
    public VideoChatEnded videoChatEnded() {
        return this.video_chat_ended;
    }
    
    public VideoChatParticipantsInvited videoChatParticipantsInvited() {
        return this.video_chat_participants_invited;
    }
    
    public VideoChatScheduled videoChatScheduled() {
        return this.video_chat_scheduled;
    }
    
    public InlineKeyboardMarkup replyMarkup() {
        return this.reply_markup;
    }
    
    public WebAppData webAppData() {
        return this.web_app_data;
    }
    
    void setChat(final Chat chat) {
        this.chat = chat;
    }
    
    void setMessageId(final Integer messageId) {
        this.message_id = messageId;
    }
    
    void setDate(final Integer date) {
        this.date = date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Message message = (Message)o;
        return Objects.equals(this.message_id, message.message_id) && Objects.equals(this.message_thread_id, message.message_thread_id) && Objects.equals(this.from, message.from) && Objects.equals(this.sender_chat, message.sender_chat) && Objects.equals(this.sender_boost_count, message.sender_boost_count) && Objects.equals(this.date, message.date) && Objects.equals(this.sender_business_bot, message.sender_business_bot) && Objects.equals(this.business_connection_id, message.business_connection_id) && Objects.equals(this.chat, message.chat) && Objects.equals(this.forward_origin, message.forward_origin) && Objects.equals(this.is_topic_message, message.is_topic_message) && Objects.equals(this.is_automatic_forward, message.is_automatic_forward) && Objects.equals(this.reply_to_message, message.reply_to_message) && Objects.equals(this.external_reply, message.external_reply) && Objects.equals(this.quote, message.quote) && Objects.equals(this.reply_to_story, message.reply_to_story) && Objects.equals(this.via_bot, message.via_bot) && Objects.equals(this.edit_date, message.edit_date) && Objects.equals(this.has_protected_content, message.has_protected_content) && Objects.equals(this.is_from_offline, message.is_from_offline) && Objects.equals(this.has_media_spoiler, message.has_media_spoiler) && Objects.equals(this.media_group_id, message.media_group_id) && Objects.equals(this.author_signature, message.author_signature) && Objects.equals(this.text, message.text) && Arrays.equals(this.entities, message.entities) && Arrays.equals(this.caption_entities, message.caption_entities) && Objects.equals(this.show_caption_above_media, message.show_caption_above_media) && Objects.equals(this.link_preview_options, message.link_preview_options) && Objects.equals(this.effect_id, message.effect_id) && Objects.equals(this.audio, message.audio) && Objects.equals(this.paid_media, message.paid_media) && Objects.equals(this.document, message.document) && Objects.equals(this.animation, message.animation) && Objects.equals(this.game, message.game) && Arrays.equals(this.photo, message.photo) && Objects.equals(this.sticker, message.sticker) && Objects.equals(this.video, message.video) && Objects.equals(this.voice, message.voice) && Objects.equals(this.video_note, message.video_note) && Objects.equals(this.caption, message.caption) && Objects.equals(this.contact, message.contact) && Objects.equals(this.location, message.location) && Objects.equals(this.venue, message.venue) && Objects.equals(this.poll, message.poll) && Objects.equals(this.dice, message.dice) && Arrays.equals(this.new_chat_members, message.new_chat_members) && Objects.equals(this.left_chat_member, message.left_chat_member) && Objects.equals(this.new_chat_title, message.new_chat_title) && Arrays.equals(this.new_chat_photo, message.new_chat_photo) && Objects.equals(this.delete_chat_photo, message.delete_chat_photo) && Objects.equals(this.group_chat_created, message.group_chat_created) && Objects.equals(this.supergroup_chat_created, message.supergroup_chat_created) && Objects.equals(this.channel_chat_created, message.channel_chat_created) && Objects.equals(this.message_auto_delete_timer_changed, message.message_auto_delete_timer_changed) && Objects.equals(this.migrate_to_chat_id, message.migrate_to_chat_id) && Objects.equals(this.migrate_from_chat_id, message.migrate_from_chat_id) && Objects.equals(this.pinned_message, message.pinned_message) && Objects.equals(this.invoice, message.invoice) && Objects.equals(this.successful_payment, message.successful_payment) && Objects.equals(this.refunded_payment, message.refunded_payment) && Objects.equals(this.story, message.story) && Objects.equals(this.user_shared, message.user_shared) && Objects.equals(this.users_shared, message.users_shared) && Objects.equals(this.chat_shared, message.chat_shared) && Objects.equals(this.connected_website, message.connected_website) && Objects.equals(this.passport_data, message.passport_data) && Objects.equals(this.proximity_alert_triggered, message.proximity_alert_triggered) && Objects.equals(this.boost_added, message.boost_added) && Objects.equals(this.chat_background_set, message.chat_background_set) && Objects.equals(this.forum_topic_created, message.forum_topic_created) && Objects.equals(this.forum_topic_edited, message.forum_topic_edited) && Objects.equals(this.forum_topic_closed, message.forum_topic_closed) && Objects.equals(this.forum_topic_reopened, message.forum_topic_reopened) && Objects.equals(this.general_forum_topic_hidden, message.general_forum_topic_hidden) && Objects.equals(this.general_forum_topic_unhidden, message.general_forum_topic_unhidden) && Objects.equals(this.giveaway_created, message.giveaway_created) && Objects.equals(this.giveaway, message.giveaway) && Objects.equals(this.giveaway_winners, message.giveaway_winners) && Objects.equals(this.giveaway_completed, message.giveaway_completed) && Objects.equals(this.write_access_allowed, message.write_access_allowed) && Objects.equals(this.video_chat_started, message.video_chat_started) && Objects.equals(this.video_chat_ended, message.video_chat_ended) && Objects.equals(this.video_chat_participants_invited, message.video_chat_participants_invited) && Objects.equals(this.video_chat_scheduled, message.video_chat_scheduled) && Objects.equals(this.reply_markup, message.reply_markup) && Objects.equals(this.web_app_data, message.web_app_data);
    }
    
    @Override
    public int hashCode() {
        return (this.message_id != null) ? this.message_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Message{message_id=" + this.message_id + ", message_thread_id=" + this.message_thread_id + ", from=" + this.from + ", sender_chat=" + this.sender_chat + ", sender_boost_count=" + this.sender_boost_count + ", date=" + this.date + ", sender_business_bot=" + this.sender_business_bot + ", business_connection_id=" + this.business_connection_id + ", chat=" + this.chat + ", forward_origin=" + this.forward_origin + ", is_topic_message=" + this.is_topic_message + ", is_automatic_forward=" + this.is_automatic_forward + ", reply_to_message=" + this.reply_to_message + ", external_reply=" + this.external_reply + ", quote=" + this.quote + ", reply_to_story=" + this.reply_to_story + ", via_bot=" + this.via_bot + ", edit_date=" + this.edit_date + ", has_protected_content=" + this.has_protected_content + ", is_from_offline=" + this.is_from_offline + ", has_media_spoiler=" + this.has_media_spoiler + ", media_group_id='" + this.media_group_id + '\'' + ", author_signature='" + this.author_signature + '\'' + ", text='" + this.text + '\'' + ", entities=" + Arrays.toString(this.entities) + ", caption_entities=" + Arrays.toString(this.caption_entities) + ", show_caption_above_media=" + this.show_caption_above_media + ", link_preview_options=" + this.link_preview_options + ", effect_id=" + this.effect_id + ", audio=" + this.audio + ", paid_media=" + this.paid_media + ", document=" + this.document + ", animation=" + this.animation + ", game=" + this.game + ", photo=" + Arrays.toString(this.photo) + ", sticker=" + this.sticker + ", video=" + this.video + ", voice=" + this.voice + ", video_note=" + this.video_note + ", caption='" + this.caption + '\'' + ", contact=" + this.contact + ", location=" + this.location + ", venue=" + this.venue + ", poll=" + this.poll + ", dice=" + this.dice + ", new_chat_members=" + Arrays.toString(this.new_chat_members) + ", left_chat_member=" + this.left_chat_member + ", new_chat_title='" + this.new_chat_title + '\'' + ", new_chat_photo=" + Arrays.toString(this.new_chat_photo) + ", delete_chat_photo=" + this.delete_chat_photo + ", group_chat_created=" + this.group_chat_created + ", supergroup_chat_created=" + this.supergroup_chat_created + ", channel_chat_created=" + this.channel_chat_created + ", message_auto_delete_timer_changed=" + this.message_auto_delete_timer_changed + ", migrate_to_chat_id=" + this.migrate_to_chat_id + ", migrate_from_chat_id=" + this.migrate_from_chat_id + ", pinned_message=" + this.pinned_message + ", invoice=" + this.invoice + ", successful_payment=" + this.successful_payment + ", refunded_payment=" + this.refunded_payment + ", story=" + this.story + ", user_shared=" + this.user_shared + ", users_shared=" + this.users_shared + ", chat_shared=" + this.chat_shared + ", connected_website='" + this.connected_website + '\'' + ", passport_data=" + this.passport_data + ", proximity_alert_triggered=" + this.proximity_alert_triggered + ", boost_added=" + this.boost_added + ", chat_background_set=" + this.chat_background_set + ", forum_topic_created=" + this.forum_topic_created + ", forum_topic_edited=" + this.forum_topic_edited + ", forum_topic_closed=" + this.forum_topic_closed + ", forum_topic_reopened=" + this.forum_topic_reopened + ", general_forum_topic_hidden=" + this.general_forum_topic_hidden + ", general_forum_topic_unhidden=" + this.general_forum_topic_unhidden + ", giveaway_created=" + this.giveaway_created + ", giveaway=" + this.giveaway + ", giveaway_winners=" + this.giveaway_winners + ", giveaway_completed=" + this.giveaway_completed + ", write_access_allowed=" + this.write_access_allowed + ", video_chat_started=" + this.video_chat_started + ", video_chat_ended=" + this.video_chat_ended + ", video_chat_participants_invited=" + this.video_chat_participants_invited + ", video_chat_scheduled=" + this.video_chat_scheduled + ", reply_markup=" + this.reply_markup + ", web_app_data=" + this.web_app_data + '}';
    }
}
