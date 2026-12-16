// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoSize implements Validable
{
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public PhotoSize setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public PhotoSize setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.width, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoSize photoSize = (PhotoSize)o;
        return Objects.equals(this.width, photoSize.width) && Objects.equals(this.height, photoSize.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoSize{");
        sb.append("width=").append(this.width);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
