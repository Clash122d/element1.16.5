// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPhoto extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    @SerializedName("photos")
    private ItemPhotoPhotos photos;
    @SerializedName("post_id")
    private Integer postId;
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public ItemPhoto setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public ItemPhotoPhotos getPhotos() {
        return this.photos;
    }
    
    public ItemPhoto setPhotos(final ItemPhotoPhotos photos) {
        this.photos = photos;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ItemPhoto setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.carouselOffset, this.postId, this.photos);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPhoto itemPhoto = (ItemPhoto)o;
        return Objects.equals(this.postId, itemPhoto.postId) && Objects.equals(this.photos, itemPhoto.photos) && Objects.equals(this.carouselOffset, itemPhoto.carouselOffset);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPhoto{");
        sb.append("postId=").append(this.postId);
        sb.append(", photos=").append(this.photos);
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append('}');
        return sb.toString();
    }
}
