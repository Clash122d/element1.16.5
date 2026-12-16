// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPhotoTag extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    @SerializedName("photo_tags")
    private ItemPhotoTagPhotoTags photoTags;
    @SerializedName("post_id")
    private Integer postId;
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public ItemPhotoTag setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public ItemPhotoTagPhotoTags getPhotoTags() {
        return this.photoTags;
    }
    
    public ItemPhotoTag setPhotoTags(final ItemPhotoTagPhotoTags photoTags) {
        this.photoTags = photoTags;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ItemPhotoTag setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.carouselOffset, this.postId, this.photoTags);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPhotoTag itemPhotoTag = (ItemPhotoTag)o;
        return Objects.equals(this.postId, itemPhotoTag.postId) && Objects.equals(this.photoTags, itemPhotoTag.photoTags) && Objects.equals(this.carouselOffset, itemPhotoTag.carouselOffset);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPhotoTag{");
        sb.append("postId=").append(this.postId);
        sb.append(", photoTags=").append(this.photoTags);
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append('}');
        return sb.toString();
    }
}
