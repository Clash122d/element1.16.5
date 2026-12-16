// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserId;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemFriendFriends implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("items")
    private List<UserId> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public ItemFriendFriends setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<UserId> getItems() {
        return this.items;
    }
    
    public ItemFriendFriends setItems(final List<UserId> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemFriendFriends itemFriendFriends = (ItemFriendFriends)o;
        return Objects.equals(this.count, itemFriendFriends.count) && Objects.equals(this.items, itemFriendFriends.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemFriendFriends{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
