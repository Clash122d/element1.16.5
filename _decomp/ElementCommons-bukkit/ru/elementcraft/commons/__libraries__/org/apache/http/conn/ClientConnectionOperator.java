// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;

@Deprecated
public interface ClientConnectionOperator
{
    OperatedClientConnection createConnection();
    
    void openConnection(final OperatedClientConnection p0, final HttpHost p1, final InetAddress p2, final HttpContext p3, final HttpParams p4) throws IOException;
    
    void updateSecureConnection(final OperatedClientConnection p0, final HttpHost p1, final HttpContext p2, final HttpParams p3) throws IOException;
}
