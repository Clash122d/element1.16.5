// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CarouselBase implements Validable
{
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public CarouselBase setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.carouselOffset);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CarouselBase carouselBase = (CarouselBase)o;
        return Objects.equals(this.carouselOffset, carouselBase.carouselOffset);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CarouselBase{");
        sb.append("carouselOffset=").append(this.carouselOffset);
        sb.append('}');
        return sb.toString();
    }
}
