// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;

public class BackgroundTypeFill extends BackgroundType
{
    public static final String TYPE = "fill";
    private BackgroundFill fill;
    private Integer dark_theme_dimming;
    
    public BackgroundTypeFill(final BackgroundFill fill, final Integer darkThemeDimming) {
        super("fill");
        this.fill = fill;
        this.dark_theme_dimming = darkThemeDimming;
    }
    
    public BackgroundFill fill() {
        return this.fill;
    }
    
    public Integer darkThemeDimming() {
        return this.dark_theme_dimming;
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
        final BackgroundTypeFill that = (BackgroundTypeFill)o;
        return Objects.equals(this.fill, that.fill) && Objects.equals(this.dark_theme_dimming, that.dark_theme_dimming);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.fill, this.dark_theme_dimming);
    }
    
    @Override
    public String toString() {
        return "BackgroundTypeFill{type='" + this.type() + '\'' + ", fill='" + this.fill + '\'' + ", dark_theme_dimming=" + this.dark_theme_dimming + '}';
    }
}
