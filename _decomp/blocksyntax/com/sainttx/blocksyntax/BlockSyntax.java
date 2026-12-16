// 
// Decompiled by Procyon v0.6.0
// 

package com.sainttx.blocksyntax;

import org.bukkit.event.EventHandler;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.ChatColor;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.Set;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockSyntax extends JavaPlugin implements Listener
{
    private String invalidCommandMessage;
    private Set<String> whitelistedPlugins;
    
    public BlockSyntax() {
        this.whitelistedPlugins = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
    }
    
    public void onEnable() {
        this.saveDefaultConfig();
        this.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
        this.whitelistedPlugins.addAll(this.getConfig().getStringList("whitelistedPlugins"));
        this.invalidCommandMessage = ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("invalidCommandMessage"));
    }
    
    @EventHandler
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent e) {
        final Pattern p = Pattern.compile("^/([a-zA-Z0-9_]+):");
        final Matcher m = p.matcher(e.getMessage());
        if (!m.find()) {
            return;
        }
        final String pluginRef = m.group(1);
        if (this.whitelistedPlugins.contains(pluginRef)) {
            return;
        }
        if (pluginRef.equalsIgnoreCase("bukkit") || pluginRef.equalsIgnoreCase("minecraft")) {
            e.getPlayer().sendMessage(this.invalidCommandMessage);
            e.setCancelled(true);
        }
        else {
            for (final Plugin plugin : this.getServer().getPluginManager().getPlugins()) {
                if (plugin.getName().equalsIgnoreCase(pluginRef)) {
                    e.getPlayer().sendMessage(this.invalidCommandMessage);
                    e.setCancelled(true);
                    break;
                }
            }
        }
    }
}
