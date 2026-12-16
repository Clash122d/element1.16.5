// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemFriend extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("friends")
    private ItemFriendFriends friends;
    
    public ItemFriendFriends getFriends() {
        return this.friends;
    }
    
    public ItemFriend setFriends(final ItemFriendFriends friends) {
        this.friends = friends;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.friends);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemFriend itemFriend = (ItemFriend)o;
        return Objects.equals(this.friends, itemFriend.friends);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemFriend{");
        sb.append("friends=").append(this.friends);
        sb.append('}');
        return sb.toString();
    }
}
