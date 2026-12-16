// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.version;

import java.util.Set;

public interface BlockedProtocolVersions
{
    boolean contains(final ProtocolVersion p0);
    
    ProtocolVersion blocksBelow();
    
    ProtocolVersion blocksAbove();
    
    Set<ProtocolVersion> singleBlockedVersions();
}
