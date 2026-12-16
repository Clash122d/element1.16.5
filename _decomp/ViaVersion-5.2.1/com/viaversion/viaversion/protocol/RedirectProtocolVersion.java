// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import java.util.Comparator;
import com.viaversion.viaversion.api.protocol.version.VersionType;
import com.viaversion.viaversion.api.protocol.version.SubVersionRange;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;

public class RedirectProtocolVersion extends ProtocolVersion
{
    private final ProtocolVersion origin;
    
    public RedirectProtocolVersion(final int version, final String name, final ProtocolVersion origin) {
        this(version, -1, name, null, origin);
    }
    
    public RedirectProtocolVersion(final int version, final int snapshotVersion, final String name, final SubVersionRange versionRange, final ProtocolVersion origin) {
        super(VersionType.SPECIAL, version, snapshotVersion, name, versionRange);
        this.origin = origin;
    }
    
    @Override
    protected Comparator<ProtocolVersion> customComparator() {
        return (o1, o2) -> {
            if (o1 == this) {
                o1 = this.origin;
            }
            if (o2 == this) {
                o2 = this.origin;
            }
            return o1.compareTo(o2);
        };
    }
    
    public ProtocolVersion getOrigin() {
        return this.origin;
    }
    
    public ProtocolVersion getBaseProtocolVersion() {
        return this.origin;
    }
}
