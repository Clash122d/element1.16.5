// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ChatPreview;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetChatPreviewResponse implements Validable
{
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("preview")
    private ChatPreview preview;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetChatPreviewResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public ChatPreview getPreview() {
        return this.preview;
    }
    
    public GetChatPreviewResponse setPreview(final ChatPreview preview) {
        this.preview = preview;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetChatPreviewResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.preview, this.profiles, this.groups);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetChatPreviewResponse getChatPreviewResponse = (GetChatPreviewResponse)o;
        return Objects.equals(this.preview, getChatPreviewResponse.preview) && Objects.equals(this.profiles, getChatPreviewResponse.profiles) && Objects.equals(this.groups, getChatPreviewResponse.groups);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetChatPreviewResponse{");
        sb.append("preview=").append(this.preview);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append('}');
        return sb.toString();
    }
}
