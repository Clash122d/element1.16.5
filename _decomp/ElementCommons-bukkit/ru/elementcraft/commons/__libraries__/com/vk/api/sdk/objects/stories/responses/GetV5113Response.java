// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.FeedItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetV5113Response implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<FeedItem> items;
    @SerializedName("need_upload_screen")
    private Boolean needUploadScreen;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("track_code")
    private String trackCode;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetV5113Response setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetV5113Response setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<FeedItem> getItems() {
        return this.items;
    }
    
    public GetV5113Response setItems(final List<FeedItem> items) {
        this.items = items;
        return this;
    }
    
    public Boolean getNeedUploadScreen() {
        return this.needUploadScreen;
    }
    
    public GetV5113Response setNeedUploadScreen(final Boolean needUploadScreen) {
        this.needUploadScreen = needUploadScreen;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetV5113Response setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetV5113Response setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public GetV5113Response setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trackCode, this.count, this.profiles, this.needUploadScreen, this.groups, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetV5113Response getV5113Response = (GetV5113Response)o;
        return Objects.equals(this.nextFrom, getV5113Response.nextFrom) && Objects.equals(this.count, getV5113Response.count) && Objects.equals(this.profiles, getV5113Response.profiles) && Objects.equals(this.groups, getV5113Response.groups) && Objects.equals(this.trackCode, getV5113Response.trackCode) && Objects.equals(this.needUploadScreen, getV5113Response.needUploadScreen) && Objects.equals(this.items, getV5113Response.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetV5113Response{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", needUploadScreen=").append(this.needUploadScreen);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
