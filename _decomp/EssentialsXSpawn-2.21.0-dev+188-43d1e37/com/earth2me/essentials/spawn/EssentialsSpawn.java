// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import org.bukkit.event.EventException;
import org.bukkit.event.Event;
import org.bukkit.Location;
import com.earth2me.essentials.IEssentialsModule;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import org.bukkit.event.EventPriority;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;
import com.earth2me.essentials.IConf;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import com.earth2me.essentials.EssentialsLogger;
import com.earth2me.essentials.metrics.MetricsWrapper;
import net.ess3.api.IEssentials;
import org.bukkit.plugin.java.JavaPlugin;

public class EssentialsSpawn extends JavaPlugin implements IEssentialsSpawn
{
    private transient IEssentials ess;
    private transient SpawnStorage spawns;
    private transient MetricsWrapper metrics;
    
    public EssentialsSpawn() {
        this.metrics = null;
    }
    
    public void onEnable() {
        EssentialsLogger.updatePluginLogger((Plugin)this);
        final PluginManager pluginManager = this.getServer().getPluginManager();
        this.ess = (IEssentials)pluginManager.getPlugin("Essentials");
        if (!this.getDescription().getVersion().equals(this.ess.getDescription().getVersion())) {
            this.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("versionMismatchAll", new Object[0])));
        }
        if (!this.ess.isEnabled()) {
            this.setEnabled(false);
            return;
        }
        this.spawns = new SpawnStorage(this.ess);
        this.ess.addReloadListener((IConf)this.spawns);
        final EssentialsSpawnPlayerListener playerListener = new EssentialsSpawnPlayerListener(this.ess, this.spawns);
        final EventPriority respawnPriority = this.ess.getSettings().getRespawnPriority();
        if (respawnPriority != null) {
            pluginManager.registerEvent((Class)PlayerRespawnEvent.class, (Listener)playerListener, respawnPriority, (ll, event) -> ((EssentialsSpawnPlayerListener)ll).onPlayerRespawn((PlayerRespawnEvent)event), (Plugin)this);
        }
        final EventPriority joinPriority = this.ess.getSettings().getSpawnJoinPriority();
        if (joinPriority != null) {
            pluginManager.registerEvent((Class)PlayerJoinEvent.class, (Listener)playerListener, joinPriority, (ll, event) -> ((EssentialsSpawnPlayerListener)ll).onPlayerJoin((PlayerJoinEvent)event), (Plugin)this);
        }
        if (this.metrics == null) {
            this.metrics = new MetricsWrapper((JavaPlugin)this, 3817, true);
        }
    }
    
    public static Logger getWrappedLogger() {
        try {
            return (Logger)EssentialsLogger.getLoggerProvider("EssentialsSpawn");
        }
        catch (final Throwable ignored) {
            return Logger.getLogger("EssentialsSpawn");
        }
    }
    
    public void onDisable() {
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String commandLabel, final String[] args) {
        this.metrics.markCommand(command.getName(), true);
        return this.ess.onCommandEssentials(sender, command, commandLabel, args, EssentialsSpawn.class.getClassLoader(), "com.earth2me.essentials.spawn.Command", "essentials.", (IEssentialsModule)this.spawns);
    }
    
    public void setSpawn(final Location loc, final String group) {
        if (group == null) {
            throw new IllegalArgumentException("Null group");
        }
        this.spawns.setSpawn(loc, group);
    }
    
    public Location getSpawn(final String group) {
        if (group == null) {
            throw new IllegalArgumentException("Null group");
        }
        return this.spawns.getSpawn(group);
    }
}
