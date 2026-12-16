// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoIdResponse implements Validable
{
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("photo_id")
    @Required
    private Integer photoId;
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public PhotoIdResponse setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Integer getPhotoId() {
        return this.photoId;
    }
    
    public PhotoIdResponse setPhotoId(final Integer photoId) {
        this.photoId = photoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photoId, this.photo);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoIdResponse photoIdResponse = (PhotoIdResponse)o;
        return Objects.equals(this.photoId, photoIdResponse.photoId) && Objects.equals(this.photo, photoIdResponse.photo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoIdResponse{");
        sb.append("photoId=").append(this.photoId);
        sb.append(", photo=").append(this.photo);
        sb.append('}');
        return sb.toString();
    }
}
