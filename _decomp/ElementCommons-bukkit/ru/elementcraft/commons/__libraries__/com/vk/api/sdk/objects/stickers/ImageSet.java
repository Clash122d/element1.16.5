// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stickers;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ImageSet implements Validable
{
    @SerializedName("base_url")
    @Required
    private URI baseUrl;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("version")
    private Integer version;
    
    public URI getBaseUrl() {
        return this.baseUrl;
    }
    
    public ImageSet setBaseUrl(final URI baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public ImageSet setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public Integer getVersion() {
        return this.version;
    }
    
    public ImageSet setVersion(final Integer version) {
        this.version = version;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images, this.baseUrl, this.version);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImageSet imageSet = (ImageSet)o;
        return Objects.equals(this.images, imageSet.images) && Objects.equals(this.baseUrl, imageSet.baseUrl) && Objects.equals(this.version, imageSet.version);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ImageSet{");
        sb.append("images=").append(this.images);
        sb.append(", baseUrl=").append(this.baseUrl);
        sb.append(", version=").append(this.version);
        sb.append('}');
        return sb.toString();
    }
}
