// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api;

import lombok.Generated;
import java.util.logging.Logger;
import org.jetbrains.annotations.Contract;
import java.io.File;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.UpdateChecker;
import eu.decentsoftware.holograms.metrics.charts.CustomChart;
import eu.decentsoftware.holograms.metrics.charts.SingleLineChart;
import eu.decentsoftware.holograms.metrics.bukkit.Metrics;
import eu.decentsoftware.holograms.api.utils.event.EventFactory;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.plugin.PluginManager;
import eu.decentsoftware.holograms.api.utils.BungeeUtils;
import eu.decentsoftware.holograms.api.listeners.WorldListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import eu.decentsoftware.holograms.api.listeners.PlayerListener;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.utils.DExecutor;
import eu.decentsoftware.holograms.api.nms.NMS;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.utils.tick.Ticker;
import eu.decentsoftware.holograms.api.nms.PacketListener;
import eu.decentsoftware.holograms.api.animations.AnimationManager;
import eu.decentsoftware.holograms.api.features.FeatureManager;
import eu.decentsoftware.holograms.api.commands.CommandManager;
import eu.decentsoftware.holograms.api.holograms.HologramManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class DecentHolograms
{
    private final JavaPlugin plugin;
    private HologramManager hologramManager;
    private CommandManager commandManager;
    private FeatureManager featureManager;
    private AnimationManager animationManager;
    private PacketListener packetListener;
    private Ticker ticker;
    private boolean updateAvailable;
    
    DecentHolograms(@NonNull final JavaPlugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        this.plugin = plugin;
    }
    
    void enable() {
        NMS.init();
        Settings.reload();
        Lang.reload();
        DExecutor.init(3);
        this.ticker = new Ticker();
        this.hologramManager = new HologramManager(this);
        this.commandManager = new CommandManager();
        this.featureManager = new FeatureManager();
        this.animationManager = new AnimationManager(this);
        this.packetListener = new PacketListener();
        final PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents((Listener)new PlayerListener(this), (Plugin)this.plugin);
        pm.registerEvents((Listener)new WorldListener(this.hologramManager), (Plugin)this.plugin);
        this.setupMetrics();
        this.checkForUpdates();
        BungeeUtils.init();
    }
    
    void disable() {
        this.packetListener.destroy();
        this.featureManager.destroy();
        this.hologramManager.destroy();
        this.animationManager.destroy();
        this.ticker.destroy();
        for (final Hologram hologram : Hologram.getCachedHolograms()) {
            hologram.destroy();
        }
        BungeeUtils.destroy();
        DExecutor.shutdownNow();
    }
    
    public void reload() {
        Settings.reload();
        Lang.reload();
        this.animationManager.reload();
        this.hologramManager.reload();
        this.featureManager.reload();
        EventFactory.fireReloadEvent();
    }
    
    private void setupMetrics() {
        final Metrics metrics = new Metrics(this.plugin, 12797);
        metrics.addCustomChart(new SingleLineChart("holograms", () -> Hologram.getCachedHolograms().size()));
    }
    
    private void checkForUpdates() {
        if (!Settings.CHECK_FOR_UPDATES) {
            return;
        }
        final UpdateChecker updateChecker = new UpdateChecker(this.getPlugin(), 96927);
        updateChecker.getVersion(ver -> {
            final String currentVersion = this.getPlugin().getDescription().getVersion();
            if (Common.isVersionHigher(currentVersion, ver)) {
                Lang.sendUpdateMessage((CommandSender)Bukkit.getConsoleSender());
                this.updateAvailable = true;
            }
        });
    }
    
    @Contract(pure = true)
    public File getDataFolder() {
        return this.plugin.getDataFolder();
    }
    
    @Contract(pure = true)
    public Logger getLogger() {
        return this.plugin.getLogger();
    }
    
    @Generated
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public HologramManager getHologramManager() {
        return this.hologramManager;
    }
    
    @Generated
    public CommandManager getCommandManager() {
        return this.commandManager;
    }
    
    @Generated
    public FeatureManager getFeatureManager() {
        return this.featureManager;
    }
    
    @Generated
    public AnimationManager getAnimationManager() {
        return this.animationManager;
    }
    
    @Generated
    public PacketListener getPacketListener() {
        return this.packetListener;
    }
    
    @Generated
    public Ticker getTicker() {
        return this.ticker;
    }
    
    @Generated
    public boolean isUpdateAvailable() {
        return this.updateAvailable;
    }
}
