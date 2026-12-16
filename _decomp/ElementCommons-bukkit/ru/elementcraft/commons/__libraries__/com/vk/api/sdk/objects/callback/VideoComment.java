// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;

public class VideoComment extends WallComment implements Validable, CallbackEvent
{
    @SerializedName("video_owner_id")
    private Long videoOwnerId;
    
    public Long getVideoOwnerId() {
        return this.videoOwnerId;
    }
    
    public VideoComment setVideoOwnerId(final Long videoOwnerId) {
        this.videoOwnerId = videoOwnerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.videoOwnerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoComment videoComment = (VideoComment)o;
        return Objects.equals(this.videoOwnerId, videoComment.videoOwnerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoComment{");
        sb.append("videoOwnerId=").append(this.videoOwnerId);
        sb.append('}');
        return sb.toString();
    }
}
