// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StickerAnimation implements Validable
{
    @SerializedName("type")
    private StickerAnimationType type;
    @SerializedName("url")
    private URI url;
    
    public StickerAnimationType getType() {
        return this.type;
    }
    
    public StickerAnimation setType(final StickerAnimationType type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public StickerAnimation setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StickerAnimation stickerAnimation = (StickerAnimation)o;
        return Objects.equals(this.type, stickerAnimation.type) && Objects.equals(this.url, stickerAnimation.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StickerAnimation{");
        sb.append("type='").append(this.type).append("'");
        sb.append(", url=").append(this.url);
        sb.append('}');
        return sb.toString();
    }
}
