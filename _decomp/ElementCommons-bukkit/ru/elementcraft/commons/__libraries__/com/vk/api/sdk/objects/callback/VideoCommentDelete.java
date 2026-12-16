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

public class VideoCommentDelete implements Validable, CallbackEvent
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
    @SerializedName("video_id")
    @Required
    private Integer videoId;
    
    public Long getDeleterId() {
        return this.deleterId;
    }
    
    public VideoCommentDelete setDeleterId(final Long deleterId) {
        this.deleterId = deleterId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public VideoCommentDelete setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public VideoCommentDelete setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public VideoCommentDelete setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.videoId, this.id, this.ownerId, this.deleterId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoCommentDelete videoCommentDelete = (VideoCommentDelete)o;
        return Objects.equals(this.ownerId, videoCommentDelete.ownerId) && Objects.equals(this.deleterId, videoCommentDelete.deleterId) && Objects.equals(this.id, videoCommentDelete.id) && Objects.equals(this.videoId, videoCommentDelete.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoCommentDelete{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", deleterId=").append(this.deleterId);
        sb.append(", id=").append(this.id);
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
