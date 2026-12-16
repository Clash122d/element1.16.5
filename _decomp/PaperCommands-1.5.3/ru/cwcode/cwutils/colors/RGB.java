// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.colors;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.util.RGBLike;

public class RGB implements RGBLike
{
    int r;
    int g;
    int b;
    
    public RGB(final NamedTextColor color) {
        this.r = 0;
        this.g = 0;
        this.b = 0;
        this.r = color.red();
        this.g = color.green();
        this.b = color.blue();
    }
    
    public RGB() {
        this.r = 0;
        this.g = 0;
        this.b = 0;
    }
    
    public RGB(final int r, final int g, final int b) {
        this.r = 0;
        this.g = 0;
        this.b = 0;
        this.r = r;
        this.g = g;
        this.b = b;
    }
    
    @Override
    public int red() {
        return this.r;
    }
    
    @Override
    public int green() {
        return this.g;
    }
    
    @Override
    public int blue() {
        return this.b;
    }
    
    @Override
    public String toString() {
        return "RGB{r=" + this.r + ", g=" + this.g + ", b=" + this.b;
    }
}
