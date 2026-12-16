// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints;

import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.List;
import org.black_ixx.playerpoints.event.PlayerPointsResetEvent;
import org.black_ixx.playerpoints.util.PointsUtils;
import java.util.Iterator;
import java.util.Collection;
import org.black_ixx.playerpoints.manager.DataManager;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.event.PlayerPointsChangeEvent;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public class PlayerPointsAPI
{
    private final PlayerPoints plugin;
    
    public PlayerPointsAPI(final PlayerPoints plugin) {
        this.plugin = plugin;
    }
    
    public boolean give(@NotNull final UUID playerId, final int amount) {
        Objects.requireNonNull(playerId);
        final PlayerPointsChangeEvent event = new PlayerPointsChangeEvent(playerId, amount);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled() && this.plugin.getManager(DataManager.class).offsetPoints(playerId, event.getChange());
    }
    
    @NotNull
    public boolean giveAll(@NotNull final Collection<UUID> playerIds, final int amount) {
        Objects.requireNonNull(playerIds);
        boolean success = false;
        for (final UUID uuid : playerIds) {
            success |= this.give(uuid, amount);
        }
        return success;
    }
    
    public boolean take(@NotNull final UUID playerId, final int amount) {
        Objects.requireNonNull(playerId);
        return this.give(playerId, -amount);
    }
    
    public int look(@NotNull final UUID playerId) {
        Objects.requireNonNull(playerId);
        return this.plugin.getManager(DataManager.class).getEffectivePoints(playerId);
    }
    
    public String lookFormatted(@NotNull final UUID playerId) {
        Objects.requireNonNull(playerId);
        return PointsUtils.formatPoints(this.plugin.getManager(DataManager.class).getEffectivePoints(playerId));
    }
    
    public String lookShorthand(@NotNull final UUID playerId) {
        Objects.requireNonNull(playerId);
        return PointsUtils.formatPointsShorthand(this.plugin.getManager(DataManager.class).getEffectivePoints(playerId));
    }
    
    public boolean pay(@NotNull final UUID source, @NotNull final UUID target, final int amount) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);
        if (!this.take(source, amount)) {
            return false;
        }
        if (!this.give(target, amount)) {
            this.give(source, amount);
            return false;
        }
        return true;
    }
    
    public boolean set(@NotNull final UUID playerId, final int amount) {
        Objects.requireNonNull(playerId);
        final DataManager dataManager = this.plugin.getManager(DataManager.class);
        final int points = dataManager.getEffectivePoints(playerId);
        final PlayerPointsChangeEvent event = new PlayerPointsChangeEvent(playerId, amount - points);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled() && dataManager.setPoints(playerId, points + event.getChange());
    }
    
    public boolean reset(@NotNull final UUID playerId) {
        Objects.requireNonNull(playerId);
        final PlayerPointsResetEvent event = new PlayerPointsResetEvent(playerId);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled() && this.plugin.getManager(DataManager.class).setPoints(playerId, 0);
    }
    
    public List<SortedPlayer> getTopSortedPoints(final int limit) {
        return this.plugin.getManager(DataManager.class).getTopSortedPoints(limit);
    }
    
    public List<SortedPlayer> getTopSortedPoints() {
        return this.plugin.getManager(DataManager.class).getTopSortedPoints(null);
    }
}
