// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Likes implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("user_likes")
    private BoolInt userLikes;
    
    public Integer getCount() {
        return this.count;
    }
    
    public Likes setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public boolean isUserLikes() {
        return this.userLikes == BoolInt.YES;
    }
    
    public BoolInt getUserLikes() {
        return this.userLikes;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.userLikes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Likes likes = (Likes)o;
        return Objects.equals(this.userLikes, likes.userLikes) && Objects.equals(this.count, likes.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Likes{");
        sb.append("userLikes=").append(this.userLikes);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
