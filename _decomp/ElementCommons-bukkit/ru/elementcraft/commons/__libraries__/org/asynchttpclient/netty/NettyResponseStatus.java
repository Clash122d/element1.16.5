// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.net.SocketAddress;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;

public class NettyResponseStatus extends HttpResponseStatus
{
    private final HttpResponse response;
    private final SocketAddress remoteAddress;
    private final SocketAddress localAddress;
    
    public NettyResponseStatus(final Uri uri, final HttpResponse response, final Channel channel) {
        super(uri);
        this.response = response;
        if (channel != null) {
            this.remoteAddress = channel.remoteAddress();
            this.localAddress = channel.localAddress();
        }
        else {
            this.remoteAddress = null;
            this.localAddress = null;
        }
    }
    
    @Override
    public int getStatusCode() {
        return this.response.status().code();
    }
    
    @Override
    public String getStatusText() {
        return this.response.status().reasonPhrase();
    }
    
    @Override
    public String getProtocolName() {
        return this.response.protocolVersion().protocolName();
    }
    
    @Override
    public int getProtocolMajorVersion() {
        return this.response.protocolVersion().majorVersion();
    }
    
    @Override
    public int getProtocolMinorVersion() {
        return this.response.protocolVersion().minorVersion();
    }
    
    @Override
    public String getProtocolText() {
        return this.response.protocolVersion().text();
    }
    
    @Override
    public SocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }
    
    @Override
    public SocketAddress getLocalAddress() {
        return this.localAddress;
    }
}
