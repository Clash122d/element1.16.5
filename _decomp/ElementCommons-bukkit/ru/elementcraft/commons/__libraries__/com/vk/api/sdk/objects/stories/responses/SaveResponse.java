// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.User;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.Story;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<Story> items;
    @SerializedName("profiles")
    private List<User> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SaveResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public SaveResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Story> getItems() {
        return this.items;
    }
    
    public SaveResponse setItems(final List<Story> items) {
        this.items = items;
        return this;
    }
    
    public List<User> getProfiles() {
        return this.profiles;
    }
    
    public SaveResponse setProfiles(final List<User> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveResponse saveResponse = (SaveResponse)o;
        return Objects.equals(this.count, saveResponse.count) && Objects.equals(this.profiles, saveResponse.profiles) && Objects.equals(this.groups, saveResponse.groups) && Objects.equals(this.items, saveResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
