// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoSizes implements Validable
{
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("src")
    private URI src;
    @SerializedName("type")
    @Required
    private PhotoSizesType type;
    @SerializedName("url")
    private URI url;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public PhotoSizes setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public URI getSrc() {
        return this.src;
    }
    
    public PhotoSizes setSrc(final URI src) {
        this.src = src;
        return this;
    }
    
    public PhotoSizesType getType() {
        return this.type;
    }
    
    public PhotoSizes setType(final PhotoSizesType type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public PhotoSizes setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public PhotoSizes setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.src, this.width, this.type, this.url, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoSizes photoSizes = (PhotoSizes)o;
        return Objects.equals(this.src, photoSizes.src) && Objects.equals(this.width, photoSizes.width) && Objects.equals(this.type, photoSizes.type) && Objects.equals(this.url, photoSizes.url) && Objects.equals(this.height, photoSizes.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoSizes{");
        sb.append("src=").append(this.src);
        sb.append(", width=").append(this.width);
        sb.append(", type=").append(this.type);
        sb.append(", url=").append(this.url);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
