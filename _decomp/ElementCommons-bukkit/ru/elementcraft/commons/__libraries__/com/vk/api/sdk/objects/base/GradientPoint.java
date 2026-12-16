// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GradientPoint implements Validable
{
    @SerializedName("color")
    @Required
    private String color;
    @SerializedName("position")
    @Required
    private Number position;
    
    public String getColor() {
        return this.color;
    }
    
    public GradientPoint setColor(final String color) {
        this.color = color;
        return this;
    }
    
    public Number getPosition() {
        return this.position;
    }
    
    public GradientPoint setPosition(final Number position) {
        this.position = position;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.color, this.position);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GradientPoint gradientPoint = (GradientPoint)o;
        return Objects.equals(this.color, gradientPoint.color) && Objects.equals(this.position, gradientPoint.position);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GradientPoint{");
        sb.append("color='").append(this.color).append("'");
        sb.append(", position=").append(this.position);
        sb.append('}');
        return sb.toString();
    }
}
