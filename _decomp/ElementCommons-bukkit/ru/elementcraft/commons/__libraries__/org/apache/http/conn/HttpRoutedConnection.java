// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import javax.net.ssl.SSLSession;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.routing.HttpRoute;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpInetConnection;

@Deprecated
public interface HttpRoutedConnection extends HttpInetConnection
{
    boolean isSecure();
    
    HttpRoute getRoute();
    
    SSLSession getSSLSession();
}
