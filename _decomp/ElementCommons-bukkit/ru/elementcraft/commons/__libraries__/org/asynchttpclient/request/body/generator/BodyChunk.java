// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.ByteBuf;

public final class BodyChunk
{
    public final boolean last;
    public final ByteBuf buffer;
    
    BodyChunk(final ByteBuf buffer, final boolean last) {
        this.buffer = buffer;
        this.last = last;
    }
}
