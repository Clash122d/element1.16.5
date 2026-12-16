// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.bukkit.regions.plotsquared.PlotSquaredFeature;
import com.fastasyncworldedit.core.util.WEManager;
import com.plotsquared.core.PlotSquared;
import com.fastasyncworldedit.core.queue.implementation.preloader.AsyncPreloader;
import java.util.UUID;
import com.sk89q.worldedit.bukkit.BukkitPlayer;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.function.Supplier;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import org.bukkit.event.world.WorldLoadEvent;
import com.fastasyncworldedit.bukkit.regions.GriefDefenderFeature;
import com.fastasyncworldedit.bukkit.regions.GriefPreventionFeature;
import com.fastasyncworldedit.bukkit.regions.ResidenceFeature;
import com.fastasyncworldedit.bukkit.regions.TownyFeature;
import com.fastasyncworldedit.bukkit.regions.WorldGuardFeature;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.fastasyncworldedit.bukkit.util.BukkitTaskManager;
import java.util.Iterator;
import java.util.List;
import io.papermc.paper.datapack.Datapack;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.io.File;
import org.bukkit.plugin.PluginManager;
import com.fastasyncworldedit.bukkit.util.image.BukkitImageViewer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.fastasyncworldedit.core.util.image.ImageViewer;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.bukkit.adapter.BukkitQueueHandler;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import com.fastasyncworldedit.bukkit.listener.ChunkListener9;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.bukkit.adapter.NMSAdapter;
import com.fastasyncworldedit.bukkit.util.MinecraftVersion;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.bukkit.listener.RenderListener;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.fastasyncworldedit.bukkit.listener.BrushListener;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.queue.implementation.preloader.Preloader;
import com.fastasyncworldedit.bukkit.util.ItemUtil;
import com.fastasyncworldedit.core.FAWEPlatformAdapterImpl;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;
import org.bukkit.event.Listener;
import com.fastasyncworldedit.core.IFawe;

public class FaweBukkit implements IFawe, Listener
{
    private static final Logger LOGGER;
    private final Plugin plugin;
    private final boolean chunksStretched;
    private final FAWEPlatformAdapterImpl platformAdapter;
    private ItemUtil itemUtil;
    private Preloader preloader;
    private volatile boolean keepUnloaded;
    
