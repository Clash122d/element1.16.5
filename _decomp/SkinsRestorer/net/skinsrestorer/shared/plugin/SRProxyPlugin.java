// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.exception.InitializeException;

public class SRProxyPlugin
{
    private final SRPlugin plugin;
    
    public void startupPlatform(final SRProxyPlatformInit init) throws InitializeException {
        this.plugin.loadStorage();
        this.plugin.registerAPI();
        init.initLoginProfileListener();
        init.initAdminInfoListener();
        this.plugin.initCommands();
        init.initMessageChannel();
    }
    
    @Inject
    public SRProxyPlugin(final SRPlugin plugin) {
        this.plugin = plugin;
    }
}
