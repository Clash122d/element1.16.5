// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;

public class BackgroundFillGradient extends BackgroundFill
{
    public static final String TYPE = "gradient";
    private Integer top_color;
    private Integer bottom_color;
    private Integer rotation_angle;
    
    public BackgroundFillGradient(final Integer topColor, final Integer bottomColor, final Integer rotationAngle) {
        super("gradient");
        this.top_color = topColor;
        this.bottom_color = bottomColor;
        this.rotation_angle = rotationAngle;
    }
    
    public Integer topColor() {
        return this.top_color;
    }
    
    public Integer bottomColor() {
        return this.bottom_color;
    }
    
    public Integer rotationAngle() {
        return this.rotation_angle;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final BackgroundFillGradient that = (BackgroundFillGradient)o;
        return Objects.equals(this.top_color, that.top_color) && Objects.equals(this.bottom_color, that.bottom_color) && Objects.equals(this.rotation_angle, that.rotation_angle);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.top_color, this.bottom_color, this.rotation_angle);
    }
    
    @Override
    public String toString() {
        return "BackgroundFillGradient{type='" + this.type() + '\'' + ", top_color=" + this.top_color + ", bottom_color=" + this.bottom_color + ", rotation_angle=" + this.rotation_angle + '}';
    }
}
