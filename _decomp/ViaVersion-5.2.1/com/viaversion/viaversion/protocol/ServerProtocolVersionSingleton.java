// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet;
import java.util.SortedSet;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion;

record ServerProtocolVersionSingleton(ProtocolVersion protocolVersion) implements ServerProtocolVersion {
    @Override
    public ProtocolVersion lowestSupportedProtocolVersion() {
        return this.protocolVersion;
    }
    
    @Override
    public ProtocolVersion highestSupportedProtocolVersion() {
        return this.protocolVersion;
    }
    
    @Override
    public SortedSet<ProtocolVersion> supportedProtocolVersions() {
        final SortedSet<ProtocolVersion> set = new ObjectLinkedOpenHashSet<ProtocolVersion>();
        set.add(this.protocolVersion);
        return set;
    }
}
