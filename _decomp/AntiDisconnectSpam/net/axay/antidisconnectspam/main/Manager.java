// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.main;

import org.bukkit.plugin.Plugin;
import net.axay.antidisconnectspam.events.DisconnectSpam;
import org.bukkit.command.CommandExecutor;
import net.axay.antidisconnectspam.commands.GeneralCommand;
import org.bukkit.Bukkit;
import net.axay.antidisconnectspam.config.PluginConfigManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Manager extends JavaPlugin implements Listener
{
    public static final String MESSAGE_PREFIX = "[AntiDisconnectSpam] ";
    private static Manager plugin;
    private PluginManager pluginManager;
    private PluginConfigManager pluginConfigManager;
    
    public void onEnable() {
        Bukkit.getLogger().info("[AntiDisconnectSpam] Starting...");
        Manager.plugin = this;
        this.pluginManager = Bukkit.getPluginManager();
        Bukkit.getLogger().info("[AntiDisconnectSpam] Loading configs...");
        this.pluginConfigManager = new PluginConfigManager();
        Bukkit.getLogger().info("[AntiDisconnectSpam] Configs loaded!");
        this.getCommand("antids").setExecutor((CommandExecutor)new GeneralCommand());
        this.pluginManager.registerEvents((Listener)new DisconnectSpam(), (Plugin)this);
        Bukkit.getLogger().info("[AntiDisconnectSpam] Started!");
    }
    
    public void onDisable() {
        Bukkit.getLogger().info("[AntiDisconnectSpam] Shutting down...");
        this.pluginConfigManager.closeAllSettingsInv();
        Bukkit.getLogger().info("[AntiDisconnectSpam] Shutdown completed!");
    }
    
    public static Manager getPlugin() {
        return Manager.plugin;
    }
    
    public PluginConfigManager getPluginConfigManager() {
        return this.pluginConfigManager;
    }
    
    public void setPluginConfigManager(final PluginConfigManager pluginConfigManager) {
        this.pluginConfigManager = pluginConfigManager;
    }
    
    public PluginManager getPluginManager() {
        return this.pluginManager;
    }
}
