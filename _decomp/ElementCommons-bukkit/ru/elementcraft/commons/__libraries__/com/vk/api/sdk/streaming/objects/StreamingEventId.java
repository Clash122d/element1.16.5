// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingEventId
{
    @SerializedName("post_owner_id")
    private Integer postOwnerId;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("comment_id")
    private Integer commentId;
    @SerializedName("shared_post_owner_id")
    private Integer sharedPostOwnerId;
    @SerializedName("shared_post_id")
    private Integer sharedPostId;
    @SerializedName("topic_owner_id")
    private Integer topicOwnerId;
    @SerializedName("topic_id")
    private Integer topicId;
    @SerializedName("topic_post_id")
    private Integer topicPostId;
    
    public Integer getPostOwnerId() {
        return this.postOwnerId;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public Integer getCommentId() {
        return this.commentId;
    }
    
    public Integer getSharedPostOwnerId() {
        return this.sharedPostOwnerId;
    }
    
    public Integer getSharedPostId() {
        return this.sharedPostId;
    }
    
    public Integer getTopicOwnerId() {
        return this.topicOwnerId;
    }
    
    public Integer getTopicId() {
        return this.topicId;
    }
    
    public Integer getTopicPostId() {
        return this.topicPostId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingEventId that = (StreamingEventId)o;
        return Objects.equals(this.postOwnerId, that.postOwnerId) && Objects.equals(this.postId, that.postId) && Objects.equals(this.commentId, that.commentId) && Objects.equals(this.sharedPostOwnerId, that.sharedPostOwnerId) && Objects.equals(this.sharedPostId, that.sharedPostId) && Objects.equals(this.topicOwnerId, that.topicOwnerId) && Objects.equals(this.topicId, that.topicId) && Objects.equals(this.topicPostId, that.topicPostId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postOwnerId, this.postId, this.commentId, this.sharedPostOwnerId, this.sharedPostId, this.topicOwnerId, this.topicId, this.topicPostId);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingEventId{");
        sb.append("postOwnerId=").append(this.postOwnerId);
        sb.append(", postId=").append(this.postId);
        sb.append(", commentId=").append(this.commentId);
        sb.append(", sharedPostOwnerId=").append(this.sharedPostOwnerId);
        sb.append(", sharedPostId=").append(this.sharedPostId);
        sb.append(", topicOwnerId=").append(this.topicOwnerId);
        sb.append(", topicId=").append(this.topicId);
        sb.append(", topicPostId=").append(this.topicPostId);
        sb.append('}');
        return sb.toString();
    }
}
