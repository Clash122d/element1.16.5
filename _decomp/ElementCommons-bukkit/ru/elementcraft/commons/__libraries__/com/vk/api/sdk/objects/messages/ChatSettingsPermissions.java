// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatSettingsPermissions implements Validable
{
    @SerializedName("call")
    private ChatSettingsPermissionsCall call;
    @SerializedName("change_admins")
    private ChatSettingsPermissionsChangeAdmins changeAdmins;
    @SerializedName("change_info")
    private ChatSettingsPermissionsChangeInfo changeInfo;
    @SerializedName("change_pin")
    private ChatSettingsPermissionsChangePin changePin;
    @SerializedName("invite")
    private ChatSettingsPermissionsInvite invite;
    @SerializedName("see_invite_link")
    private ChatSettingsPermissionsSeeInviteLink seeInviteLink;
    @SerializedName("use_mass_mentions")
    private ChatSettingsPermissionsUseMassMentions useMassMentions;
    
    public ChatSettingsPermissionsCall getCall() {
        return this.call;
    }
    
    public ChatSettingsPermissions setCall(final ChatSettingsPermissionsCall call) {
        this.call = call;
        return this;
    }
    
    public ChatSettingsPermissionsChangeAdmins getChangeAdmins() {
        return this.changeAdmins;
    }
    
    public ChatSettingsPermissions setChangeAdmins(final ChatSettingsPermissionsChangeAdmins changeAdmins) {
        this.changeAdmins = changeAdmins;
        return this;
    }
    
    public ChatSettingsPermissionsChangeInfo getChangeInfo() {
        return this.changeInfo;
    }
    
    public ChatSettingsPermissions setChangeInfo(final ChatSettingsPermissionsChangeInfo changeInfo) {
        this.changeInfo = changeInfo;
        return this;
    }
    
    public ChatSettingsPermissionsChangePin getChangePin() {
        return this.changePin;
    }
    
    public ChatSettingsPermissions setChangePin(final ChatSettingsPermissionsChangePin changePin) {
        this.changePin = changePin;
        return this;
    }
    
    public ChatSettingsPermissionsInvite getInvite() {
        return this.invite;
    }
    
    public ChatSettingsPermissions setInvite(final ChatSettingsPermissionsInvite invite) {
        this.invite = invite;
        return this;
    }
    
    public ChatSettingsPermissionsSeeInviteLink getSeeInviteLink() {
        return this.seeInviteLink;
    }
    
    public ChatSettingsPermissions setSeeInviteLink(final ChatSettingsPermissionsSeeInviteLink seeInviteLink) {
        this.seeInviteLink = seeInviteLink;
        return this;
    }
    
    public ChatSettingsPermissionsUseMassMentions getUseMassMentions() {
        return this.useMassMentions;
    }
    
    public ChatSettingsPermissions setUseMassMentions(final ChatSettingsPermissionsUseMassMentions useMassMentions) {
        this.useMassMentions = useMassMentions;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.call, this.changeAdmins, this.useMassMentions, this.seeInviteLink, this.changeInfo, this.changePin, this.invite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatSettingsPermissions chatSettingsPermissions = (ChatSettingsPermissions)o;
        return Objects.equals(this.call, chatSettingsPermissions.call) && Objects.equals(this.changeInfo, chatSettingsPermissions.changeInfo) && Objects.equals(this.useMassMentions, chatSettingsPermissions.useMassMentions) && Objects.equals(this.changePin, chatSettingsPermissions.changePin) && Objects.equals(this.changeAdmins, chatSettingsPermissions.changeAdmins) && Objects.equals(this.invite, chatSettingsPermissions.invite) && Objects.equals(this.seeInviteLink, chatSettingsPermissions.seeInviteLink);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatSettingsPermissions{");
        sb.append("call='").append(this.call).append("'");
        sb.append(", changeInfo='").append(this.changeInfo).append("'");
        sb.append(", useMassMentions='").append(this.useMassMentions).append("'");
        sb.append(", changePin='").append(this.changePin).append("'");
        sb.append(", changeAdmins='").append(this.changeAdmins).append("'");
        sb.append(", invite='").append(this.invite).append("'");
        sb.append(", seeInviteLink='").append(this.seeInviteLink).append("'");
        sb.append('}');
        return sb.toString();
    }
}
