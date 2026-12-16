// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie;

import java.util.concurrent.TimeUnit;
import io.netty.util.Timeout;
import io.netty.util.TimerTask;

public class CookieEvictionTask implements TimerTask
{
    private final long evictDelayInMs;
    private final CookieStore cookieStore;
    
    public CookieEvictionTask(final long evictDelayInMs, final CookieStore cookieStore) {
        this.evictDelayInMs = evictDelayInMs;
        this.cookieStore = cookieStore;
    }
    
    public void run(final Timeout timeout) throws Exception {
        this.cookieStore.evictExpired();
        timeout.timer().newTimeout((TimerTask)this, this.evictDelayInMs, TimeUnit.MILLISECONDS);
    }
}
