// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UploadResponse implements Validable
{
    @SerializedName("size")
    private Integer size;
    @SerializedName("video_id")
    private Integer videoId;
    
    public Integer getSize() {
        return this.size;
    }
    
    public UploadResponse setSize(final Integer size) {
        this.size = size;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public UploadResponse setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.size, this.videoId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UploadResponse uploadResponse = (UploadResponse)o;
        return Objects.equals(this.size, uploadResponse.size) && Objects.equals(this.videoId, uploadResponse.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UploadResponse{");
        sb.append("size=").append(this.size);
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
