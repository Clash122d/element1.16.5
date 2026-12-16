// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages;

import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import me.element.customdeathmessages.commands.CustomDeathMessagesCommand;
import me.element.customdeathmessages.listeners.PlayerLoginListener;
import me.element.customdeathmessages.listeners.PlayerKilledByEntityListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import me.element.customdeathmessages.listeners.PlayerDeathListener;
import me.element.customdeathmessages.enums.VersionEnums;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.plugin.java.JavaPlugin;

public class CustomDeathMessages extends JavaPlugin
{
    public HashMap<String, String> deathMessage;
    
    public CustomDeathMessages() {
        this.deathMessage = new HashMap<String, String>();
    }
    
    public void onEnable() {
        this.saveDefaultConfig();
        this.checkVersion();
        this.registerCommandsListeners();
        final String version = this.getServer().getClass().getPackage().getName().substring(this.getServer().getClass().getPackage().getName().lastIndexOf(46) + 1);
        Bukkit.getLogger().info("[CustomDeathMessages] Enabling version support for " + Bukkit.getServer().getVersion() + "; " + version);
    }
    
    public VersionEnums getServerVersion() {
        if (this.getServer().getVersion().contains("1.8")) {
            return VersionEnums.VERSION_18;
        }
        if (this.getServer().getVersion().contains("1.9")) {
            return VersionEnums.VERSION_19;
        }
        if (this.getServer().getVersion().contains("1.10")) {
            return VersionEnums.VERSION_110;
        }
        if (this.getServer().getVersion().contains("1.11")) {
            return VersionEnums.VERSION_111;
        }
        if (this.getServer().getVersion().contains("1.12")) {
            return VersionEnums.VERSION_112;
        }
        if (this.getServer().getVersion().contains("1.13")) {
            return VersionEnums.VERSION_113;
        }
        if (this.getServer().getVersion().contains("1.14")) {
            return VersionEnums.VERSION_114;
        }
        if (this.getServer().getVersion().contains("1.15")) {
            return VersionEnums.VERSION_115;
        }
        if (this.getServer().getVersion().contains("1.16")) {
            return VersionEnums.VERSION_116;
        }
        if (this.getServer().getVersion().contains("1.17")) {
            return VersionEnums.VERSION_117;
        }
        return VersionEnums.OTHER_VERSION;
    }
    
    public void registerCommandsListeners() {
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerDeathListener(this), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerKilledByEntityListener(this), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerLoginListener(this), (Plugin)this);
        this.getCommand("cdm").setExecutor((CommandExecutor)new CustomDeathMessagesCommand(this));
        this.getCommand("cdm").setTabCompleter((TabCompleter)new CustomDeathMessagesCommand(this));
    }
    
    public void checkVersion() {
        if (this.getServerVersion() == VersionEnums.OTHER_VERSION) {
            this.getLogger().warning("[CustomDeathMessages] This server version is unsupported by CustomDeathMessages. Please update to version 1.8 or above on your server to use this plugin.");
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
        }
    }
}
