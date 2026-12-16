// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.expired;

import java.time.Duration;
import com.velocitypowered.api.proxy.ProxyServer;

public class VelocityRunnableExpiredSet<Element> extends RunnableExpiredSet<Element>
{
    private final ProxyServer server;
    private final Object plugin;
    
    public VelocityRunnableExpiredSet(final ProxyServer server, final Object plugin) {
        this.server = server;
        this.plugin = plugin;
    }
    
    @Override
    protected void register(final Element element, final Runnable runnable, final Duration duration) {
        this.server.getScheduler().buildTask(this.plugin, this.getAction(element, runnable)).delay(duration).schedule();
    }
}
