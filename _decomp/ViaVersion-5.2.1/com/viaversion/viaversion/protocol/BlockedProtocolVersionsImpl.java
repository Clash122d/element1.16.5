// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Set;
import com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions;

record BlockedProtocolVersionsImpl(Set<ProtocolVersion> singleBlockedVersions, ProtocolVersion blocksBelow, ProtocolVersion blocksAbove) implements BlockedProtocolVersions {
    @Override
    public boolean contains(final ProtocolVersion protocolVersion) {
        return (this.blocksBelow.isKnown() && protocolVersion.olderThan(this.blocksBelow)) || (this.blocksAbove.isKnown() && protocolVersion.newerThan(this.blocksAbove)) || this.singleBlockedVersions.contains(protocolVersion);
    }
}
