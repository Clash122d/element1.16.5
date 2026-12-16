// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.PhotoSizesType;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocPreviewPhotoSizes implements Validable
{
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("src")
    @Required
    private URI src;
    @SerializedName("type")
    @Required
    private PhotoSizesType type;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public DocPreviewPhotoSizes setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public URI getSrc() {
        return this.src;
    }
    
    public DocPreviewPhotoSizes setSrc(final URI src) {
        this.src = src;
        return this;
    }
    
    public PhotoSizesType getType() {
        return this.type;
    }
    
    public DocPreviewPhotoSizes setType(final PhotoSizesType type) {
        this.type = type;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public DocPreviewPhotoSizes setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.src, this.width, this.type, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocPreviewPhotoSizes docPreviewPhotoSizes = (DocPreviewPhotoSizes)o;
        return Objects.equals(this.src, docPreviewPhotoSizes.src) && Objects.equals(this.width, docPreviewPhotoSizes.width) && Objects.equals(this.type, docPreviewPhotoSizes.type) && Objects.equals(this.height, docPreviewPhotoSizes.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreviewPhotoSizes{");
        sb.append("src=").append(this.src);
        sb.append(", width=").append(this.width);
        sb.append(", type=").append(this.type);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
