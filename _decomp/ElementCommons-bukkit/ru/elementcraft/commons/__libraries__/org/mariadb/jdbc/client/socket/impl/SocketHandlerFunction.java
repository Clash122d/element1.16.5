// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import java.sql.SQLException;
import java.io.IOException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;

@FunctionalInterface
public interface SocketHandlerFunction
{
    Socket apply(final Configuration p0, final HostAddress p1) throws IOException, SQLException;
}
