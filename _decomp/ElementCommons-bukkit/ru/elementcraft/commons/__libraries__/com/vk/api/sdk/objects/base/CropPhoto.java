// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CropPhoto implements Validable
{
    @SerializedName("crop")
    @Required
    private CropPhotoCrop crop;
    @SerializedName("photo")
    @Required
    private Photo photo;
    @SerializedName("rect")
    @Required
    private CropPhotoRect rect;
    
    public CropPhotoCrop getCrop() {
        return this.crop;
    }
    
    public CropPhoto setCrop(final CropPhotoCrop crop) {
        this.crop = crop;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public CropPhoto setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public CropPhotoRect getRect() {
        return this.rect;
    }
    
    public CropPhoto setRect(final CropPhotoRect rect) {
        this.rect = rect;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rect, this.photo, this.crop);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CropPhoto cropPhoto = (CropPhoto)o;
        return Objects.equals(this.rect, cropPhoto.rect) && Objects.equals(this.photo, cropPhoto.photo) && Objects.equals(this.crop, cropPhoto.crop);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CropPhoto{");
        sb.append("rect=").append(this.rect);
        sb.append(", photo=").append(this.photo);
        sb.append(", crop=").append(this.crop);
        sb.append('}');
        return sb.toString();
    }
}
