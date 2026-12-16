// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatRestrictions implements Validable
{
    @SerializedName("admins_promote_users")
    private Boolean adminsPromoteUsers;
    @SerializedName("only_admins_edit_info")
    private Boolean onlyAdminsEditInfo;
    @SerializedName("only_admins_edit_pin")
    private Boolean onlyAdminsEditPin;
    @SerializedName("only_admins_invite")
    private Boolean onlyAdminsInvite;
    @SerializedName("only_admins_kick")
    private Boolean onlyAdminsKick;
    
    public Boolean getAdminsPromoteUsers() {
        return this.adminsPromoteUsers;
    }
    
    public ChatRestrictions setAdminsPromoteUsers(final Boolean adminsPromoteUsers) {
        this.adminsPromoteUsers = adminsPromoteUsers;
        return this;
    }
    
    public Boolean getOnlyAdminsEditInfo() {
        return this.onlyAdminsEditInfo;
    }
    
    public ChatRestrictions setOnlyAdminsEditInfo(final Boolean onlyAdminsEditInfo) {
        this.onlyAdminsEditInfo = onlyAdminsEditInfo;
        return this;
    }
    
    public Boolean getOnlyAdminsEditPin() {
        return this.onlyAdminsEditPin;
    }
    
    public ChatRestrictions setOnlyAdminsEditPin(final Boolean onlyAdminsEditPin) {
        this.onlyAdminsEditPin = onlyAdminsEditPin;
        return this;
    }
    
    public Boolean getOnlyAdminsInvite() {
        return this.onlyAdminsInvite;
    }
    
    public ChatRestrictions setOnlyAdminsInvite(final Boolean onlyAdminsInvite) {
        this.onlyAdminsInvite = onlyAdminsInvite;
        return this;
    }
    
    public Boolean getOnlyAdminsKick() {
        return this.onlyAdminsKick;
    }
    
    public ChatRestrictions setOnlyAdminsKick(final Boolean onlyAdminsKick) {
        this.onlyAdminsKick = onlyAdminsKick;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.adminsPromoteUsers, this.onlyAdminsEditInfo, this.onlyAdminsKick, this.onlyAdminsEditPin, this.onlyAdminsInvite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatRestrictions chatRestrictions = (ChatRestrictions)o;
        return Objects.equals(this.adminsPromoteUsers, chatRestrictions.adminsPromoteUsers) && Objects.equals(this.onlyAdminsInvite, chatRestrictions.onlyAdminsInvite) && Objects.equals(this.onlyAdminsEditPin, chatRestrictions.onlyAdminsEditPin) && Objects.equals(this.onlyAdminsEditInfo, chatRestrictions.onlyAdminsEditInfo) && Objects.equals(this.onlyAdminsKick, chatRestrictions.onlyAdminsKick);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatRestrictions{");
        sb.append("adminsPromoteUsers=").append(this.adminsPromoteUsers);
        sb.append(", onlyAdminsInvite=").append(this.onlyAdminsInvite);
        sb.append(", onlyAdminsEditPin=").append(this.onlyAdminsEditPin);
        sb.append(", onlyAdminsEditInfo=").append(this.onlyAdminsEditInfo);
        sb.append(", onlyAdminsKick=").append(this.onlyAdminsKick);
        sb.append('}');
        return sb.toString();
    }
}
