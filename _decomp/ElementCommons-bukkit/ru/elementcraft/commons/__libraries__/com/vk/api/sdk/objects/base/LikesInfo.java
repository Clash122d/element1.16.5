// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LikesInfo implements Validable
{
    @SerializedName("author_liked")
    private Boolean authorLiked;
    @SerializedName("can_like")
    @Required
    private BoolInt canLike;
    @SerializedName("can_like_as_author")
    private BoolInt canLikeAsAuthor;
    @SerializedName("can_like_by_group")
    private BoolInt canLikeByGroup;
    @SerializedName("can_publish")
    private BoolInt canPublish;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("group_liked")
    private Boolean groupLiked;
    @SerializedName("repost_disabled")
    private Boolean repostDisabled;
    @SerializedName("user_likes")
    @Required
    private BoolInt userLikes;
    
    public Boolean getAuthorLiked() {
        return this.authorLiked;
    }
    
    public LikesInfo setAuthorLiked(final Boolean authorLiked) {
        this.authorLiked = authorLiked;
        return this;
    }
    
    public boolean canLike() {
        return this.canLike == BoolInt.YES;
    }
    
    public BoolInt getCanLike() {
        return this.canLike;
    }
    
    public boolean canLikeAsAuthor() {
        return this.canLikeAsAuthor == BoolInt.YES;
    }
    
    public BoolInt getCanLikeAsAuthor() {
        return this.canLikeAsAuthor;
    }
    
    public boolean canLikeByGroup() {
        return this.canLikeByGroup == BoolInt.YES;
    }
    
    public BoolInt getCanLikeByGroup() {
        return this.canLikeByGroup;
    }
    
    public boolean canPublish() {
        return this.canPublish == BoolInt.YES;
    }
    
    public BoolInt getCanPublish() {
        return this.canPublish;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public LikesInfo setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Boolean getGroupLiked() {
        return this.groupLiked;
    }
    
    public LikesInfo setGroupLiked(final Boolean groupLiked) {
        this.groupLiked = groupLiked;
        return this;
    }
    
    public Boolean getRepostDisabled() {
        return this.repostDisabled;
    }
    
    public LikesInfo setRepostDisabled(final Boolean repostDisabled) {
        this.repostDisabled = repostDisabled;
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
        return Objects.hash(this.canLikeAsAuthor, this.authorLiked, this.canLike, this.canPublish, this.repostDisabled, this.count, this.canLikeByGroup, this.userLikes, this.groupLiked);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LikesInfo likesInfo = (LikesInfo)o;
        return Objects.equals(this.canLikeAsAuthor, likesInfo.canLikeAsAuthor) && Objects.equals(this.userLikes, likesInfo.userLikes) && Objects.equals(this.canPublish, likesInfo.canPublish) && Objects.equals(this.canLike, likesInfo.canLike) && Objects.equals(this.repostDisabled, likesInfo.repostDisabled) && Objects.equals(this.canLikeByGroup, likesInfo.canLikeByGroup) && Objects.equals(this.count, likesInfo.count) && Objects.equals(this.groupLiked, likesInfo.groupLiked) && Objects.equals(this.authorLiked, likesInfo.authorLiked);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LikesInfo{");
        sb.append("canLikeAsAuthor=").append(this.canLikeAsAuthor);
        sb.append(", userLikes=").append(this.userLikes);
        sb.append(", canPublish=").append(this.canPublish);
        sb.append(", canLike=").append(this.canLike);
        sb.append(", repostDisabled=").append(this.repostDisabled);
        sb.append(", canLikeByGroup=").append(this.canLikeByGroup);
        sb.append(", count=").append(this.count);
        sb.append(", groupLiked=").append(this.groupLiked);
        sb.append(", authorLiked=").append(this.authorLiked);
        sb.append('}');
        return sb.toString();
    }
}
