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

public class WallCommentDelete implements Validable, CallbackEvent
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("post_id")
    @Required
    private Integer postId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getId() {
        return this.id;
    }
    
    public WallCommentDelete setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public WallCommentDelete setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public WallCommentDelete setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public WallCommentDelete setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postId, this.id, this.ownerId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallCommentDelete wallCommentDelete = (WallCommentDelete)o;
        return Objects.equals(this.postId, wallCommentDelete.postId) && Objects.equals(this.userId, wallCommentDelete.userId) && Objects.equals(this.ownerId, wallCommentDelete.ownerId) && Objects.equals(this.id, wallCommentDelete.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallCommentDelete{");
        sb.append("postId=").append(this.postId);
        sb.append(", userId=").append(this.userId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
