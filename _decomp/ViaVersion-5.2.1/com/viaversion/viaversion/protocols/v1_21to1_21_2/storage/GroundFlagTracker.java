// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.storage;

import com.viaversion.viaversion.api.connection.StorableObject;

public final class GroundFlagTracker implements StorableObject
{
    private boolean onGround;
    private boolean horizontalCollision;
    
    public boolean onGround() {
        return this.onGround;
    }
    
    public boolean setOnGround(final boolean onGround) {
        return this.onGround = onGround;
    }
    
    public boolean horizontalCollision() {
        return this.horizontalCollision;
    }
    
    public void setHorizontalCollision(final boolean horizontalCollision) {
        this.horizontalCollision = horizontalCollision;
    }
}
