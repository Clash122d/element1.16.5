// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.version;

import com.google.common.base.Preconditions;

record SubVersionRange(String baseVersion, int rangeFrom, int rangeTo) {
    public SubVersionRange {
        Preconditions.checkNotNull((Object)baseVersion);
        Preconditions.checkArgument(rangeFrom >= 0);
        Preconditions.checkArgument(rangeTo > rangeFrom);
    }
}
