// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatSettingsAcl implements Validable
{
    @SerializedName("can_call")
    @Required
    private Boolean canCall;
    @SerializedName("can_change_info")
    @Required
    private Boolean canChangeInfo;
    @SerializedName("can_change_invite_link")
    @Required
    private Boolean canChangeInviteLink;
    @SerializedName("can_change_pin")
    @Required
    private Boolean canChangePin;
    @SerializedName("can_change_service_type")
    private Boolean canChangeServiceType;
    @SerializedName("can_copy_chat")
    @Required
    private Boolean canCopyChat;
    @SerializedName("can_invite")
    @Required
    private Boolean canInvite;
    @SerializedName("can_moderate")
    @Required
    private Boolean canModerate;
    @SerializedName("can_promote_users")
    @Required
    private Boolean canPromoteUsers;
    @SerializedName("can_see_invite_link")
    @Required
    private Boolean canSeeInviteLink;
    @SerializedName("can_use_mass_mentions")
    @Required
    private Boolean canUseMassMentions;
    
    public Boolean getCanCall() {
        return this.canCall;
    }
    
    public ChatSettingsAcl setCanCall(final Boolean canCall) {
        this.canCall = canCall;
        return this;
    }
    
    public Boolean getCanChangeInfo() {
        return this.canChangeInfo;
    }
    
    public ChatSettingsAcl setCanChangeInfo(final Boolean canChangeInfo) {
        this.canChangeInfo = canChangeInfo;
        return this;
    }
    
    public Boolean getCanChangeInviteLink() {
        return this.canChangeInviteLink;
    }
    
    public ChatSettingsAcl setCanChangeInviteLink(final Boolean canChangeInviteLink) {
        this.canChangeInviteLink = canChangeInviteLink;
        return this;
    }
    
    public Boolean getCanChangePin() {
        return this.canChangePin;
    }
    
    public ChatSettingsAcl setCanChangePin(final Boolean canChangePin) {
        this.canChangePin = canChangePin;
        return this;
    }
    
    public Boolean getCanChangeServiceType() {
        return this.canChangeServiceType;
    }
    
    public ChatSettingsAcl setCanChangeServiceType(final Boolean canChangeServiceType) {
        this.canChangeServiceType = canChangeServiceType;
        return this;
    }
    
    public Boolean getCanCopyChat() {
        return this.canCopyChat;
    }
    
    public ChatSettingsAcl setCanCopyChat(final Boolean canCopyChat) {
        this.canCopyChat = canCopyChat;
        return this;
    }
    
    public Boolean getCanInvite() {
        return this.canInvite;
    }
    
    public ChatSettingsAcl setCanInvite(final Boolean canInvite) {
        this.canInvite = canInvite;
        return this;
    }
    
    public Boolean getCanModerate() {
        return this.canModerate;
    }
    
    public ChatSettingsAcl setCanModerate(final Boolean canModerate) {
        this.canModerate = canModerate;
        return this;
    }
    
    public Boolean getCanPromoteUsers() {
        return this.canPromoteUsers;
    }
    
    public ChatSettingsAcl setCanPromoteUsers(final Boolean canPromoteUsers) {
        this.canPromoteUsers = canPromoteUsers;
        return this;
    }
    
    public Boolean getCanSeeInviteLink() {
        return this.canSeeInviteLink;
    }
    
    public ChatSettingsAcl setCanSeeInviteLink(final Boolean canSeeInviteLink) {
        this.canSeeInviteLink = canSeeInviteLink;
        return this;
    }
    
    public Boolean getCanUseMassMentions() {
        return this.canUseMassMentions;
    }
    
    public ChatSettingsAcl setCanUseMassMentions(final Boolean canUseMassMentions) {
        this.canUseMassMentions = canUseMassMentions;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canPromoteUsers, this.canCall, this.canInvite, this.canChangeInfo, this.canModerate, this.canUseMassMentions, this.canChangeInviteLink, this.canSeeInviteLink, this.canCopyChat, this.canChangePin, this.canChangeServiceType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatSettingsAcl chatSettingsAcl = (ChatSettingsAcl)o;
        return Objects.equals(this.canChangeInviteLink, chatSettingsAcl.canChangeInviteLink) && Objects.equals(this.canInvite, chatSettingsAcl.canInvite) && Objects.equals(this.canSeeInviteLink, chatSettingsAcl.canSeeInviteLink) && Objects.equals(this.canCall, chatSettingsAcl.canCall) && Objects.equals(this.canChangeInfo, chatSettingsAcl.canChangeInfo) && Objects.equals(this.canCopyChat, chatSettingsAcl.canCopyChat) && Objects.equals(this.canChangePin, chatSettingsAcl.canChangePin) && Objects.equals(this.canChangeServiceType, chatSettingsAcl.canChangeServiceType) && Objects.equals(this.canModerate, chatSettingsAcl.canModerate) && Objects.equals(this.canUseMassMentions, chatSettingsAcl.canUseMassMentions) && Objects.equals(this.canPromoteUsers, chatSettingsAcl.canPromoteUsers);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatSettingsAcl{");
        sb.append("canChangeInviteLink=").append(this.canChangeInviteLink);
        sb.append(", canInvite=").append(this.canInvite);
        sb.append(", canSeeInviteLink=").append(this.canSeeInviteLink);
        sb.append(", canCall=").append(this.canCall);
        sb.append(", canChangeInfo=").append(this.canChangeInfo);
        sb.append(", canCopyChat=").append(this.canCopyChat);
        sb.append(", canChangePin=").append(this.canChangePin);
        sb.append(", canChangeServiceType=").append(this.canChangeServiceType);
        sb.append(", canModerate=").append(this.canModerate);
        sb.append(", canUseMassMentions=").append(this.canUseMassMentions);
        sb.append(", canPromoteUsers=").append(this.canPromoteUsers);
        sb.append('}');
        return sb.toString();
    }
}
