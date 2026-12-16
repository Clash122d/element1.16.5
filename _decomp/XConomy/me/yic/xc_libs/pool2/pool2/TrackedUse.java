// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

import java.time.Instant;

public interface TrackedUse
{
    @Deprecated
    long getLastUsed();
    
    default Instant getLastUsedInstant() {
        return Instant.ofEpochMilli(this.getLastUsed());
    }
}
