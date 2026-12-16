// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore;

import org.bukkit.Bukkit;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import org.bukkit.plugin.java.JavaPlugin;

public class Logger
{
    JavaPlugin plugin;
    boolean debug;
    String tag;
    
    public Logger(final JavaPlugin plugin, final boolean debug) {
        this.debug = false;
        this.plugin = plugin;
        this.debug = debug;
        this.tag = "&f[&e" + plugin.getDescription().getName() + "&f]&r ";
    }
    
    public void log(String msg) {
        msg = StringUtils.translateColor(this.tag + msg);
        Bukkit.getConsoleSender().sendMessage(msg);
    }
    
    public void debug(final String msg) {
        if (this.isDebug()) {
            this.log("&6&lDEBUG >>&r " + msg);
        }
    }
    
    public boolean isDebug() {
        return this.debug;
    }
    
    public void setDebug(final boolean debug) {
        this.debug = debug;
    }
}
