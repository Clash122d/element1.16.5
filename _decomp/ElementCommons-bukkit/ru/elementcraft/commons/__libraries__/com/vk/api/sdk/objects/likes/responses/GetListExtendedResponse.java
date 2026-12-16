// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SubscriptionsItem;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetListExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<JsonObject> items;
    @SerializedName("liked_by_author")
    private SubscriptionsItem likedByAuthor;
    @SerializedName("liked_by_group")
    private SubscriptionsItem likedByGroup;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetListExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<SubscriptionsItem> getItems() {
        return this.items.stream().map(item -> new GsonHolder().getGson().fromJson(item, SubscriptionsItem.class)).collect((Collector<? super Object, ?, List<SubscriptionsItem>>)Collectors.toList());
    }
    
    public SubscriptionsItem getLikedByAuthor() {
        return this.likedByAuthor;
    }
    
    public GetListExtendedResponse setLikedByAuthor(final SubscriptionsItem likedByAuthor) {
        this.likedByAuthor = likedByAuthor;
        return this;
    }
    
    public SubscriptionsItem getLikedByGroup() {
        return this.likedByGroup;
    }
    
    public GetListExtendedResponse setLikedByGroup(final SubscriptionsItem likedByGroup) {
        this.likedByGroup = likedByGroup;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.likedByGroup, this.count, this.items, this.likedByAuthor);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetListExtendedResponse getListExtendedResponse = (GetListExtendedResponse)o;
        return Objects.equals(this.likedByAuthor, getListExtendedResponse.likedByAuthor) && Objects.equals(this.count, getListExtendedResponse.count) && Objects.equals(this.likedByGroup, getListExtendedResponse.likedByGroup) && Objects.equals(this.items, getListExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetListExtendedResponse{");
        sb.append("likedByAuthor=").append(this.likedByAuthor);
        sb.append(", count=").append(this.count);
        sb.append(", likedByGroup=").append(this.likedByGroup);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
