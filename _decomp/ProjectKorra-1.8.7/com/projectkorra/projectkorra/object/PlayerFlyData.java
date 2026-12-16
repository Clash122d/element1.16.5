// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.object;

public class PlayerFlyData
{
    private final boolean canFly;
    private final boolean isFlying;
    
    public PlayerFlyData(final boolean canFly, final boolean isFlying) {
        this.canFly = canFly;
        this.isFlying = isFlying;
    }
    
    public boolean canFly() {
        return this.canFly;
    }
    
    public boolean isFlying() {
        return this.isFlying;
    }
}
