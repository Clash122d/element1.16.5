// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn.socket;

import java.net.UnknownHostException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import java.net.Socket;

public interface LayeredConnectionSocketFactory extends ConnectionSocketFactory
{
    Socket createLayeredSocket(final Socket p0, final String p1, final int p2, final HttpContext p3) throws IOException, UnknownHostException;
}
