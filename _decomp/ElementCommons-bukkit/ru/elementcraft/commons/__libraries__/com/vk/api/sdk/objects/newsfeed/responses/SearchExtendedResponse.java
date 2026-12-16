// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<WallpostFull> items;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("suggested_queries")
    private List<String> suggestedQueries;
    @SerializedName("total_count")
    private Integer totalCount;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SearchExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public SearchExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<WallpostFull> getItems() {
        return this.items;
    }
    
    public SearchExtendedResponse setItems(final List<WallpostFull> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public SearchExtendedResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public SearchExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public List<String> getSuggestedQueries() {
        return this.suggestedQueries;
    }
    
    public SearchExtendedResponse setSuggestedQueries(final List<String> suggestedQueries) {
        this.suggestedQueries = suggestedQueries;
        return this;
    }
    
    public Integer getTotalCount() {
        return this.totalCount;
    }
    
    public SearchExtendedResponse setTotalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.suggestedQueries, this.count, this.profiles, this.groups, this.totalCount, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SearchExtendedResponse searchExtendedResponse = (SearchExtendedResponse)o;
        return Objects.equals(this.nextFrom, searchExtendedResponse.nextFrom) && Objects.equals(this.totalCount, searchExtendedResponse.totalCount) && Objects.equals(this.suggestedQueries, searchExtendedResponse.suggestedQueries) && Objects.equals(this.count, searchExtendedResponse.count) && Objects.equals(this.profiles, searchExtendedResponse.profiles) && Objects.equals(this.groups, searchExtendedResponse.groups) && Objects.equals(this.items, searchExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchExtendedResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", totalCount=").append(this.totalCount);
        sb.append(", suggestedQueries='").append(this.suggestedQueries).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
