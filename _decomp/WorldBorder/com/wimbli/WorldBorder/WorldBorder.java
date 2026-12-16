// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public class WorldBorder extends JavaPlugin
{
    public static volatile WorldBorder plugin;
    public static volatile WBCommand wbCommand;
    private BlockPlaceListener blockPlaceListener;
    private MobSpawnListener mobSpawnListener;
    
    public WorldBorder() {
        this.blockPlaceListener = null;
        this.mobSpawnListener = null;
    }
    
    public void onEnable() {
        if (WorldBorder.plugin == null) {
            WorldBorder.plugin = this;
        }
        if (WorldBorder.wbCommand == null) {
            WorldBorder.wbCommand = new WBCommand();
        }
        Config.load(this, false);
        this.getCommand("wborder").setExecutor((CommandExecutor)WorldBorder.wbCommand);
        this.getServer().getPluginManager().registerEvents((Listener)new WBListener(), (Plugin)this);
        if (Config.preventBlockPlace()) {
            this.enableBlockPlaceListener(true);
        }
        if (Config.preventMobSpawn()) {
            this.enableMobSpawnListener(true);
        }
        DynMapFeatures.setup();
        final Location spawn = this.getServer().getWorlds().get(0).getSpawnLocation();
        Config.log("For reference, the main world's spawn location is at X: " + Config.coord.format(spawn.getX()) + " Y: " + Config.coord.format(spawn.getY()) + " Z: " + Config.coord.format(spawn.getZ()));
    }
    
    public void onDisable() {
        DynMapFeatures.removeAllBorders();
        Config.StopBorderTimer();
        Config.StoreFillTask();
        Config.StopFillTask();
    }
    
    public BorderData getWorldBorder(final String worldName) {
        return Config.Border(worldName);
    }
    
    @Deprecated
    public BorderData GetWorldBorder(final String worldName) {
        return this.getWorldBorder(worldName);
    }
    
    public void enableBlockPlaceListener(final boolean enable) {
        if (enable) {
            this.getServer().getPluginManager().registerEvents((Listener)(this.blockPlaceListener = new BlockPlaceListener()), (Plugin)this);
        }
        else if (this.blockPlaceListener != null) {
            this.blockPlaceListener.unregister();
        }
    }
    
    public void enableMobSpawnListener(final boolean enable) {
        if (enable) {
            this.getServer().getPluginManager().registerEvents((Listener)(this.mobSpawnListener = new MobSpawnListener()), (Plugin)this);
        }
        else if (this.mobSpawnListener != null) {
            this.mobSpawnListener.unregister();
        }
    }
    
    static {
        WorldBorder.plugin = null;
        WorldBorder.wbCommand = null;
    }
}
