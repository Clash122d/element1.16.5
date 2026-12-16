// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

import net.william278.husksync.libraries.annotations.NotNull;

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