    public FaweBukkit(final Plugin plugin) {
        this.plugin = plugin;
        try {
            Fawe.set(this);
            Fawe.setupInjector();
            try {
                new BrushListener(plugin);
            }
            catch (final Throwable e) {
                FaweBukkit.LOGGER.error("Brush Listener Failed", e);
            }
            if (PaperLib.isPaper() && Settings.settings().EXPERIMENTAL.DYNAMIC_CHUNK_RENDERING > 1) {
                new RenderListener(plugin);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            Bukkit.getServer().shutdown();
        }
        final MinecraftVersion version = MinecraftVersion.getCurrent();
        this.chunksStretched = version.isEqualOrHigherThan(MinecraftVersion.NETHER);
        this.platformAdapter = new NMSAdapter();
        TaskManager.taskManager().later(this::setupPlotSquared, 0);
        TaskManager.taskManager().task(() -> {
            Settings.settings().PROTOCOL_SUPPORT_FIX = Bukkit.getPluginManager().isPluginEnabled("ProtocolSupport");
            Bukkit.getPluginManager().registerEvents((Listener)this, this.plugin);
            new ChunkListener9();
            return;
        });
        if (version.isEqualOrHigherThan(MinecraftVersion.CAVES_18) && Settings.settings().HISTORY.SMALL_EDITS) {
            FaweBukkit.LOGGER.warn("Small-edits enabled (maximum y range of 0 -> 256) with 1.18 world heights. Are you sure?");
        }
    }
    
    @Override
    public QueueHandler getQueueHandler() {
        return new BukkitQueueHandler();
    }
    
    @Override
    public synchronized ImageViewer getImageViewer(final Player player) {
        try {
            final PluginManager manager = Bukkit.getPluginManager();
            if (manager.getPlugin("PacketListenerApi") == null) {
                FaweBukkit.LOGGER.error("PacketListener not found! Please install PacketListenerAPI v3.7.6 or above before attempting to complete image-related edits");
            }
            if (manager.getPlugin("MapManager") == null) {
                FaweBukkit.LOGGER.error("MapManager not found! Please install PacketListenerAPI v1.7.8 or above before attempting to complete image-related edits");
            }
            return new BukkitImageViewer(BukkitAdapter.adapt(player));
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    @Override
    public File getDirectory() {
        return this.plugin.getDataFolder();
    }
    
    public ItemUtil getItemUtil() {
        ItemUtil tmp = this.itemUtil;
        if (tmp == null) {
            try {
                tmp = (this.itemUtil = new ItemUtil());
            }
            catch (final Throwable e) {
                Settings.settings().EXPERIMENTAL.PERSISTENT_BRUSHES = false;
                FaweBukkit.LOGGER.error("Persistent Brushes Failed", e);
            }
        }
        return tmp;
    }
    
    @Override
    public String getDebugInfo() {
        final StringBuilder msg = new StringBuilder();
        msg.append("# FastAsyncWorldEdit Information\n");
        msg.append(Fawe.instance().getVersion()).append("\n\n");
        final List<Plugin> plugins = new ArrayList<Plugin>();
        Collections.addAll(plugins, Bukkit.getServer().getPluginManager().getPlugins());
        plugins.sort(Comparator.comparing((Function<? super Plugin, ? extends Comparable>)Plugin::getName));
        msg.append("Server Version: ").append(Bukkit.getVersion()).append("\n");
        msg.append("Plugins (").append(plugins.size()).append("):\n");
        for (final Plugin p : plugins) {
            msg.append(" - ").append(p.getName()).append(":").append("\n").append("  \u2022 Version: ").append(p.getDescription().getVersion()).append("\n").append("  \u2022 Enabled: ").append(p.isEnabled()).append("\n").append("  \u2022 Main: ").append(p.getDescription().getMain()).append("\n").append("  \u2022 Authors: ").append(p.getDescription().getAuthors()).append("\n").append("  \u2022 Load Before: ").append(p.getDescription().getLoadBefore()).append("\n").append("  \u2022 Dependencies: ").append(p.getDescription().getDepend()).append("\n").append("  \u2022 Soft Dependencies: ").append(p.getDescription().getSoftDepend()).append("\n").append("  \u2022 Provides: ").append(p.getDescription().getProvides()).append("\n");
        }
        final int dataVersion = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getDataVersion();
        if (dataVersion >= 2586 && PaperLib.isPaper()) {
            final Collection<Datapack> datapacks = Bukkit.getServer().getDatapackManager().getEnabledPacks();
            msg.append("Enabled Datapacks (").append(datapacks.size()).append("):\n");
            for (final Datapack dp : datapacks) {
                msg.append(" - ").append(dp.getName()).append("\n");
            }
        }
        return msg.toString();
    }
    
    @Override
    public TaskManager getTaskManager() {
        return new BukkitTaskManager(this.plugin);
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public Collection<FaweMaskManager> getMaskManagers() {
        final Plugin worldguardPlugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
        final ArrayList<FaweMaskManager> managers = new ArrayList<FaweMaskManager>();
        if (worldguardPlugin != null && worldguardPlugin.isEnabled()) {
            try {
                managers.add(new WorldGuardFeature(worldguardPlugin));
                FaweBukkit.LOGGER.info("Attempting to use plugin 'WorldGuard'");
            }
            catch (final Throwable t) {}
        }
        final Plugin townyPlugin = Bukkit.getServer().getPluginManager().getPlugin("Towny");
        if (townyPlugin != null && townyPlugin.isEnabled()) {
            try {
                managers.add(new TownyFeature(townyPlugin));
                FaweBukkit.LOGGER.info("Attempting to use plugin 'Towny'");
            }
            catch (final Throwable t2) {}
        }
        final Plugin residencePlugin = Bukkit.getServer().getPluginManager().getPlugin("Residence");
        if (residencePlugin != null && residencePlugin.isEnabled()) {
            try {
                managers.add(new ResidenceFeature(residencePlugin, this));
                FaweBukkit.LOGGER.info("Attempting to use plugin 'Residence'");
            }
            catch (final Throwable t3) {}
        }
        final Plugin griefpreventionPlugin = Bukkit.getServer().getPluginManager().getPlugin("GriefPrevention");
        if (griefpreventionPlugin != null && griefpreventionPlugin.isEnabled()) {
            try {
                managers.add(new GriefPreventionFeature(griefpreventionPlugin));
                FaweBukkit.LOGGER.info("Attempting to use plugin 'GriefPrevention'");
            }
            catch (final Throwable t4) {}
        }
        final Plugin griefdefenderPlugin = Bukkit.getServer().getPluginManager().getPlugin("GriefDefender");
        if (griefdefenderPlugin != null && griefdefenderPlugin.isEnabled()) {
            try {
                managers.add(new GriefDefenderFeature(griefdefenderPlugin));
                FaweBukkit.LOGGER.info("Attempting to use plugin 'GriefDefender'");
            }
            catch (final Throwable t5) {}
        }
        return managers;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorldLoad(final WorldLoadEvent event) {
        if (this.keepUnloaded) {
            final World world = event.getWorld();
            world.setKeepSpawnInMemory(false);
        }
    }
    
    public synchronized <T> T createWorldUnloaded(final Supplier<T> task) {
        this.keepUnloaded = true;
        try {
            return task.get();
        }
        finally {
            this.keepUnloaded = false;
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final org.bukkit.entity.Player player = event.getPlayer();
        final BukkitPlayer wePlayer = BukkitAdapter.adapt(player);
        wePlayer.unregister();
    }
    
    @Override
    public String getPlatform() {
        return "Bukkit";
    }
    
    @Override
    public UUID getUUID(final String name) {
        return Bukkit.getOfflinePlayer(name).getUniqueId();
    }
    
    @Override
    public String getName(final UUID uuid) {
        return Bukkit.getOfflinePlayer(uuid).getName();
    }
    
    @Override
    public Preloader getPreloader(final boolean initialise) {
        if (!PaperLib.isPaper()) {
            return null;
        }
        if (this.preloader == null && initialise) {
            return this.preloader = new AsyncPreloader();
        }
        return this.preloader;
    }
    
    @Override
    public boolean isChunksStretched() {
        return this.chunksStretched;
    }
    
    @Override
    public FAWEPlatformAdapterImpl getPlatformAdapter() {
        return this.platformAdapter;
    }
    
    private void setupPlotSquared() {
        final Plugin plotSquared = this.plugin.getServer().getPluginManager().getPlugin("PlotSquared");
        if (plotSquared == null) {
            return;
        }
        if (PlotSquared.get().getVersion().version[0] == 6) {
            WEManager.weManager().addManager(new PlotSquaredFeature());
            FaweBukkit.LOGGER.info("Plugin 'PlotSquared' v6 found. Using it now.");
        }
        else {
            FaweBukkit.LOGGER.error("Incompatible version of PlotSquared found. Please use PlotSquared v6.");
            FaweBukkit.LOGGER.info("https://www.spigotmc.org/resources/77506/");
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
