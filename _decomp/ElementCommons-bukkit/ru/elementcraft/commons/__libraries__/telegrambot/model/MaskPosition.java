// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class MaskPosition implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String point;
    private Float x_shift;
    private Float y_shift;
    private Float scale;
    
    MaskPosition() {
    }
    
    public MaskPosition(final Point point, final Float x_shift, final Float y_shift, final Float scale) {
        this(point.name(), x_shift, y_shift, scale);
    }
    
    public MaskPosition(final String point, final Float xShift, final Float yShift, final Float scale) {
        this.point = point;
        this.x_shift = xShift;
        this.y_shift = yShift;
        this.scale = scale;
    }
    
    public String point() {
        return this.point;
    }
    
    public Float xShift() {
        return this.x_shift;
    }
    
    public Float yShift() {
        return this.y_shift;
    }
    
    public Float scale() {
        return this.scale;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MaskPosition that = (MaskPosition)o;
        Label_0062: {
            if (this.point != null) {
                if (this.point.equals(that.point)) {
                    break Label_0062;
                }
            }
            else if (that.point == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.x_shift != null) {
                if (this.x_shift.equals(that.x_shift)) {
                    break Label_0095;
                }
            }
            else if (that.x_shift == null) {
                break Label_0095;
            }
            return false;
        }
        if (this.y_shift != null) {
            if (this.y_shift.equals(that.y_shift)) {
                return (this.scale != null) ? this.scale.equals(that.scale) : (that.scale == null);
            }
        }
        else if (that.y_shift == null) {
            return (this.scale != null) ? this.scale.equals(that.scale) : (that.scale == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.point != null) ? this.point.hashCode() : 0;
        result = 31 * result + ((this.x_shift != null) ? this.x_shift.hashCode() : 0);
        result = 31 * result + ((this.y_shift != null) ? this.y_shift.hashCode() : 0);
        result = 31 * result + ((this.scale != null) ? this.scale.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "MaskPosition{point='" + this.point + '\'' + ", x_shift=" + this.x_shift + ", y_shift=" + this.y_shift + ", scale=" + this.scale + '}';
    }
    
    public enum Point
    {
        forehead, 
        eyes, 
        mouth, 
        chin;
    }
}
