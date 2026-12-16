// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.PropertyExists;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class VideoAlbumFull extends VideoAlbum implements Validable
{
    @SerializedName("can_delete")
    private BoolInt canDelete;
    @SerializedName("can_edit")
    private BoolInt canEdit;
    @SerializedName("can_upload")
    private BoolInt canUpload;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("image")
    private List<VideoImage> image;
    @SerializedName("image_blur")
    private PropertyExists imageBlur;
    @SerializedName("is_system")
    private PropertyExists isSystem;
    @SerializedName("updated_time")
    @Required
    private Integer updatedTime;
    
    public boolean canDelete() {
        return this.canDelete == BoolInt.YES;
    }
    
    public BoolInt getCanDelete() {
        return this.canDelete;
    }
    
    public boolean canEdit() {
        return this.canEdit == BoolInt.YES;
    }
    
    public BoolInt getCanEdit() {
        return this.canEdit;
    }
    
    public boolean canUpload() {
        return this.canUpload == BoolInt.YES;
    }
    
    public BoolInt getCanUpload() {
        return this.canUpload;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public VideoAlbumFull setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<VideoImage> getImage() {
        return this.image;
    }
    
    public VideoAlbumFull setImage(final List<VideoImage> image) {
        this.image = image;
        return this;
    }
    
    public boolean isImageBlur() {
        return this.imageBlur == PropertyExists.PROPERTY_EXISTS;
    }
    
    public boolean isSystem() {
        return this.isSystem == PropertyExists.PROPERTY_EXISTS;
    }
    
    public Integer getUpdatedTime() {
        return this.updatedTime;
    }
    
    public VideoAlbumFull setUpdatedTime(final Integer updatedTime) {
        this.updatedTime = updatedTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isSystem, this.image, this.updatedTime, this.imageBlur, this.canEdit, this.count, this.canDelete, this.canUpload);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoAlbumFull videoAlbumFull = (VideoAlbumFull)o;
        return Objects.equals(this.image, videoAlbumFull.image) && Objects.equals(this.isSystem, videoAlbumFull.isSystem) && Objects.equals(this.updatedTime, videoAlbumFull.updatedTime) && Objects.equals(this.imageBlur, videoAlbumFull.imageBlur) && Objects.equals(this.canDelete, videoAlbumFull.canDelete) && Objects.equals(this.count, videoAlbumFull.count) && Objects.equals(this.canEdit, videoAlbumFull.canEdit) && Objects.equals(this.canUpload, videoAlbumFull.canUpload);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoAlbumFull{");
        sb.append("image=").append(this.image);
        sb.append(", isSystem=").append(this.isSystem);
        sb.append(", updatedTime=").append(this.updatedTime);
        sb.append(", imageBlur=").append(this.imageBlur);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", count=").append(this.count);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", canUpload=").append(this.canUpload);
        sb.append('}');
        return sb.toString();
    }
}
