// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel;

import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import java.net.InetSocketAddress;

public class DefaultKeepAliveStrategy implements KeepAliveStrategy
{
    @Override
    public boolean keepAlive(final InetSocketAddress remoteAddress, final Request ahcRequest, final HttpRequest request, final HttpResponse response) {
        return HttpUtil.isKeepAlive((HttpMessage)response) && HttpUtil.isKeepAlive((HttpMessage)request) && !response.headers().contains((CharSequence)"Proxy-Connection", (CharSequence)HttpHeaderValues.CLOSE, true);
    }
}
