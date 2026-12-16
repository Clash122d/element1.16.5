// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut.DonatorSubscriptionInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSubscriptionsResponse implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("subscriptions")
    @Required
    private List<DonatorSubscriptionInfo> subscriptions;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetSubscriptionsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetSubscriptionsResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetSubscriptionsResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public List<DonatorSubscriptionInfo> getSubscriptions() {
        return this.subscriptions;
    }
    
    public GetSubscriptionsResponse setSubscriptions(final List<DonatorSubscriptionInfo> subscriptions) {
        this.subscriptions = subscriptions;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.subscriptions, this.count, this.profiles, this.groups);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSubscriptionsResponse getSubscriptionsResponse = (GetSubscriptionsResponse)o;
        return Objects.equals(this.subscriptions, getSubscriptionsResponse.subscriptions) && Objects.equals(this.count, getSubscriptionsResponse.count) && Objects.equals(this.profiles, getSubscriptionsResponse.profiles) && Objects.equals(this.groups, getSubscriptionsResponse.groups);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSubscriptionsResponse{");
        sb.append("subscriptions=").append(this.subscriptions);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append('}');
        return sb.toString();
    }
}
