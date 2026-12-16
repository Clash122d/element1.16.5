// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.StreamInputParams;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StartStreamingResponse implements Validable
{
    @SerializedName("access_key")
    @Required
    private String accessKey;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("stream")
    @Required
    private StreamInputParams stream;
    @SerializedName("video_id")
    @Required
    private Integer videoId;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public StartStreamingResponse setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public StartStreamingResponse setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public StartStreamingResponse setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public StartStreamingResponse setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public StartStreamingResponse setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public StreamInputParams getStream() {
        return this.stream;
    }
    
    public StartStreamingResponse setStream(final StreamInputParams stream) {
        this.stream = stream;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public StartStreamingResponse setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stream, this.accessKey, this.name, this.description, this.videoId, this.postId, this.ownerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StartStreamingResponse startStreamingResponse = (StartStreamingResponse)o;
        return Objects.equals(this.postId, startStreamingResponse.postId) && Objects.equals(this.stream, startStreamingResponse.stream) && Objects.equals(this.ownerId, startStreamingResponse.ownerId) && Objects.equals(this.accessKey, startStreamingResponse.accessKey) && Objects.equals(this.name, startStreamingResponse.name) && Objects.equals(this.description, startStreamingResponse.description) && Objects.equals(this.videoId, startStreamingResponse.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StartStreamingResponse{");
        sb.append("postId=").append(this.postId);
        sb.append(", stream=").append(this.stream);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
