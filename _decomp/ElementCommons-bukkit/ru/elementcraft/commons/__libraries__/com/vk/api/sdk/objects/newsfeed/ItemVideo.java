// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemVideo extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("video")
    private ItemVideoVideo video;
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public ItemVideo setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ItemVideo setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public ItemVideoVideo getVideo() {
        return this.video;
    }
    
    public ItemVideo setVideo(final ItemVideoVideo video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.carouselOffset, this.postId, this.video);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemVideo itemVideo = (ItemVideo)o;
        return Objects.equals(this.postId, itemVideo.postId) && Objects.equals(this.video, itemVideo.video) && Objects.equals(this.carouselOffset, itemVideo.carouselOffset);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemVideo{");
        sb.append("postId=").append(this.postId);
        sb.append(", video=").append(this.video);
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append('}');
        return sb.toString();
    }
}
