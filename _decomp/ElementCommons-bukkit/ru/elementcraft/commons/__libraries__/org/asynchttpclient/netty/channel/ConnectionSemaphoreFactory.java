// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;

public interface ConnectionSemaphoreFactory
{
    ConnectionSemaphore newConnectionSemaphore(final AsyncHttpClientConfig p0);
}
