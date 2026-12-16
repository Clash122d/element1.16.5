// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tick;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import me.filoghost.holographicdisplays.core.CoreGlobalConfig;
import org.bukkit.Bukkit;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.placeholder.tracking.ActivePlaceholderTracker;

public class TickingTask implements Runnable
{
    private final TickClock tickClock;
    private final ActivePlaceholderTracker placeholderTracker;
    private final LineTrackerManager lineTrackerManager;
    private final LineClickListener lineClickListener;
    private final List<CachedPlayer> onlinePlayers;
    private long lastErrorLogTick;
    
    public TickingTask(final TickClock tickClock, final ActivePlaceholderTracker placeholderTracker, final LineTrackerManager lineTrackerManager, final LineClickListener lineClickListener) {
        this.tickClock = tickClock;
        this.placeholderTracker = placeholderTracker;
        this.lineTrackerManager = lineTrackerManager;
        this.lineClickListener = lineClickListener;
        this.onlinePlayers = new ArrayList<CachedPlayer>();
    }
    
    public void onPlayerJoin(final Player player) {
        this.onlinePlayers.add(new CachedPlayer(player));
    }
    
    public void onPlayerQuit(final Player player) {
        final Iterator<CachedPlayer> iterator = this.onlinePlayers.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getBukkitPlayer() == player) {
                iterator.remove();
                break;
            }
        }
        this.lineTrackerManager.removeViewer(player);
    }
    
    public void onPlayerRespawn(final Player player) {
        this.lineTrackerManager.removeViewer(player);
    }
    
    @Override
    public void run() {
        this.tickClock.incrementTick();
        this.placeholderTracker.clearOutdatedEntries();
        final List<CachedPlayer> movedPlayers = new ArrayList<CachedPlayer>();
        for (final CachedPlayer onlinePlayer : this.onlinePlayers) {
            if (onlinePlayer.isMovedLastTick()) {
                movedPlayers.add(onlinePlayer);
            }
        }
        int maxViewRange = (Bukkit.getViewDistance() - 1) * 16;
        if (maxViewRange > CoreGlobalConfig.maxViewRange) {
            maxViewRange = CoreGlobalConfig.maxViewRange;
        }
        try {
            this.lineTrackerManager.update(this.onlinePlayers, movedPlayers, maxViewRange);
        }
        catch (final Throwable t) {
            if (this.tickClock.getCurrentTick() - this.lastErrorLogTick >= 20L) {
                this.lastErrorLogTick = this.tickClock.getCurrentTick();
                Log.severe("Error while ticking holograms", t);
            }
        }
        this.placeholderTracker.clearInactivePlaceholders();
        this.lineClickListener.processQueuedClickEvents();
        for (final CachedPlayer onlinePlayer2 : this.onlinePlayers) {
            onlinePlayer2.onTick();
        }
    }
}
