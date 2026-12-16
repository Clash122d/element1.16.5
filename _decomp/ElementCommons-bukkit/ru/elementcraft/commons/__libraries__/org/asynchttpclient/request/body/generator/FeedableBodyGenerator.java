// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.ByteBuf;

public interface FeedableBodyGenerator extends BodyGenerator
{
    boolean feed(final ByteBuf p0, final boolean p1) throws Exception;
    
    void setListener(final FeedListener p0);
}
