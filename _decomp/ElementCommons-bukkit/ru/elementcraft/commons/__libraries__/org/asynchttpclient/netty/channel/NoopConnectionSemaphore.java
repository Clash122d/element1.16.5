// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.io.IOException;

public class NoopConnectionSemaphore implements ConnectionSemaphore
{
    @Override
    public void acquireChannelLock(final Object partitionKey) throws IOException {
    }
    
    @Override
    public void releaseChannelLock(final Object partitionKey) {
    }
}
