// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveOwnerCoverPhotoResponse implements Validable
{
    @SerializedName("images")
    private List<Image> images;
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public SaveOwnerCoverPhotoResponse setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveOwnerCoverPhotoResponse saveOwnerCoverPhotoResponse = (SaveOwnerCoverPhotoResponse)o;
        return Objects.equals(this.images, saveOwnerCoverPhotoResponse.images);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveOwnerCoverPhotoResponse{");
        sb.append("images=").append(this.images);
        sb.append('}');
        return sb.toString();
    }
}
