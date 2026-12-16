// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin;

import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import java.io.IOException;
import javax.net.ssl.SSLSocket;
import java.net.Socket;
import java.sql.SQLException;
import javax.net.ssl.SSLSocketFactory;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.Configuration;

public interface TlsSocketPlugin
{
    String type();
    
    SSLSocketFactory getSocketFactory(final Configuration p0, final ExceptionFactory p1) throws SQLException;
    
    default SSLSocket createSocket(final Socket socket, final SSLSocketFactory sslSocketFactory) throws IOException {
        return (SSLSocket)sslSocketFactory.createSocket(socket, (socket.getInetAddress() == null) ? null : socket.getInetAddress().getHostAddress(), socket.getPort(), true);
    }
    
    void verify(final String p0, final SSLSession p1, final long p2) throws SSLException;
}
