// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RepostResponse implements Validable
{
    @SerializedName("likes_count")
    @Required
    private Integer likesCount;
    @SerializedName("mail_repost_count")
    private Integer mailRepostCount;
    @SerializedName("post_id")
    @Required
    private Integer postId;
    @SerializedName("reposts_count")
    @Required
    private Integer repostsCount;
    @SerializedName("success")
    @Required
    private Integer success;
    @SerializedName("wall_repost_count")
    private Integer wallRepostCount;
    
    public Integer getLikesCount() {
        return this.likesCount;
    }
    
    public RepostResponse setLikesCount(final Integer likesCount) {
        this.likesCount = likesCount;
        return this;
    }
    
    public Integer getMailRepostCount() {
        return this.mailRepostCount;
    }
    
    public RepostResponse setMailRepostCount(final Integer mailRepostCount) {
        this.mailRepostCount = mailRepostCount;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public RepostResponse setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getRepostsCount() {
        return this.repostsCount;
    }
    
    public RepostResponse setRepostsCount(final Integer repostsCount) {
        this.repostsCount = repostsCount;
        return this;
    }
    
    public Integer getSuccess() {
        return this.success;
    }
    
    public RepostResponse setSuccess(final Integer success) {
        this.success = success;
        return this;
    }
    
    public Integer getWallRepostCount() {
        return this.wallRepostCount;
    }
    
    public RepostResponse setWallRepostCount(final Integer wallRepostCount) {
        this.wallRepostCount = wallRepostCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.repostsCount, this.likesCount, this.mailRepostCount, this.wallRepostCount, this.success, this.postId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RepostResponse repostResponse = (RepostResponse)o;
        return Objects.equals(this.likesCount, repostResponse.likesCount) && Objects.equals(this.mailRepostCount, repostResponse.mailRepostCount) && Objects.equals(this.postId, repostResponse.postId) && Objects.equals(this.success, repostResponse.success) && Objects.equals(this.wallRepostCount, repostResponse.wallRepostCount) && Objects.equals(this.repostsCount, repostResponse.repostsCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RepostResponse{");
        sb.append("likesCount=").append(this.likesCount);
        sb.append(", mailRepostCount=").append(this.mailRepostCount);
        sb.append(", postId=").append(this.postId);
        sb.append(", success=").append(this.success);
        sb.append(", wallRepostCount=").append(this.wallRepostCount);
        sb.append(", repostsCount=").append(this.repostsCount);
        sb.append('}');
        return sb.toString();
    }
}
