// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Image implements Validable
{
    @SerializedName("height")
    private Integer height;
    @SerializedName("type")
    private ImageType type;
    @SerializedName("url")
    private URI url;
    @SerializedName("width")
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Image setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public ImageType getType() {
        return this.type;
    }
    
    public Image setType(final ImageType type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Image setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Image setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.width, this.type, this.url, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Image image = (Image)o;
        return Objects.equals(this.width, image.width) && Objects.equals(this.type, image.type) && Objects.equals(this.url, image.url) && Objects.equals(this.height, image.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Image{");
        sb.append("width=").append(this.width);
        sb.append(", type=").append(this.type);
        sb.append(", url=").append(this.url);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
