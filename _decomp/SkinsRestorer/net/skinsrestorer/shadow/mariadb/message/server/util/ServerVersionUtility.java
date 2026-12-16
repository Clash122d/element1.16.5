// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.server.util;

import net.skinsrestorer.shadow.mariadb.client.ServerVersion;
import net.skinsrestorer.shadow.mariadb.util.Version;

public final class ServerVersionUtility extends Version implements ServerVersion
{
    private final boolean mariaDBServer;
    
    public ServerVersionUtility(final String serverVersion, final boolean mariaDBServer) {
        super(serverVersion);
        this.mariaDBServer = mariaDBServer;
    }
    
    @Override
    public boolean isMariaDBServer() {
        return this.mariaDBServer;
    }
}
