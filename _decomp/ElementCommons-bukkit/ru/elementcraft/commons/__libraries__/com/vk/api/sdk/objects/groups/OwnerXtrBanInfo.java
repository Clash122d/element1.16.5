// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.User;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OwnerXtrBanInfo implements Validable
{
    @SerializedName("ban_info")
    private BanInfo banInfo;
    @SerializedName("group")
    private Group group;
    @SerializedName("profile")
    private User profile;
    @SerializedName("type")
    private OwnerXtrBanInfoType type;
    
    public BanInfo getBanInfo() {
        return this.banInfo;
    }
    
    public OwnerXtrBanInfo setBanInfo(final BanInfo banInfo) {
        this.banInfo = banInfo;
        return this;
    }
    
    public Group getGroup() {
        return this.group;
    }
    
    public OwnerXtrBanInfo setGroup(final Group group) {
        this.group = group;
        return this;
    }
    
    public User getProfile() {
        return this.profile;
    }
    
    public OwnerXtrBanInfo setProfile(final User profile) {
        this.profile = profile;
        return this;
    }
    
    public OwnerXtrBanInfoType getType() {
        return this.type;
    }
    
    public OwnerXtrBanInfo setType(final OwnerXtrBanInfoType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.banInfo, this.profile, this.type, this.group);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OwnerXtrBanInfo ownerXtrBanInfo = (OwnerXtrBanInfo)o;
        return Objects.equals(this.profile, ownerXtrBanInfo.profile) && Objects.equals(this.type, ownerXtrBanInfo.type) && Objects.equals(this.banInfo, ownerXtrBanInfo.banInfo) && Objects.equals(this.group, ownerXtrBanInfo.group);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OwnerXtrBanInfo{");
        sb.append("profile=").append(this.profile);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", banInfo=").append(this.banInfo);
        sb.append(", group=").append(this.group);
        sb.append('}');
        return sb.toString();
    }
}
