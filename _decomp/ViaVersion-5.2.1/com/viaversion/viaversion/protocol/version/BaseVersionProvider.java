// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol.version;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;

public class BaseVersionProvider implements VersionProvider
{
    @Override
    public ProtocolVersion getClosestServerProtocol(final UserConnection connection) throws Exception {
        return Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
    }
}
