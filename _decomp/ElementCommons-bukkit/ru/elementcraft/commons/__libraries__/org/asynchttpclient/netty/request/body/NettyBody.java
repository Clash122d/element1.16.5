// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;

public interface NettyBody
{
    long getContentLength();
    
    default CharSequence getContentTypeOverride() {
        return null;
    }
    
    void write(final Channel p0, final NettyResponseFuture<?> p1) throws IOException;
}
