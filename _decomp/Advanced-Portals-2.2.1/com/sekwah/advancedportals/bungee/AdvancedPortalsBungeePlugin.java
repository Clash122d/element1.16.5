// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee;

import net.md_5.bungee.api.plugin.Listener;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyContainer;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.bungee.connector.container.BungeeProxyContainer;
import com.sekwah.advancedportals.proxycore.AdvancedPortalsProxyCore;
import net.md_5.bungee.api.plugin.Plugin;

public class AdvancedPortalsBungeePlugin extends Plugin
{
    private AdvancedPortalsProxyCore proxyCore;
    
    public void onEnable() {
        (this.proxyCore = new AdvancedPortalsProxyCore(new BungeeInfoLogger(this), new BungeeProxyContainer(this))).onEnable();
        this.getProxy().registerChannel("advancedportals:message");
        this.getProxy().getPluginManager().registerListener((Plugin)this, (Listener)new EventListener(this, this.proxyCore));
    }
    
    public void onDisable() {
        this.proxyCore.onDisable();
    }
}
