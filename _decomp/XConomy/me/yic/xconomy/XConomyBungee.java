// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import net.md_5.bungee.api.plugin.Listener;
import me.yic.xconomy.listeners.BCsync;
import net.md_5.bungee.api.plugin.Plugin;

public class XConomyBungee extends Plugin
{
    private static XConomyBungee instance;
    public static String syncversion;
    
    public void onEnable() {
        XConomyBungee.instance = this;
        this.getProxy().registerChannel("xconomy:aca");
        this.getProxy().registerChannel("xconomy:acb");
        this.getProxy().getPluginManager().registerListener((Plugin)this, (Listener)new BCsync());
        this.getLogger().info("XConomy successfully enabled!");
        this.getLogger().info("===== YiC =====");
    }
    
    public void onDisable() {
        this.getLogger().info("XConomy successfully disabled!");
    }
    
    public static XConomyBungee getInstance() {
        return XConomyBungee.instance;
    }
    
    static {
        XConomyBungee.syncversion = "2.22";
    }
}
