// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.velocitypowered.api.event.Subscribe;
import me.yic.xconomy.listeners.Vsync;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import org.slf4j.Logger;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "xconomy", name = "XConomy", version = "velocity", authors = { "YiC" })
public class XConomyVelocity
{
    private static XConomyVelocity instance;
    public static String syncversion;
    public ProxyServer server;
    public Logger logger;
    public static final ChannelIdentifier aca;
    public static final ChannelIdentifier acb;
    
    @Inject
    public void onEnable(final ProxyServer server, final Logger logger) {
        XConomyVelocity.instance = this;
        this.server = server;
        this.logger = logger;
        server.getChannelRegistrar().register(new ChannelIdentifier[] { XConomyVelocity.aca });
        server.getChannelRegistrar().register(new ChannelIdentifier[] { XConomyVelocity.acb });
        logger.info("XConomy successfully enabled!");
        logger.info("===== YiC =====");
    }
    
    @Subscribe
    public void onInitialize(final ProxyInitializeEvent event) {
        this.server.getEventManager().register((Object)this, (Object)new Vsync());
    }
    
    public static XConomyVelocity getInstance() {
        return XConomyVelocity.instance;
    }
    
    static {
        XConomyVelocity.syncversion = "2.22";
        aca = (ChannelIdentifier)MinecraftChannelIdentifier.create("xconomy", "aca");
        acb = (ChannelIdentifier)MinecraftChannelIdentifier.create("xconomy", "acb");
    }
}
