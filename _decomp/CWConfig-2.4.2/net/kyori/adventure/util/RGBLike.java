// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

public interface RGBLike
{
    int red();
    
    int green();
    
    int blue();
    
    default HSVLike asHSV() {
        return HSVLike.fromRGB(this.red(), this.green(), this.blue());
    }
}
