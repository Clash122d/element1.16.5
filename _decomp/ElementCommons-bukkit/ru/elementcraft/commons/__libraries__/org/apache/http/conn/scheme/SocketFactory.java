// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn.scheme;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ConnectTimeoutException;
import java.net.UnknownHostException;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import java.net.InetAddress;
import java.io.IOException;
import java.net.Socket;

@Deprecated
public interface SocketFactory
{
    Socket createSocket() throws IOException;
    
    Socket connectSocket(final Socket p0, final String p1, final int p2, final InetAddress p3, final int p4, final HttpParams p5) throws IOException, UnknownHostException, ConnectTimeoutException;
    
    boolean isSecure(final Socket p0) throws IllegalArgumentException;
}
