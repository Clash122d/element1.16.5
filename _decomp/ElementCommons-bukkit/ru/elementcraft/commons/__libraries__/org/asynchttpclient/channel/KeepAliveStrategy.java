// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel;

import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import java.net.InetSocketAddress;

public interface KeepAliveStrategy
{
    boolean keepAlive(final InetSocketAddress p0, final Request p1, final HttpRequest p2, final HttpResponse p3);
}
