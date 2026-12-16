// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.version;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.Provider;

@FunctionalInterface
public interface VersionProvider extends Provider
{
    default ProtocolVersion getClientProtocol(final UserConnection connection) {
        return null;
    }
    
    default ProtocolVersion getServerProtocol(final UserConnection connection) {
        try {
            return this.getClosestServerProtocol(connection);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    ProtocolVersion getClosestServerProtocol(final UserConnection p0) throws Exception;
}
