// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import java.sql.SQLException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.ConnectionHelper;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.sun.jna.Platform;

public class SocketUtility
{
    public static SocketHandlerFunction getSocketHandler() {
        Platform.getOSType();
        return (conf, hostAddress) -> {
            if (hostAddress.pipe != null) {
                return new NamedPipeSocket(hostAddress.host, hostAddress.pipe);
            }
            else {
                if (hostAddress.localSocket != null) {
                    try {
                        return new UnixDomainSocket(hostAddress.localSocket);
                    }
                    catch (final RuntimeException re) {
                        throw new IOException(re.getMessage(), re.getCause());
                    }
                }
                return ConnectionHelper.standardSocket(conf, hostAddress);
            }
        };
    }
}
