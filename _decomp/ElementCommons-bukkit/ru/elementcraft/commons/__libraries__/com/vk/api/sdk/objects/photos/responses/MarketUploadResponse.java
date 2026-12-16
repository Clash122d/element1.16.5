// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketUploadResponse implements Validable
{
    @SerializedName("crop_data")
    private String cropData;
    @SerializedName("crop_hash")
    private String cropHash;
    @SerializedName("group_id")
    private Long groupId;
    @SerializedName("hash")
    private String hash;
    @SerializedName("photo")
    private String photo;
    @SerializedName("server")
    private Integer server;
    
    public String getCropData() {
        return this.cropData;
    }
    
    public MarketUploadResponse setCropData(final String cropData) {
        this.cropData = cropData;
        return this;
    }
    
    public String getCropHash() {
        return this.cropHash;
    }
    
    public MarketUploadResponse setCropHash(final String cropHash) {
        this.cropHash = cropHash;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public MarketUploadResponse setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public MarketUploadResponse setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public MarketUploadResponse setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public Integer getServer() {
        return this.server;
    }
    
    public MarketUploadResponse setServer(final Integer server) {
        this.server = server;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server, this.cropData, this.groupId, this.photo, this.hash, this.cropHash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketUploadResponse marketUploadResponse = (MarketUploadResponse)o;
        return Objects.equals(this.cropData, marketUploadResponse.cropData) && Objects.equals(this.server, marketUploadResponse.server) && Objects.equals(this.groupId, marketUploadResponse.groupId) && Objects.equals(this.cropHash, marketUploadResponse.cropHash) && Objects.equals(this.photo, marketUploadResponse.photo) && Objects.equals(this.hash, marketUploadResponse.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketUploadResponse{");
        sb.append("cropData='").append(this.cropData).append("'");
        sb.append(", server=").append(this.server);
        sb.append(", groupId=").append(this.groupId);
        sb.append(", cropHash='").append(this.cropHash).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
