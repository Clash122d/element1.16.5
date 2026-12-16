// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin;

import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import java.io.IOException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.net.Socket;
import javax.net.ssl.KeyManager;
import java.sql.SQLException;
import javax.net.ssl.TrustManager;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;

public interface TlsSocketPlugin
{
    String type();
    
    TrustManager[] getTrustManager(final Configuration p0, final ExceptionFactory p1, final HostAddress p2) throws SQLException;
    
    KeyManager[] getKeyManager(final Configuration p0, final ExceptionFactory p1) throws SQLException;
    
    default SSLSocket createSocket(final Socket socket, final SSLSocketFactory sslSocketFactory) throws IOException {
        return (SSLSocket)sslSocketFactory.createSocket(socket, (socket.getInetAddress() == null) ? null : socket.getInetAddress().getHostAddress(), socket.getPort(), true);
    }
    
    void verify(final String p0, final SSLSession p1, final long p2) throws SSLException;
}
