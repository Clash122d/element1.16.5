// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoUpload implements Validable
{
    @SerializedName("album_id")
    @Required
    private Integer albumId;
    @SerializedName("fallback_upload_url")
    private URI fallbackUploadUrl;
    @SerializedName("group_id")
    private Long groupId;
    @SerializedName("upload_url")
    @Required
    private URI uploadUrl;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public PhotoUpload setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    public URI getFallbackUploadUrl() {
        return this.fallbackUploadUrl;
    }
    
    public PhotoUpload setFallbackUploadUrl(final URI fallbackUploadUrl) {
        this.fallbackUploadUrl = fallbackUploadUrl;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public PhotoUpload setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public URI getUploadUrl() {
        return this.uploadUrl;
    }
    
    public PhotoUpload setUploadUrl(final URI uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public PhotoUpload setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.fallbackUploadUrl, this.uploadUrl, this.groupId, this.albumId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoUpload photoUpload = (PhotoUpload)o;
        return Objects.equals(this.groupId, photoUpload.groupId) && Objects.equals(this.userId, photoUpload.userId) && Objects.equals(this.fallbackUploadUrl, photoUpload.fallbackUploadUrl) && Objects.equals(this.uploadUrl, photoUpload.uploadUrl) && Objects.equals(this.albumId, photoUpload.albumId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoUpload{");
        sb.append("groupId=").append(this.groupId);
        sb.append(", userId=").append(this.userId);
        sb.append(", fallbackUploadUrl=").append(this.fallbackUploadUrl);
        sb.append(", uploadUrl=").append(this.uploadUrl);
        sb.append(", albumId=").append(this.albumId);
        sb.append('}');
        return sb.toString();
    }
}
