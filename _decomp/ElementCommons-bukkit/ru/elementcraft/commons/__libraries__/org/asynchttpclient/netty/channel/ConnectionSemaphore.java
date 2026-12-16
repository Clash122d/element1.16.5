// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.io.IOException;

public interface ConnectionSemaphore
{
    void acquireChannelLock(final Object p0) throws IOException;
    
    void releaseChannelLock(final Object p0);
}
