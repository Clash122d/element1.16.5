// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.PropertyExists;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;

public class VideoImage extends Image implements Validable
{
    @SerializedName("size")
    private String size;
    @SerializedName("with_padding")
    private PropertyExists withPadding;
    
    public String getSize() {
        return this.size;
    }
    
    public VideoImage setSize(final String size) {
        this.size = size;
        return this;
    }
    
    public boolean isWithPadding() {
        return this.withPadding == PropertyExists.PROPERTY_EXISTS;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.size, this.withPadding);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoImage videoImage = (VideoImage)o;
        return Objects.equals(this.size, videoImage.size) && Objects.equals(this.withPadding, videoImage.withPadding);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoImage{");
        sb.append("size='").append(this.size).append("'");
        sb.append(", withPadding=").append(this.withPadding);
        sb.append('}');
        return sb.toString();
    }
}
