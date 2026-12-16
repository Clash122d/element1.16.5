// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core;

import me.filoghost.holographicdisplays.core.base.BaseHologram;
import com.gmail.filoghost.holographicdisplays.api.internal.HologramsAPIProvider;
import me.filoghost.holographicdisplays.core.api.v2.V2HologramsAPIProvider;
import java.util.Iterator;
import me.filoghost.holographicdisplays.api.internal.HolographicDisplaysAPIProvider;
import me.filoghost.holographicdisplays.core.api.current.DefaultHolographicDisplaysAPIProvider;
import me.filoghost.holographicdisplays.core.listener.ChunkListener;
import org.bukkit.event.Listener;
import me.filoghost.holographicdisplays.core.listener.PlayerListener;
import me.filoghost.holographicdisplays.core.tick.TickingTask;
import me.filoghost.holographicdisplays.nms.common.PacketListener;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.core.placeholder.tracking.ActivePlaceholderTracker;
import me.filoghost.holographicdisplays.core.tick.TickClock;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderRegistry;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.FCommonsPlugin;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.api.v2.V2HologramManager;
import me.filoghost.holographicdisplays.core.api.current.APIHologramManager;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.nms.common.NMSManager;

public class HolographicDisplaysCore
{
    private NMSManager nmsManager;
    private LineTrackerManager lineTrackerManager;
    private APIHologramManager apiHologramManager;
    private V2HologramManager v2HologramManager;
    
    public void enable(final Plugin plugin, final ErrorCollector errorCollector) throws FCommonsPlugin.PluginEnableException {
        try {
            this.nmsManager = NMSVersion.getCurrent().createNMSManager(errorCollector);
        }
        catch (final NMSVersion.UnknownVersionException e) {
            throw new FCommonsPlugin.PluginEnableException(new String[] { "Holographic Displays only supports Spigot from 1.8 to 1.19.3." });
        }
        catch (final NMSVersion.OutdatedVersionException e2) {
            throw new FCommonsPlugin.PluginEnableException(new String[] { "Holographic Displays only supports " + e2.getMinimumSupportedVersion() + " and above." });
        }
        catch (final Throwable t) {
            throw new FCommonsPlugin.PluginEnableException(t, new String[] { "Couldn't initialize the NMS manager." });
        }
        final PlaceholderRegistry placeholderRegistry = new PlaceholderRegistry();
        final TickClock tickClock = new TickClock();
        final ActivePlaceholderTracker placeholderTracker = new ActivePlaceholderTracker(placeholderRegistry, tickClock);
        final LineClickListener lineClickListener = new LineClickListener();
        this.lineTrackerManager = new LineTrackerManager(this.nmsManager, placeholderTracker, lineClickListener);
        this.apiHologramManager = new APIHologramManager(this.lineTrackerManager);
        this.v2HologramManager = new V2HologramManager(this.lineTrackerManager);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.nmsManager.injectPacketListener(player, lineClickListener);
        }
        final TickingTask tickingTask = new TickingTask(tickClock, placeholderTracker, this.lineTrackerManager, lineClickListener);
        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, (Runnable)tickingTask, 0L, 1L);
        Bukkit.getPluginManager().registerEvents((Listener)new PlayerListener(this.nmsManager, lineClickListener, tickingTask), plugin);
        Bukkit.getPluginManager().registerEvents((Listener)new ChunkListener(plugin, this.apiHologramManager, this.v2HologramManager), plugin);
        HolographicDisplaysAPIProvider.setImplementation(new DefaultHolographicDisplaysAPIProvider(this.apiHologramManager, placeholderRegistry));
        this.enableLegacyAPI(this.v2HologramManager, placeholderRegistry);
    }
    
    private void enableLegacyAPI(final V2HologramManager hologramManager, final PlaceholderRegistry placeholderRegistry) {
        HologramsAPIProvider.setImplementation(new V2HologramsAPIProvider(hologramManager, placeholderRegistry));
    }
    
    public void setSpaceBetweenHologramLines(final double spaceBetweenLines) {
        CoreGlobalConfig.spaceBetweenLines = spaceBetweenLines;
        for (final BaseHologram hologram : this.apiHologramManager.getHolograms()) {
            hologram.getLines().updatePositions();
        }
        for (final BaseHologram hologram : this.v2HologramManager.getHolograms()) {
            hologram.getLines().updatePositions();
        }
    }
    
    public void setMaxViewRange(final int maxViewRange) {
        CoreGlobalConfig.maxViewRange = maxViewRange;
    }
    
    public void disable() {
        if (this.lineTrackerManager != null) {
            this.lineTrackerManager.resetViewersAndSendDestroyPackets();
        }
        if (this.nmsManager != null) {
            for (final Player player : Bukkit.getOnlinePlayers()) {
                this.nmsManager.uninjectPacketListener(player);
            }
        }
    }
}
