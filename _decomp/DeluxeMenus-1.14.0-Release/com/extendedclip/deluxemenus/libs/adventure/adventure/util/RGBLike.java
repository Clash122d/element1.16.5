// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.util;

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
