// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.util;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ServerVersion;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.Version;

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
