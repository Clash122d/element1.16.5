// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StickerNew implements Validable
{
    @SerializedName("animation_url")
    private URI animationUrl;
    @SerializedName("animations")
    private List<StickerAnimation> animations;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("images_with_background")
    private List<Image> imagesWithBackground;
    @SerializedName("inner_type")
    @Required
    private StickerNewInnerType innerType;
    @SerializedName("is_allowed")
    private Boolean isAllowed;
    @SerializedName("product_id")
    private Integer productId;
    @SerializedName("sticker_id")
    private Integer stickerId;
    
    public URI getAnimationUrl() {
        return this.animationUrl;
    }
    
    public StickerNew setAnimationUrl(final URI animationUrl) {
        this.animationUrl = animationUrl;
        return this;
    }
    
    public List<StickerAnimation> getAnimations() {
        return this.animations;
    }
    
    public StickerNew setAnimations(final List<StickerAnimation> animations) {
        this.animations = animations;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public StickerNew setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public List<Image> getImagesWithBackground() {
        return this.imagesWithBackground;
    }
    
    public StickerNew setImagesWithBackground(final List<Image> imagesWithBackground) {
        this.imagesWithBackground = imagesWithBackground;
        return this;
    }
    
    public StickerNewInnerType getInnerType() {
        return this.innerType;
    }
    
    public StickerNew setInnerType(final StickerNewInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public Boolean getIsAllowed() {
        return this.isAllowed;
    }
    
    public StickerNew setIsAllowed(final Boolean isAllowed) {
        this.isAllowed = isAllowed;
        return this;
    }
    
    public Integer getProductId() {
        return this.productId;
    }
    
    public StickerNew setProductId(final Integer productId) {
        this.productId = productId;
        return this;
    }
    
    public Integer getStickerId() {
        return this.stickerId;
    }
    
    public StickerNew setStickerId(final Integer stickerId) {
        this.stickerId = stickerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isAllowed, this.images, this.animationUrl, this.productId, this.animations, this.innerType, this.imagesWithBackground, this.stickerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StickerNew stickerNew = (StickerNew)o;
        return Objects.equals(this.animationUrl, stickerNew.animationUrl) && Objects.equals(this.images, stickerNew.images) && Objects.equals(this.stickerId, stickerNew.stickerId) && Objects.equals(this.innerType, stickerNew.innerType) && Objects.equals(this.animations, stickerNew.animations) && Objects.equals(this.productId, stickerNew.productId) && Objects.equals(this.isAllowed, stickerNew.isAllowed) && Objects.equals(this.imagesWithBackground, stickerNew.imagesWithBackground);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StickerNew{");
        sb.append("animationUrl=").append(this.animationUrl);
        sb.append(", images=").append(this.images);
        sb.append(", stickerId=").append(this.stickerId);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", animations=").append(this.animations);
        sb.append(", productId=").append(this.productId);
        sb.append(", isAllowed=").append(this.isAllowed);
        sb.append(", imagesWithBackground=").append(this.imagesWithBackground);
        sb.append('}');
        return sb.toString();
    }
}
