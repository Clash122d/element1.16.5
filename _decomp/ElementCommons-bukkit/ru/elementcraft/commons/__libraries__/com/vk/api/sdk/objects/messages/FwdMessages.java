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

public class FwdMessages implements Validable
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
    private Integer id;
    @SerializedName("payload")
    private String payload;
    @SerializedName("peer_id")
    private Long peerId;
    @SerializedName("reply_message")
    private ForeignMessage replyMessage;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("update_time")
    private Integer updateTime;
    @SerializedName("was_listened")
    private Boolean wasListened;
    
    public List<MessageAttachment> getAttachments() {
        return this.attachments;
    }
    
    public FwdMessages setAttachments(final List<MessageAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public FwdMessages setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public FwdMessages setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public FwdMessages setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public List<ForeignMessage> getFwdMessages() {
        return this.fwdMessages;
    }
    
    public FwdMessages setFwdMessages(final List<ForeignMessage> fwdMessages) {
        this.fwdMessages = fwdMessages;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public FwdMessages setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public FwdMessages setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public FwdMessages setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public Long getPeerId() {
        return this.peerId;
    }
    
    public FwdMessages setPeerId(final Long peerId) {
        this.peerId = peerId;
        return this;
    }
    
    public ForeignMessage getReplyMessage() {
        return this.replyMessage;
    }
    
    public FwdMessages setReplyMessage(final ForeignMessage replyMessage) {
        this.replyMessage = replyMessage;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public FwdMessages setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public FwdMessages setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    public Boolean getWasListened() {
        return this.wasListened;
    }
    
    public FwdMessages setWasListened(final Boolean wasListened) {
        this.wasListened = wasListened;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.peerId, this.attachments, this.updateTime, this.fromId, this.geo, this.fwdMessages, this.conversationMessageId, this.payload, this.replyMessage, this.wasListened, this.id, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FwdMessages fwdMessages = (FwdMessages)o;
        return Objects.equals(this.date, fwdMessages.date) && Objects.equals(this.attachments, fwdMessages.attachments) && Objects.equals(this.fromId, fwdMessages.fromId) && Objects.equals(this.wasListened, fwdMessages.wasListened) && Objects.equals(this.conversationMessageId, fwdMessages.conversationMessageId) && Objects.equals(this.peerId, fwdMessages.peerId) && Objects.equals(this.geo, fwdMessages.geo) && Objects.equals(this.updateTime, fwdMessages.updateTime) && Objects.equals(this.payload, fwdMessages.payload) && Objects.equals(fwdMessages, fwdMessages.fwdMessages) && Objects.equals(this.id, fwdMessages.id) && Objects.equals(this.text, fwdMessages.text) && Objects.equals(this.replyMessage, fwdMessages.replyMessage);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FwdMessages{");
        sb.append("date=").append(this.date);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", wasListened=").append(this.wasListened);
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append(", peerId=").append(this.peerId);
        sb.append(", geo=").append(this.geo);
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", payload='").append(this.payload).append("'");
        sb.append(", fwdMessages=").append(this.fwdMessages);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", replyMessage=").append(this.replyMessage);
        sb.append('}');
        return sb.toString();
    }
}
