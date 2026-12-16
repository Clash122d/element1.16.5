// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveResult implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("description")
    private String description;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("title")
    private String title;
    @SerializedName("upload_url")
    private URI uploadUrl;
    @SerializedName("video_id")
    private Integer videoId;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public SaveResult setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public SaveResult setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public SaveResult setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public SaveResult setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getUploadUrl() {
        return this.uploadUrl;
    }
    
    public SaveResult setUploadUrl(final URI uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public SaveResult setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uploadUrl, this.accessKey, this.description, this.videoId, this.ownerId, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveResult saveResult = (SaveResult)o;
        return Objects.equals(this.ownerId, saveResult.ownerId) && Objects.equals(this.accessKey, saveResult.accessKey) && Objects.equals(this.description, saveResult.description) && Objects.equals(this.uploadUrl, saveResult.uploadUrl) && Objects.equals(this.title, saveResult.title) && Objects.equals(this.videoId, saveResult.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveResult{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append(", uploadUrl=").append(this.uploadUrl);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
