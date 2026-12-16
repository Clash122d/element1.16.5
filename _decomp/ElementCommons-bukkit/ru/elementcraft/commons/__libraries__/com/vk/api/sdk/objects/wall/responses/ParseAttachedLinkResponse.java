// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.User;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ParseAttachedLinkResponse implements Validable
{
    @SerializedName("data")
    @Required
    private List<WallpostAttachment> data;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("profiles")
    private List<User> profiles;
    
    public List<WallpostAttachment> getData() {
        return this.data;
    }
    
    public ParseAttachedLinkResponse setData(final List<WallpostAttachment> data) {
        this.data = data;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public ParseAttachedLinkResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<User> getProfiles() {
        return this.profiles;
    }
    
    public ParseAttachedLinkResponse setProfiles(final List<User> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.data, this.profiles, this.groups);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ParseAttachedLinkResponse parseAttachedLinkResponse = (ParseAttachedLinkResponse)o;
        return Objects.equals(this.data, parseAttachedLinkResponse.data) && Objects.equals(this.profiles, parseAttachedLinkResponse.profiles) && Objects.equals(this.groups, parseAttachedLinkResponse.groups);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ParseAttachedLinkResponse{");
        sb.append("data=").append(this.data);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append('}');
        return sb.toString();
    }
}
