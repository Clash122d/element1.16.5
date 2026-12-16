// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPromoButtonImage implements Validable
{
    @SerializedName("height")
    private Integer height;
    @SerializedName("url")
    private String url;
    @SerializedName("width")
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public ItemPromoButtonImage setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public ItemPromoButtonImage setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public ItemPromoButtonImage setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.width, this.url, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemPromoButtonImage itemPromoButtonImage = (ItemPromoButtonImage)o;
        return Objects.equals(this.width, itemPromoButtonImage.width) && Objects.equals(this.url, itemPromoButtonImage.url) && Objects.equals(this.height, itemPromoButtonImage.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPromoButtonImage{");
        sb.append("width=").append(this.width);
        sb.append(", url='").append(this.url).append("'");
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
