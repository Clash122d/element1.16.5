// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyBody;
import io.netty.handler.codec.http.HttpRequest;

public final class NettyRequest
{
    private final HttpRequest httpRequest;
    private final NettyBody body;
    
    NettyRequest(final HttpRequest httpRequest, final NettyBody body) {
        this.httpRequest = httpRequest;
        this.body = body;
    }
    
    public HttpRequest getHttpRequest() {
        return this.httpRequest;
    }
    
    public NettyBody getBody() {
        return this.body;
    }
}
