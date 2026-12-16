// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Image implements Validable
{
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("id")
    private String id;
    @SerializedName("theme")
    private ImageTheme theme;
    @SerializedName("url")
    @Required
    private URI url;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Image setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public Image setId(final String id) {
        this.id = id;
        return this;
    }
    
    public ImageTheme getTheme() {
        return this.theme;
    }
    
    public Image setTheme(final ImageTheme theme) {
        this.theme = theme;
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
        return Objects.hash(this.width, this.theme, this.id, this.url, this.height);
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
        return Objects.equals(this.width, image.width) && Objects.equals(this.theme, image.theme) && Objects.equals(this.id, image.id) && Objects.equals(this.url, image.url) && Objects.equals(this.height, image.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Image{");
        sb.append("width=").append(this.width);
        sb.append(", theme='").append(this.theme).append("'");
        sb.append(", id='").append(this.id).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
