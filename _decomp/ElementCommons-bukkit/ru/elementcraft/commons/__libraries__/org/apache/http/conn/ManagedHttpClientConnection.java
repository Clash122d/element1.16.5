// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import javax.net.ssl.SSLSession;
import java.io.IOException;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpInetConnection;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpClientConnection;

public interface ManagedHttpClientConnection extends HttpClientConnection, HttpInetConnection
{
    String getId();
    
    void bind(final Socket p0) throws IOException;
    
    Socket getSocket();
    
    SSLSession getSSLSession();
}
