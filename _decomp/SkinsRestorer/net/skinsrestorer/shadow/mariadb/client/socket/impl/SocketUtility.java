// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.socket.impl;

import java.sql.SQLException;
import java.net.Socket;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.client.impl.ConnectionHelper;
import java.io.IOException;
import com.sun.jna.Platform;

public class SocketUtility
{
    public static SocketHandlerFunction getSocketHandler() {
        Platform.getOSType();
        return (conf, hostAddress) -> {
            if (conf.pipe() != null) {
                new NamedPipeSocket((hostAddress != null) ? hostAddress.host : null, conf.pipe());
                return;
            }
            else {
                if (conf.localSocket() != null) {
                    try {
                        return new UnixDomainSocket(conf.localSocket());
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
