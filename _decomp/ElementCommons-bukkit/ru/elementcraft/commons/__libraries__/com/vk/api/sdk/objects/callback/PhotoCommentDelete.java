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

public class PhotoCommentDelete implements Validable, CallbackEvent
{
    @SerializedName("deleter_id")
    @Required
    private Long deleterId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo_id")
    @Required
    private Integer photoId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getDeleterId() {
        return this.deleterId;
    }
    
    public PhotoCommentDelete setDeleterId(final Long deleterId) {
        this.deleterId = deleterId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PhotoCommentDelete setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PhotoCommentDelete setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPhotoId() {
        return this.photoId;
    }
    
    public PhotoCommentDelete setPhotoId(final Integer photoId) {
        this.photoId = photoId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public PhotoCommentDelete setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photoId, this.id, this.ownerId, this.deleterId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoCommentDelete photoCommentDelete = (PhotoCommentDelete)o;
        return Objects.equals(this.photoId, photoCommentDelete.photoId) && Objects.equals(this.userId, photoCommentDelete.userId) && Objects.equals(this.ownerId, photoCommentDelete.ownerId) && Objects.equals(this.deleterId, photoCommentDelete.deleterId) && Objects.equals(this.id, photoCommentDelete.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoCommentDelete{");
        sb.append("photoId=").append(this.photoId);
        sb.append(", userId=").append(this.userId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", deleterId=").append(this.deleterId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
