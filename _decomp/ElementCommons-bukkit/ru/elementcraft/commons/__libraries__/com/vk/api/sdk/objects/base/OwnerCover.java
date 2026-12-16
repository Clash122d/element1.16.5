// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OwnerCover implements Validable
{
    @SerializedName("crop_params")
    private OwnerCoverCropParams cropParams;
    @SerializedName("enabled")
    @Required
    private BoolInt enabled;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("original_image")
    private Image originalImage;
    @SerializedName("photo_id")
    private Integer photoId;
    
    public OwnerCoverCropParams getCropParams() {
        return this.cropParams;
    }
    
    public OwnerCover setCropParams(final OwnerCoverCropParams cropParams) {
        this.cropParams = cropParams;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled == BoolInt.YES;
    }
    
    public BoolInt getEnabled() {
        return this.enabled;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public OwnerCover setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public Image getOriginalImage() {
        return this.originalImage;
    }
    
    public OwnerCover setOriginalImage(final Image originalImage) {
        this.originalImage = originalImage;
        return this;
    }
    
    public Integer getPhotoId() {
        return this.photoId;
    }
    
    public OwnerCover setPhotoId(final Integer photoId) {
        this.photoId = photoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images, this.photoId, this.cropParams, this.originalImage, this.enabled);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OwnerCover ownerCover = (OwnerCover)o;
        return Objects.equals(this.images, ownerCover.images) && Objects.equals(this.photoId, ownerCover.photoId) && Objects.equals(this.cropParams, ownerCover.cropParams) && Objects.equals(this.originalImage, ownerCover.originalImage) && Objects.equals(this.enabled, ownerCover.enabled);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OwnerCover{");
        sb.append("images=").append(this.images);
        sb.append(", photoId=").append(this.photoId);
        sb.append(", cropParams=").append(this.cropParams);
        sb.append(", originalImage=").append(this.originalImage);
        sb.append(", enabled=").append(this.enabled);
        sb.append('}');
        return sb.toString();
    }
}
