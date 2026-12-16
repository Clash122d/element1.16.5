// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Geo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PinnedMessage implements Validable
{
    @SerializedName("attachments")
    private List<MessageAttachment> attachments;
    @SerializedName("conversation_message_id")
    @Required
    private Integer conversationMessageId;
    @SerializedName("date")
    @Required
    private Integer date;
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
    @SerializedName("keyboard")
    private Keyboard keyboard;
    @SerializedName("out")
    private Boolean out;
    @SerializedName("peer_id")
    @Required
    private Long peerId;
    @SerializedName("reply_message")
    private ForeignMessage replyMessage;
    @SerializedName("text")
    @Required
    private String text;
    
    public List<MessageAttachment> getAttachments() {
        return this.attachments;
    }
    
    public PinnedMessage setAttachments(final List<MessageAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public PinnedMessage setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public PinnedMessage setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public PinnedMessage setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public List<ForeignMessage> getFwdMessages() {
        return this.fwdMessages;
    }
    
    public PinnedMessage setFwdMessages(final List<ForeignMessage> fwdMessages) {
        this.fwdMessages = fwdMessages;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public PinnedMessage setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PinnedMessage setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getImportant() {
        return this.important;
    }
    
    public PinnedMessage setImportant(final Boolean important) {
        this.important = important;
        return this;
    }
    
    public Keyboard getKeyboard() {
        return this.keyboard;
    }
    
    public PinnedMessage setKeyboard(final Keyboard keyboard) {
        this.keyboard = keyboard;
        return this;
    }
    
    public Boolean getOut() {
        return this.out;
    }
    
    public PinnedMessage setOut(final Boolean out) {
        this.out = out;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public PinnedMessage setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    public ForeignMessage getReplyMessage() {
        return this.replyMessage;
    }
    
    public PinnedMessage setReplyMessage(final ForeignMessage replyMessage) {
        this.replyMessage = replyMessage;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public PinnedMessage setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.peerId, this.keyboard, this.attachments, this.fromId, this.out, this.geo, this.important, this.fwdMessages, this.conversationMessageId, this.replyMessage, this.id, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PinnedMessage pinnedMessage = (PinnedMessage)o;
        return Objects.equals(this.date, pinnedMessage.date) && Objects.equals(this.keyboard, pinnedMessage.keyboard) && Objects.equals(this.attachments, pinnedMessage.attachments) && Objects.equals(this.fromId, pinnedMessage.fromId) && Objects.equals(this.conversationMessageId, pinnedMessage.conversationMessageId) && Objects.equals(this.out, pinnedMessage.out) && Objects.equals(this.peerId, pinnedMessage.peerId) && Objects.equals(this.geo, pinnedMessage.geo) && Objects.equals(this.important, pinnedMessage.important) && Objects.equals(this.fwdMessages, pinnedMessage.fwdMessages) && Objects.equals(this.id, pinnedMessage.id) && Objects.equals(this.text, pinnedMessage.text) && Objects.equals(this.replyMessage, pinnedMessage.replyMessage);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PinnedMessage{");
        sb.append("date=").append(this.date);
        sb.append(", keyboard=").append(this.keyboard);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append(", out=").append(this.out);
        sb.append(", peerId=").append(this.peerId);
        sb.append(", geo=").append(this.geo);
        sb.append(", important=").append(this.important);
        sb.append(", fwdMessages=").append(this.fwdMessages);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", replyMessage=").append(this.replyMessage);
        sb.append('}');
        return sb.toString();
    }
}
