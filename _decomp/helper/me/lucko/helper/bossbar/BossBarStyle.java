// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bossbar;

public enum BossBarStyle
{
    SOLID, 
    SEGMENTED_6, 
    SEGMENTED_10, 
    SEGMENTED_12, 
    SEGMENTED_20;
    
    public static BossBarStyle defaultStyle() {
        return BossBarStyle.SOLID;
    }
}
