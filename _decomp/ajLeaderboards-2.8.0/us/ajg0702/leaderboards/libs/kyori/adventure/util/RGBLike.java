// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;

public interface RGBLike
{
    int red();
    
    int green();
    
    int blue();
    
    @NotNull
    default HSVLike asHSV() {
        return HSVLike.fromRGB(this.red(), this.green(), this.blue());
    }
}
