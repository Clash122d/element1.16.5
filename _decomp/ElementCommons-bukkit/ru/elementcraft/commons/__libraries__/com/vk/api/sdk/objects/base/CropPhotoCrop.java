// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CropPhotoCrop implements Validable
{
    @SerializedName("x")
    @Required
    private Number x;
    @SerializedName("x2")
    @Required
    private Number x2;
    @SerializedName("y")
    @Required
    private Number y;
    @SerializedName("y2")
    @Required
    private Number y2;
    
    public Number getX() {
        return this.x;
    }
    
    public CropPhotoCrop setX(final Number x) {
        this.x = x;
        return this;
    }
    
    public Number getX2() {
        return this.x2;
    }
    
    public CropPhotoCrop setX2(final Number x2) {
        this.x2 = x2;
        return this;
    }
    
    public Number getY() {
        return this.y;
    }
    
    public CropPhotoCrop setY(final Number y) {
        this.y = y;
        return this;
    }
    
    public Number getY2() {
        return this.y2;
    }
    
    public CropPhotoCrop setY2(final Number y2) {
        this.y2 = y2;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.y2, this.x2);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CropPhotoCrop cropPhotoCrop = (CropPhotoCrop)o;
        return Objects.equals(this.x, cropPhotoCrop.x) && Objects.equals(this.y, cropPhotoCrop.y) && Objects.equals(this.y2, cropPhotoCrop.y2) && Objects.equals(this.x2, cropPhotoCrop.x2);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CropPhotoCrop{");
        sb.append("x=").append(this.x);
        sb.append(", y=").append(this.y);
        sb.append(", y2=").append(this.y2);
        sb.append(", x2=").append(this.x2);
        sb.append('}');
        return sb.toString();
    }
}
