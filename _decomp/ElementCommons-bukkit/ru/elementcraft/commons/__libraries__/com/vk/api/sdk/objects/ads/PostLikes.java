// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostLikes implements Validable
{
    @SerializedName("can_like")
    private Integer canLike;
    @SerializedName("count")
    private Integer count;
    @SerializedName("user_likes")
    private Integer userLikes;
    
    public Integer getCanLike() {
        return this.canLike;
    }
    
    public PostLikes setCanLike(final Integer canLike) {
        this.canLike = canLike;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public PostLikes setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getUserLikes() {
        return this.userLikes;
    }
    
    public PostLikes setUserLikes(final Integer userLikes) {
        this.userLikes = userLikes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canLike, this.count, this.userLikes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostLikes postLikes = (PostLikes)o;
        return Objects.equals(this.userLikes, postLikes.userLikes) && Objects.equals(this.canLike, postLikes.canLike) && Objects.equals(this.count, postLikes.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostLikes{");
        sb.append("userLikes=").append(this.userLikes);
        sb.append(", canLike=").append(this.canLike);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
