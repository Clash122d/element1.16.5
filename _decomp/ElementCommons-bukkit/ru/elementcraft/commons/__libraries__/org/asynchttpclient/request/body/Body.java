// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body;

import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.io.Closeable;

public interface Body extends Closeable
{
    long getContentLength();
    
    BodyState transferTo(final ByteBuf p0) throws IOException;
    
    public enum BodyState
    {
        CONTINUE, 
        SUSPEND, 
        STOP;
    }
}
