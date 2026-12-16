// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Geo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Message implements Validable
{
    @SerializedName("action")
    private ActionOneOf action;
    @SerializedName("admin_author_id")
    private Long adminAuthorId;
    @SerializedName("attachments")
    private List<MessageAttachment> attachments;
    @SerializedName("conversation_message_id")
    @Required
    private Integer conversationMessageId;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("deleted")
    private BoolInt deleted;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("fwd_messages")
    private List<ForeignMessage> fwdMessages;
    @SerializedName("geo")
    private Geo geo;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("important")
    private Boolean important;
    @SerializedName("is_cropped")
    private Boolean isCropped;
    @SerializedName("is_hidden")
    private Boolean isHidden;
    @SerializedName("is_pinned")
    private Boolean isPinned;
    @SerializedName("is_silent")
    private Boolean isSilent;
    @SerializedName("is_unavailable")
    private Boolean isUnavailable;
    @SerializedName("keyboard")
    private Keyboard keyboard;
    @SerializedName("last_reaction_id")
    private Integer lastReactionId;
    @SerializedName("members_count")
    private Integer membersCount;
    @SerializedName("out")
    @Required
    private BoolInt out;
    @SerializedName("payload")
    private String payload;
    @SerializedName("peer_id")
    @Required
    private Long peerId;
    @SerializedName("pinned_at")
    private Integer pinnedAt;
    @SerializedName("random_id")
    private Integer randomId;
    @SerializedName("reaction_id")
    private Integer reactionId;
    @SerializedName("reactions")
    private List<ReactionCounterResponseItem> reactions;
    @SerializedName("ref")
    private String ref;
    @SerializedName("ref_source")
    private String refSource;
    @SerializedName("reply_message")
    private ForeignMessage replyMessage;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("update_time")
    private Integer updateTime;
    @SerializedName("version")
    @Required
    private Long version;
    @SerializedName("was_listened")
    private Boolean wasListened;
    
    public ActionOneOf getAction() {
        return this.action;
    }
    
    public Message setAction(final ActionOneOf action) {
        this.action = action;
        return this;
    }
    
    public Long getAdminAuthorId() {
        return this.adminAuthorId;
    }
    
    public Message setAdminAuthorId(final Long adminAuthorId) {
        this.adminAuthorId = adminAuthorId;
        return this;
    }
    
    public List<MessageAttachment> getAttachments() {
        return this.attachments;
    }
    
    public Message setAttachments(final List<MessageAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public Message setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Message setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public boolean isDeleted() {
        return this.deleted == BoolInt.YES;
    }
    
    public BoolInt getDeleted() {
        return this.deleted;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public Message setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public List<ForeignMessage> getFwdMessages() {
        return this.fwdMessages;
    }
    
    public Message setFwdMessages(final List<ForeignMessage> fwdMessages) {
        this.fwdMessages = fwdMessages;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public Message setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Message setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getImportant() {
        return this.important;
    }
    
    public Message setImportant(final Boolean important) {
        this.important = important;
        return this;
    }
    
    public Boolean getIsCropped() {
        return this.isCropped;
    }
    
    public Message setIsCropped(final Boolean isCropped) {
        this.isCropped = isCropped;
        return this;
    }
    
    public Boolean getIsHidden() {
        return this.isHidden;
    }
    
    public Message setIsHidden(final Boolean isHidden) {
        this.isHidden = isHidden;
        return this;
    }
    
    public Boolean getIsPinned() {
        return this.isPinned;
    }
    
    public Message setIsPinned(final Boolean isPinned) {
        this.isPinned = isPinned;
        return this;
    }
    
    public Boolean getIsSilent() {
        return this.isSilent;
    }
    
    public Message setIsSilent(final Boolean isSilent) {
        this.isSilent = isSilent;
        return this;
    }
    
    public Boolean getIsUnavailable() {
        return this.isUnavailable;
    }
    
    public Message setIsUnavailable(final Boolean isUnavailable) {
        this.isUnavailable = isUnavailable;
        return this;
    }
    
    public Keyboard getKeyboard() {
        return this.keyboard;
    }
    
    public Message setKeyboard(final Keyboard keyboard) {
        this.keyboard = keyboard;
        return this;
    }
    
    public Integer getLastReactionId() {
        return this.lastReactionId;
    }
    
    public Message setLastReactionId(final Integer lastReactionId) {
        this.lastReactionId = lastReactionId;
        return this;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public Message setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public boolean isOut() {
        return this.out == BoolInt.YES;
    }
    
    public BoolInt getOut() {
        return this.out;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public Message setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public Message setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    public Integer getPinnedAt() {
        return this.pinnedAt;
    }
    
    public Message setPinnedAt(final Integer pinnedAt) {
        this.pinnedAt = pinnedAt;
        return this;
    }
    
    public Integer getRandomId() {
        return this.randomId;
    }
    
    public Message setRandomId(final Integer randomId) {
        this.randomId = randomId;
        return this;
    }
    
    public Integer getReactionId() {
        return this.reactionId;
    }
    
    public Message setReactionId(final Integer reactionId) {
        this.reactionId = reactionId;
        return this;
    }
    
    public List<ReactionCounterResponseItem> getReactions() {
        return this.reactions;
    }
    
    public Message setReactions(final List<ReactionCounterResponseItem> reactions) {
        this.reactions = reactions;
        return this;
    }
    
    public String getRef() {
        return this.ref;
    }
    
    public Message setRef(final String ref) {
        this.ref = ref;
        return this;
    }
    
    public String getRefSource() {
        return this.refSource;
    }
    
    public Message setRefSource(final String refSource) {
        this.refSource = refSource;
        return this;
    }
    
    public ForeignMessage getReplyMessage() {
        return this.replyMessage;
    }
    
    public Message setReplyMessage(final ForeignMessage replyMessage) {
        this.replyMessage = replyMessage;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Message setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public Message setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    public Long getVersion() {
        return this.version;
    }
    
    public Message setVersion(final Long version) {
        this.version = version;
        return this;
    }
    
    public Boolean getWasListened() {
        return this.wasListened;
    }
    
    public Message setWasListened(final Boolean wasListened) {
        this.wasListened = wasListened;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.peerId, this.attachments, this.adminAuthorId, this.isUnavailable, this.out, this.pinnedAt, this.refSource, this.geo, this.ref, this.fwdMessages, this.randomId, this.conversationMessageId, this.payload, this.replyMessage, this.reactionId, this.wasListened, this.action, this.id, this.text, this.keyboard, this.membersCount, this.isPinned, this.isCropped, this.lastReactionId, this.updateTime, this.fromId, this.version, this.isHidden, this.important, this.deleted, this.reactions, this.isSilent);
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
        return Objects.equals(this.date, message.date) && Objects.equals(this.attachments, message.attachments) && Objects.equals(this.fromId, message.fromId) && Objects.equals(this.isHidden, message.isHidden) && Objects.equals(this.isPinned, message.isPinned) && Objects.equals(this.out, message.out) && Objects.equals(this.peerId, message.peerId) && Objects.equals(this.geo, message.geo) && Objects.equals(this.ref, message.ref) && Objects.equals(this.updateTime, message.updateTime) && Objects.equals(this.reactionId, message.reactionId) && Objects.equals(this.payload, message.payload) && Objects.equals(this.pinnedAt, message.pinnedAt) && Objects.equals(this.action, message.action) && Objects.equals(this.id, message.id) && Objects.equals(this.text, message.text) && Objects.equals(this.keyboard, message.keyboard) && Objects.equals(this.isCropped, message.isCropped) && Objects.equals(this.wasListened, message.wasListened) && Objects.equals(this.isSilent, message.isSilent) && Objects.equals(this.refSource, message.refSource) && Objects.equals(this.version, message.version) && Objects.equals(this.isUnavailable, message.isUnavailable) && Objects.equals(this.conversationMessageId, message.conversationMessageId) && Objects.equals(this.important, message.important) && Objects.equals(this.deleted, message.deleted) && Objects.equals(this.lastReactionId, message.lastReactionId) && Objects.equals(this.adminAuthorId, message.adminAuthorId) && Objects.equals(this.fwdMessages, message.fwdMessages) && Objects.equals(this.membersCount, message.membersCount) && Objects.equals(this.reactions, message.reactions) && Objects.equals(this.randomId, message.randomId) && Objects.equals(this.replyMessage, message.replyMessage);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Message{");
        sb.append("date=").append(this.date);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", isHidden=").append(this.isHidden);
        sb.append(", isPinned=").append(this.isPinned);
        sb.append(", out=").append(this.out);
        sb.append(", peerId=").append(this.peerId);
        sb.append(", geo=").append(this.geo);
        sb.append(", ref='").append(this.ref).append("'");
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", reactionId=").append(this.reactionId);
        sb.append(", payload='").append(this.payload).append("'");
        sb.append(", pinnedAt=").append(this.pinnedAt);
        sb.append(", action=").append(this.action);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", keyboard=").append(this.keyboard);
        sb.append(", isCropped=").append(this.isCropped);
        sb.append(", wasListened=").append(this.wasListened);
        sb.append(", isSilent=").append(this.isSilent);
        sb.append(", refSource='").append(this.refSource).append("'");
        sb.append(", version=").append(this.version);
        sb.append(", isUnavailable=").append(this.isUnavailable);
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append(", important=").append(this.important);
        sb.append(", deleted=").append(this.deleted);
        sb.append(", lastReactionId=").append(this.lastReactionId);
        sb.append(", adminAuthorId=").append(this.adminAuthorId);
        sb.append(", fwdMessages=").append(this.fwdMessages);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", reactions=").append(this.reactions);
        sb.append(", randomId=").append(this.randomId);
        sb.append(", replyMessage=").append(this.replyMessage);
        sb.append('}');
        return sb.toString();
    }
}
