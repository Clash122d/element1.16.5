// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OwnerCoverCropParams implements Validable
{
    @SerializedName("height")
    private Integer height;
    @SerializedName("width")
    private Integer width;
    @SerializedName("x")
    private Integer x;
    @SerializedName("y")
    private Integer y;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public OwnerCoverCropParams setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public OwnerCoverCropParams setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    public Integer getX() {
        return this.x;
    }
    
    public OwnerCoverCropParams setX(final Integer x) {
        this.x = x;
        return this;
    }
    
    public Integer getY() {
        return this.y;
    }
    
    public OwnerCoverCropParams setY(final Integer y) {
        this.y = y;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.width, this.x, this.y, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OwnerCoverCropParams ownerCoverCropParams = (OwnerCoverCropParams)o;
        return Objects.equals(this.width, ownerCoverCropParams.width) && Objects.equals(this.x, ownerCoverCropParams.x) && Objects.equals(this.y, ownerCoverCropParams.y) && Objects.equals(this.height, ownerCoverCropParams.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OwnerCoverCropParams{");
        sb.append("width=").append(this.width);
        sb.append(", x=").append(this.x);
        sb.append(", y=").append(this.y);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
