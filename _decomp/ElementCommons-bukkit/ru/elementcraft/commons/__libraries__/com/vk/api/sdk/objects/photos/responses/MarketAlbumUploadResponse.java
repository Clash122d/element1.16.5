// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketAlbumUploadResponse implements Validable
{
    @SerializedName("gid")
    private Integer gid;
    @SerializedName("hash")
    private String hash;
    @SerializedName("photo")
    private String photo;
    @SerializedName("server")
    private Integer server;
    
    public Integer getGid() {
        return this.gid;
    }
    
    public MarketAlbumUploadResponse setGid(final Integer gid) {
        this.gid = gid;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public MarketAlbumUploadResponse setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public MarketAlbumUploadResponse setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public Integer getServer() {
        return this.server;
    }
    
    public MarketAlbumUploadResponse setServer(final Integer server) {
        this.server = server;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server, this.gid, this.photo, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketAlbumUploadResponse marketAlbumUploadResponse = (MarketAlbumUploadResponse)o;
        return Objects.equals(this.server, marketAlbumUploadResponse.server) && Objects.equals(this.gid, marketAlbumUploadResponse.gid) && Objects.equals(this.photo, marketAlbumUploadResponse.photo) && Objects.equals(this.hash, marketAlbumUploadResponse.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketAlbumUploadResponse{");
        sb.append("server=").append(this.server);
        sb.append(", gid=").append(this.gid);
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
