// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;

public interface ProtocolPathEntry
{
    ProtocolVersion outputProtocolVersion();
    
    Protocol<?, ?, ?, ?> protocol();
}
