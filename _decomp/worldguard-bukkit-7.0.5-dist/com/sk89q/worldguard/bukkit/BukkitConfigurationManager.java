// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.config.WorldConfiguration;
import java.util.Iterator;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.io.File;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import com.sk89q.worldedit.util.report.Unreported;
import com.sk89q.worldguard.config.YamlConfigurationManager;

public class BukkitConfigurationManager extends YamlConfigurationManager
{
    @Unreported
    private WorldGuardPlugin plugin;
    @Unreported
    private ConcurrentMap<String, BukkitWorldConfiguration> worlds;
    private boolean hasCommandBookGodMode;
    boolean extraStats;
    boolean timedSessionHandlers;
    
    public BukkitConfigurationManager(final WorldGuardPlugin plugin) {
        this.worlds = new ConcurrentHashMap<String, BukkitWorldConfiguration>();
        this.plugin = plugin;
    }
    
    public Collection<BukkitWorldConfiguration> getWorldConfigs() {
        return this.worlds.values();
    }
    
    @Override
    public void load() {
        super.load();
        this.extraStats = this.getConfig().getBoolean("custom-metrics-charts", true);
        this.timedSessionHandlers = this.getConfig().getBoolean("extra-timings.session-handlers", true);
    }
    
    @Override
    public File getDataFolder() {
        return this.plugin.getDataFolder();
    }
    
    @Override
    public void copyDefaults() {
        this.plugin.createDefaultConfiguration(new File(this.plugin.getDataFolder(), "config.yml"), "config.yml");
    }
    
    @Override
    public void unload() {
        this.worlds.clear();
    }
    
    @Override
    public void postLoad() {
        for (final World world : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
            this.get(world);
        }
        this.getConfig().save();
    }
    
    @Override
    public BukkitWorldConfiguration get(final World world) {
        final String worldName = world.getName();
        BukkitWorldConfiguration config = this.worlds.get(worldName);
        BukkitWorldConfiguration newConfig = null;
        while (config == null) {
            if (newConfig == null) {
                newConfig = new BukkitWorldConfiguration(this.plugin, worldName, this.getConfig());
            }
            this.worlds.putIfAbsent(world.getName(), newConfig);
            config = this.worlds.get(world.getName());
        }
        return config;
    }
    
    public void updateCommandBookGodMode() {
        try {
            if (this.plugin.getServer().getPluginManager().isPluginEnabled("CommandBook")) {
                Class.forName("com.sk89q.commandbook.GodComponent");
                this.hasCommandBookGodMode = true;
                return;
            }
        }
        catch (final ClassNotFoundException ex) {}
        this.hasCommandBookGodMode = false;
    }
    
    public boolean hasCommandBookGodMode() {
        return this.hasCommandBookGodMode;
    }
}
