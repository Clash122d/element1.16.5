// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LikeAddRemove implements Validable, CallbackEvent
{
    @SerializedName("liker_id")
    @Required
    private Long likerId;
    @SerializedName("object_id")
    @Required
    private Integer objectId;
    @SerializedName("object_owner_id")
    @Required
    private Long objectOwnerId;
    @SerializedName("object_type")
    @Required
    private LikeAddRemoveObjectType objectType;
    @SerializedName("post_id")
    @Required
    private Integer postId;
    @SerializedName("thread_reply_id")
    private Integer threadReplyId;
    
    public Long getLikerId() {
        return this.likerId;
    }
    
    public LikeAddRemove setLikerId(final Long likerId) {
        this.likerId = likerId;
        return this;
    }
    
    public Integer getObjectId() {
        return this.objectId;
    }
    
    public LikeAddRemove setObjectId(final Integer objectId) {
        this.objectId = objectId;
        return this;
    }
    
    public Long getObjectOwnerId() {
        return this.objectOwnerId;
    }
    
    public LikeAddRemove setObjectOwnerId(final Long objectOwnerId) {
        this.objectOwnerId = objectOwnerId;
        return this;
    }
    
    public LikeAddRemoveObjectType getObjectType() {
        return this.objectType;
    }
    
    public LikeAddRemove setObjectType(final LikeAddRemoveObjectType objectType) {
        this.objectType = objectType;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public LikeAddRemove setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getThreadReplyId() {
        return this.threadReplyId;
    }
    
    public LikeAddRemove setThreadReplyId(final Integer threadReplyId) {
        this.threadReplyId = threadReplyId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.likerId, this.objectOwnerId, this.postId, this.objectId, this.threadReplyId, this.objectType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LikeAddRemove likeAddRemove = (LikeAddRemove)o;
        return Objects.equals(this.threadReplyId, likeAddRemove.threadReplyId) && Objects.equals(this.postId, likeAddRemove.postId) && Objects.equals(this.objectType, likeAddRemove.objectType) && Objects.equals(this.likerId, likeAddRemove.likerId) && Objects.equals(this.objectOwnerId, likeAddRemove.objectOwnerId) && Objects.equals(this.objectId, likeAddRemove.objectId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LikeAddRemove{");
        sb.append("threadReplyId=").append(this.threadReplyId);
        sb.append(", postId=").append(this.postId);
        sb.append(", objectType='").append(this.objectType).append("'");
        sb.append(", likerId=").append(this.likerId);
        sb.append(", objectOwnerId=").append(this.objectOwnerId);
        sb.append(", objectId=").append(this.objectId);
        sb.append('}');
        return sb.toString();
    }
}
