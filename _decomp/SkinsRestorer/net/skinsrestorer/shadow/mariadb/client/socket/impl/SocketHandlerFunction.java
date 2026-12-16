// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.socket.impl;

import java.sql.SQLException;
import java.io.IOException;
import java.net.Socket;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;

@FunctionalInterface
public interface SocketHandlerFunction
{
    Socket apply(final Configuration p0, final HostAddress p1) throws IOException, SQLException;
}
