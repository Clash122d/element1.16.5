// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoUploadResponse implements Validable
{
    @SerializedName("aid")
    private Integer aid;
    @SerializedName("hash")
    private String hash;
    @SerializedName("photo")
    private String photo;
    @SerializedName("photos_list")
    private String photosList;
    @SerializedName("server")
    private Integer server;
    
    public Integer getAid() {
        return this.aid;
    }
    
    public PhotoUploadResponse setAid(final Integer aid) {
        this.aid = aid;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public PhotoUploadResponse setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public PhotoUploadResponse setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public String getPhotosList() {
        return this.photosList;
    }
    
    public PhotoUploadResponse setPhotosList(final String photosList) {
        this.photosList = photosList;
        return this;
    }
    
    public Integer getServer() {
        return this.server;
    }
    
    public PhotoUploadResponse setServer(final Integer server) {
        this.server = server;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server, this.photo, this.photosList, this.aid, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoUploadResponse photoUploadResponse = (PhotoUploadResponse)o;
        return Objects.equals(this.server, photoUploadResponse.server) && Objects.equals(this.photo, photoUploadResponse.photo) && Objects.equals(this.photosList, photoUploadResponse.photosList) && Objects.equals(this.aid, photoUploadResponse.aid) && Objects.equals(this.hash, photoUploadResponse.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoUploadResponse{");
        sb.append("server=").append(this.server);
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", photosList='").append(this.photosList).append("'");
        sb.append(", aid=").append(this.aid);
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
