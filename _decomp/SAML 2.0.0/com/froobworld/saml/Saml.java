// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml;

import java.util.logging.Logger;
import java.io.File;
import org.bukkit.event.Event;
import com.froobworld.saml.events.SamlConfigReloadEvent;
import com.froobworld.saml.listeners.SamlListener;
import org.bukkit.event.Listener;
import com.froobworld.saml.listeners.EventListener;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandExecutor;
import com.froobworld.saml.commands.SamlCommand;
import com.froobworld.saml.tasks.CacheSavingTask;
import com.froobworld.saml.tasks.PassiveFreezeTask;
import com.froobworld.saml.tasks.TpsFreezeTask;
import com.froobworld.saml.tasks.CheckCacheStartupTask;
import org.bukkit.plugin.Plugin;
import com.froobworld.saml.metrics.Metrics;
import com.froobworld.saml.tasks.HandleCacheOnShutdownTask;
import com.froobworld.saml.tasks.UnnerfOnShutdownTask;
import com.froobworld.saml.tasks.UnfreezeOnShutdownTask;
import com.froobworld.saml.group.entity.EntityGroupStore;
import com.froobworld.saml.utils.TpsSupplier;
import com.froobworld.saml.config.SamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class Saml extends JavaPlugin
{
    private SamlConfiguration config;
    private SamlConfiguration advancedConfig;
    private SamlConfiguration customGroups;
    private SamlConfiguration nerferGoals;
    private SamlConfiguration messages;
    private TpsSupplier tpsSupplier;
    private EntityGroupStore groupStore;
    private FrozenChunkCache frozenChunkCache;
    private UnfreezeOnShutdownTask unfreezeOnShutdownTask;
    private UnnerfOnShutdownTask unnerfOnShutdownTask;
    private HandleCacheOnShutdownTask handleCacheOnShutdownTask;
    
    public void onEnable() {
        (this.config = new SamlConfiguration(this, 8, "config.yml")).loadFromFile();
        this.advancedConfig = new SamlConfiguration(this, 2, "advanced_config.yml");
        if (this.config.getBoolean("use-advanced-config")) {
            this.advancedConfig.loadFromFile();
        }
        if (this.config.getBoolean("keep-frozen-chunk-cache")) {
            this.createFrozenChunkCacheIfNotExist();
        }
        (this.customGroups = new SamlConfiguration(this, 1, "custom_groups.yml")).loadFromFile();
        (this.nerferGoals = new SamlConfiguration(this, 1, "nerfer_goals.yml")).loadFromFile();
        (this.messages = new SamlConfiguration(this, 2, "messages.yml")).loadFromFile();
        this.tpsSupplier = new TpsSupplier(this);
        this.groupStore = new EntityGroupStore(this);
        this.registerCommands();
        this.registerListeners();
        this.addTasks();
        new Metrics((Plugin)this);
        logger().info("Successfully enabled.");
    }
    
    private void addTasks() {
        new CheckCacheStartupTask(this);
        new TpsFreezeTask(this);
        new PassiveFreezeTask(this);
        new CacheSavingTask(this);
        this.unfreezeOnShutdownTask = new UnfreezeOnShutdownTask(this);
        this.unnerfOnShutdownTask = new UnnerfOnShutdownTask(this);
        this.handleCacheOnShutdownTask = new HandleCacheOnShutdownTask(this);
    }
    
    private void registerCommands() {
        this.getCommand("saml").setExecutor((CommandExecutor)new SamlCommand(this));
        this.getCommand("saml").setPermission("saml.saml");
        this.getCommand("saml").setPermissionMessage(ChatColor.RED + "You don't have permission to use this command.");
        this.getCommand("saml").setTabCompleter(SamlCommand.tabCompleter);
    }
    
    private void registerListeners() {
        Bukkit.getPluginManager().registerEvents((Listener)new EventListener(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new SamlListener(this), (Plugin)this);
    }
    
    public SamlConfiguration getSamlConfig() {
        return this.config;
    }
    
    public SamlConfiguration getAdvancedConfig() {
        return this.advancedConfig;
    }
    
    public SamlConfiguration getCustomGroups() {
        return this.customGroups;
    }
    
    public SamlConfiguration getNerferGoals() {
        return this.nerferGoals;
    }
    
    public SamlConfiguration getSamlMessages() {
        return this.messages;
    }
    
    public EntityGroupStore getGroupStore() {
        return this.groupStore;
    }
    
    public void reloadSamlConfiguration() {
        this.config.loadFromFile();
        if (this.advancedConfig.isLoaded()) {
            this.advancedConfig.loadFromFile();
        }
        this.customGroups.loadFromFile();
        this.nerferGoals.loadFromFile();
        this.messages.loadFromFile();
        Bukkit.getPluginManager().callEvent((Event)new SamlConfigReloadEvent(this.config, this.advancedConfig, this.messages));
    }
    
    public void reloadTpsSupplier() {
        this.tpsSupplier.cancelTasks();
        this.tpsSupplier = new TpsSupplier(this);
    }
    
    public TpsSupplier getTpsSupplier() {
        return this.tpsSupplier;
    }
    
    public FrozenChunkCache getFrozenChunkCache() {
        return this.frozenChunkCache;
    }
    
    public void createFrozenChunkCacheIfNotExist() {
        if (this.frozenChunkCache == null) {
            this.frozenChunkCache = new FrozenChunkCache(new File(this.getDataFolder(), ".chunk-cache"), this, false);
        }
    }
    
    public void onDisable() {
        this.unfreezeOnShutdownTask.run();
        this.unnerfOnShutdownTask.run();
        this.handleCacheOnShutdownTask.run();
        logger().info("Successfully disabled.");
    }
    
    public static Logger logger() {
        return ((Saml)getPlugin((Class)Saml.class)).getLogger();
    }
}
