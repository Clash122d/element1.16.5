// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.NewsfeedItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GenericResponse implements Validable
{
    @SerializedName("groups")
    @Required
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<JsonObject> items;
    @SerializedName("lives_items")
    private List<JsonObject> livesItems;
    @SerializedName("profiles")
    @Required
    private List<UserFull> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GenericResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<NewsfeedItem> getItems() {
        return this.items.stream().map(item -> new GsonHolder().getGson().fromJson(item, NewsfeedItem.class)).collect((Collector<? super Object, ?, List<NewsfeedItem>>)Collectors.toList());
    }
    
    public List<NewsfeedItem> getLivesItems() {
        return this.livesItems.stream().map(item -> new GsonHolder().getGson().fromJson(item, NewsfeedItem.class)).collect((Collector<? super Object, ?, List<NewsfeedItem>>)Collectors.toList());
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GenericResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups, this.livesItems, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GenericResponse genericResponse = (GenericResponse)o;
        return Objects.equals(this.profiles, genericResponse.profiles) && Objects.equals(this.groups, genericResponse.groups) && Objects.equals(this.livesItems, genericResponse.livesItems) && Objects.equals(this.items, genericResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GenericResponse{");
        sb.append("profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", livesItems=").append(this.livesItems);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
