// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.User;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications.NotificationItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Group;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.App;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetResponse implements Validable
{
    @SerializedName("apps")
    private List<App> apps;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<Group> groups;
    @SerializedName("items")
    @Required
    private List<NotificationItem> items;
    @SerializedName("last_viewed")
    private Integer lastViewed;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("photos")
    private List<Photo> photos;
    @SerializedName("profiles")
    private List<User> profiles;
    @SerializedName("ttl")
    private Integer ttl;
    @SerializedName("videos")
    private List<VideoFull> videos;
    
    public List<App> getApps() {
        return this.apps;
    }
    
    public GetResponse setApps(final List<App> apps) {
        this.apps = apps;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Group> getGroups() {
        return this.groups;
    }
    
    public GetResponse setGroups(final List<Group> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<NotificationItem> getItems() {
        return this.items;
    }
    
    public GetResponse setItems(final List<NotificationItem> items) {
        this.items = items;
        return this;
    }
    
    public Integer getLastViewed() {
        return this.lastViewed;
    }
    
    public GetResponse setLastViewed(final Integer lastViewed) {
        this.lastViewed = lastViewed;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<Photo> getPhotos() {
        return this.photos;
    }
    
    public GetResponse setPhotos(final List<Photo> photos) {
        this.photos = photos;
        return this;
    }
    
    public List<User> getProfiles() {
        return this.profiles;
    }
    
    public GetResponse setProfiles(final List<User> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public Integer getTtl() {
        return this.ttl;
    }
    
    public GetResponse setTtl(final Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    
    public List<VideoFull> getVideos() {
        return this.videos;
    }
    
    public GetResponse setVideos(final List<VideoFull> videos) {
        this.videos = videos;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastViewed, this.count, this.profiles, this.groups, this.videos, this.nextFrom, this.items, this.photos, this.ttl, this.apps);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetResponse getResponse = (GetResponse)o;
        return Objects.equals(this.nextFrom, getResponse.nextFrom) && Objects.equals(this.lastViewed, getResponse.lastViewed) && Objects.equals(this.count, getResponse.count) && Objects.equals(this.profiles, getResponse.profiles) && Objects.equals(this.groups, getResponse.groups) && Objects.equals(this.videos, getResponse.videos) && Objects.equals(this.items, getResponse.items) && Objects.equals(this.photos, getResponse.photos) && Objects.equals(this.ttl, getResponse.ttl) && Objects.equals(this.apps, getResponse.apps);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", lastViewed=").append(this.lastViewed);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", videos=").append(this.videos);
        sb.append(", items=").append(this.items);
        sb.append(", photos=").append(this.photos);
        sb.append(", ttl=").append(this.ttl);
        sb.append(", apps=").append(this.apps);
        sb.append('}');
        return sb.toString();
    }
}
