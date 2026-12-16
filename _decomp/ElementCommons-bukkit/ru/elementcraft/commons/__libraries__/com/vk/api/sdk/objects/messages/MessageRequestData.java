// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageRequestData implements Validable
{
    @SerializedName("inviter_id")
    private Long inviterId;
    @SerializedName("request_date")
    private Integer requestDate;
    @SerializedName("status")
    private String status;
    
    public Long getInviterId() {
        return this.inviterId;
    }
    
    public MessageRequestData setInviterId(final Long inviterId) {
        this.inviterId = inviterId;
        return this;
    }
    
    public Integer getRequestDate() {
        return this.requestDate;
    }
    
    public MessageRequestData setRequestDate(final Integer requestDate) {
        this.requestDate = requestDate;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public MessageRequestData setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.inviterId, this.requestDate, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageRequestData messageRequestData = (MessageRequestData)o;
        return Objects.equals(this.inviterId, messageRequestData.inviterId) && Objects.equals(this.requestDate, messageRequestData.requestDate) && Objects.equals(this.status, messageRequestData.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageRequestData{");
        sb.append("inviterId=").append(this.inviterId);
        sb.append(", requestDate=").append(this.requestDate);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
