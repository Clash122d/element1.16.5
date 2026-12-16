// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import fr.mrmicky.fastinv.FastInvManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin
{
    Metrics metrics;
    public static Main inst;
    
    public void onEnable() {
        Main.inst = this;
        try {
            FastInvManager.register((Plugin)this);
        }
        catch (final IllegalStateException ex) {}
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> this.metrics = new Metrics((Plugin)this, 8217));
    }
    
    public void onDisable() {
    }
}
