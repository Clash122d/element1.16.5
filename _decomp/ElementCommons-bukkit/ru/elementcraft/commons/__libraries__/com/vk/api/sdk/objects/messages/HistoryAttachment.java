// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class HistoryAttachment implements Validable
{
    @SerializedName("attachment")
    @Required
    private HistoryMessageAttachment attachment;
    @SerializedName("cmid")
    @Required
    private Integer cmid;
    @SerializedName("date")
    @Required
    private Long date;
    @SerializedName("forward_level")
    private Integer forwardLevel;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("message_expire_ttl")
    private Integer messageExpireTtl;
    @SerializedName("message_id")
    @Required
    private Integer messageId;
    @SerializedName("position")
    private Integer position;
    @SerializedName("was_listened")
    private Boolean wasListened;
    
    public HistoryMessageAttachment getAttachment() {
        return this.attachment;
    }
    
    public HistoryAttachment setAttachment(final HistoryMessageAttachment attachment) {
        this.attachment = attachment;
        return this;
    }
    
    public Integer getCmid() {
        return this.cmid;
    }
    
    public HistoryAttachment setCmid(final Integer cmid) {
        this.cmid = cmid;
        return this;
    }
    
    public Long getDate() {
        return this.date;
    }
    
    public HistoryAttachment setDate(final Long date) {
        this.date = date;
        return this;
    }
    
    public Integer getForwardLevel() {
        return this.forwardLevel;
    }
    
    public HistoryAttachment setForwardLevel(final Integer forwardLevel) {
        this.forwardLevel = forwardLevel;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public HistoryAttachment setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Integer getMessageExpireTtl() {
        return this.messageExpireTtl;
    }
    
    public HistoryAttachment setMessageExpireTtl(final Integer messageExpireTtl) {
        this.messageExpireTtl = messageExpireTtl;
        return this;
    }
    
    public Integer getMessageId() {
        return this.messageId;
    }
    
    public HistoryAttachment setMessageId(final Integer messageId) {
        this.messageId = messageId;
        return this;
    }
    
    public Integer getPosition() {
        return this.position;
    }
    
    public HistoryAttachment setPosition(final Integer position) {
        this.position = position;
        return this;
    }
    
    public Boolean getWasListened() {
        return this.wasListened;
    }
    
    public HistoryAttachment setWasListened(final Boolean wasListened) {
        this.wasListened = wasListened;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.attachment, this.messageExpireTtl, this.wasListened, this.messageId, this.cmid, this.position, this.fromId, this.forwardLevel);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HistoryAttachment historyAttachment = (HistoryAttachment)o;
        return Objects.equals(this.date, historyAttachment.date) && Objects.equals(this.fromId, historyAttachment.fromId) && Objects.equals(this.attachment, historyAttachment.attachment) && Objects.equals(this.messageExpireTtl, historyAttachment.messageExpireTtl) && Objects.equals(this.wasListened, historyAttachment.wasListened) && Objects.equals(this.messageId, historyAttachment.messageId) && Objects.equals(this.cmid, historyAttachment.cmid) && Objects.equals(this.position, historyAttachment.position) && Objects.equals(this.forwardLevel, historyAttachment.forwardLevel);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("HistoryAttachment{");
        sb.append("date=").append(this.date);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", attachment=").append(this.attachment);
        sb.append(", messageExpireTtl=").append(this.messageExpireTtl);
        sb.append(", wasListened=").append(this.wasListened);
        sb.append(", messageId=").append(this.messageId);
        sb.append(", cmid=").append(this.cmid);
        sb.append(", position=").append(this.position);
        sb.append(", forwardLevel=").append(this.forwardLevel);
        sb.append('}');
        return sb.toString();
    }
}
