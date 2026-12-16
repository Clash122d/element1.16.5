// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ConversationMember implements Validable
{
    @SerializedName("can_kick")
    private Boolean canKick;
    @SerializedName("invited_by")
    private Long invitedBy;
    @SerializedName("is_admin")
    private Boolean isAdmin;
    @SerializedName("is_message_request")
    private Boolean isMessageRequest;
    @SerializedName("is_owner")
    private Boolean isOwner;
    @SerializedName("is_restricted_to_write")
    private Boolean isRestrictedToWrite;
    @SerializedName("join_date")
    private Integer joinDate;
    @SerializedName("member_id")
    @Required
    private Long memberId;
    @SerializedName("request_date")
    private Integer requestDate;
    
    public Boolean getCanKick() {
        return this.canKick;
    }
    
    public ConversationMember setCanKick(final Boolean canKick) {
        this.canKick = canKick;
        return this;
    }
    
    public Long getInvitedBy() {
        return this.invitedBy;
    }
    
    public ConversationMember setInvitedBy(final Long invitedBy) {
        this.invitedBy = invitedBy;
        return this;
    }
    
    public Boolean getIsAdmin() {
        return this.isAdmin;
    }
    
    public ConversationMember setIsAdmin(final Boolean isAdmin) {
        this.isAdmin = isAdmin;
        return this;
    }
    
    public Boolean getIsMessageRequest() {
        return this.isMessageRequest;
    }
    
    public ConversationMember setIsMessageRequest(final Boolean isMessageRequest) {
        this.isMessageRequest = isMessageRequest;
        return this;
    }
    
    public Boolean getIsOwner() {
        return this.isOwner;
    }
    
    public ConversationMember setIsOwner(final Boolean isOwner) {
        this.isOwner = isOwner;
        return this;
    }
    
    public Boolean getIsRestrictedToWrite() {
        return this.isRestrictedToWrite;
    }
    
    public ConversationMember setIsRestrictedToWrite(final Boolean isRestrictedToWrite) {
        this.isRestrictedToWrite = isRestrictedToWrite;
        return this;
    }
    
    public Integer getJoinDate() {
        return this.joinDate;
    }
    
    public ConversationMember setJoinDate(final Integer joinDate) {
        this.joinDate = joinDate;
        return this;
    }
    
    public Long getMemberId() {
        return this.memberId;
    }
    
    public ConversationMember setMemberId(final Long memberId) {
        this.memberId = memberId;
        return this;
    }
    
    public Integer getRequestDate() {
        return this.requestDate;
    }
    
    public ConversationMember setRequestDate(final Integer requestDate) {
        this.requestDate = requestDate;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isMessageRequest, this.joinDate, this.invitedBy, this.isOwner, this.canKick, this.isRestrictedToWrite, this.requestDate, this.isAdmin, this.memberId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConversationMember conversationMember = (ConversationMember)o;
        return Objects.equals(this.isAdmin, conversationMember.isAdmin) && Objects.equals(this.memberId, conversationMember.memberId) && Objects.equals(this.isOwner, conversationMember.isOwner) && Objects.equals(this.joinDate, conversationMember.joinDate) && Objects.equals(this.canKick, conversationMember.canKick) && Objects.equals(this.requestDate, conversationMember.requestDate) && Objects.equals(this.invitedBy, conversationMember.invitedBy) && Objects.equals(this.isMessageRequest, conversationMember.isMessageRequest) && Objects.equals(this.isRestrictedToWrite, conversationMember.isRestrictedToWrite);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ConversationMember{");
        sb.append("isAdmin=").append(this.isAdmin);
        sb.append(", memberId=").append(this.memberId);
        sb.append(", isOwner=").append(this.isOwner);
        sb.append(", joinDate=").append(this.joinDate);
        sb.append(", canKick=").append(this.canKick);
        sb.append(", requestDate=").append(this.requestDate);
        sb.append(", invitedBy=").append(this.invitedBy);
        sb.append(", isMessageRequest=").append(this.isMessageRequest);
        sb.append(", isRestrictedToWrite=").append(this.isRestrictedToWrite);
        sb.append('}');
        return sb.toString();
    }
}
