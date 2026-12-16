// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.Topic;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.DefaultOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetTopicsExtendedResponse implements Validable
{
    @SerializedName("can_add_topics")
    @Required
    private BoolInt canAddTopics;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("default_order")
    @Required
    private DefaultOrder defaultOrder;
    @SerializedName("groups")
    @Required
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<Topic> items;
    @SerializedName("profiles")
    @Required
    private List<UserFull> profiles;
    
    public boolean canAddTopics() {
        return this.canAddTopics == BoolInt.YES;
    }
    
    public BoolInt getCanAddTopics() {
        return this.canAddTopics;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetTopicsExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public DefaultOrder getDefaultOrder() {
        return this.defaultOrder;
    }
    
    public GetTopicsExtendedResponse setDefaultOrder(final DefaultOrder defaultOrder) {
        this.defaultOrder = defaultOrder;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetTopicsExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Topic> getItems() {
        return this.items;
    }
    
    public GetTopicsExtendedResponse setItems(final List<Topic> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetTopicsExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canAddTopics, this.defaultOrder, this.count, this.profiles, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetTopicsExtendedResponse getTopicsExtendedResponse = (GetTopicsExtendedResponse)o;
        return Objects.equals(this.canAddTopics, getTopicsExtendedResponse.canAddTopics) && Objects.equals(this.count, getTopicsExtendedResponse.count) && Objects.equals(this.profiles, getTopicsExtendedResponse.profiles) && Objects.equals(this.groups, getTopicsExtendedResponse.groups) && Objects.equals(this.items, getTopicsExtendedResponse.items) && Objects.equals(this.defaultOrder, getTopicsExtendedResponse.defaultOrder);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetTopicsExtendedResponse{");
        sb.append("canAddTopics=").append(this.canAddTopics);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append(", defaultOrder=").append(this.defaultOrder);
        sb.append('}');
        return sb.toString();
    }
}
