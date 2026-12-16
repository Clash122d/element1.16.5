// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.listener;

import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.event.EventHandler;

public class ForceAliveListener implements EventHandler<ProxyShutdownEvent>
{
    private final Object object;
    
    public void execute(final ProxyShutdownEvent event) {
    }
    
    public ForceAliveListener(final Object object) {
        this.object = object;
    }
}
