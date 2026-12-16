// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import java.util.Objects;
import org.bukkit.GameMode;
import java.util.Collection;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;
import java.util.List;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import me.filoghost.holographicdisplays.core.base.BaseHologramLine;
import java.util.HashMap;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import org.bukkit.entity.Player;
import java.util.Map;

public abstract class LineTracker<T extends Viewer>
{
    private final Map<Player, T> viewers;
    private final Viewers<T> iterableViewers;
    private String positionWorldName;
    protected PositionCoordinates positionCoordinates;
    private boolean positionChanged;
    private boolean inLoadedChunk;
    private int lastVisibilitySettingsVersion;
    
    protected LineTracker() {
        this.viewers = new HashMap<Player, T>();
        this.iterableViewers = new DelegateViewers<T>(this.viewers.values());
    }
    
    protected abstract BaseHologramLine getLine();
    
    final boolean shouldBeRemoved() {
        return this.getLine().isDeleted();
    }
    
    @MustBeInvokedByOverriders
    public void onRemoval() {
        this.resetViewersAndSendDestroyPackets();
    }
    
    @MustBeInvokedByOverriders
    protected void update(final List<CachedPlayer> onlinePlayers, final List<CachedPlayer> movedPlayers, final int maxViewRange) {
        boolean sendChangesPackets = false;
        if (this.getLine().hasChanged()) {
            this.getLine().clearChanged();
            this.detectChanges();
            sendChangesPackets = true;
        }
        if (this.hasViewers()) {
            final boolean textChanged = this.updatePlaceholders();
            if (textChanged) {
                sendChangesPackets = true;
            }
        }
        if (sendChangesPackets && this.hasViewers()) {
            this.sendChangesPackets(this.iterableViewers);
        }
        this.modifyViewersAndSendPackets(onlinePlayers, movedPlayers, maxViewRange);
        if (sendChangesPackets) {
            this.clearDetectedChanges();
        }
    }
    
    protected abstract boolean updatePlaceholders();
    
    private void modifyViewersAndSendPackets(final List<CachedPlayer> onlinePlayers, final List<CachedPlayer> movedPlayers, final int maxViewRange) {
        if (!this.getLine().isInLoadedChunk()) {
            if (this.inLoadedChunk) {
                this.inLoadedChunk = false;
                this.resetViewersAndSendDestroyPackets();
            }
            return;
        }
        boolean checkAllPlayers = false;
        if (!this.inLoadedChunk) {
            this.inLoadedChunk = true;
            checkAllPlayers = true;
        }
        final int visibilitySettingsVersion = this.getLine().getVisibilitySettings().getVersion();
        if (visibilitySettingsVersion != this.lastVisibilitySettingsVersion) {
            this.lastVisibilitySettingsVersion = visibilitySettingsVersion;
            checkAllPlayers = true;
        }
        if (this.positionChanged) {
            checkAllPlayers = true;
        }
        List<CachedPlayer> playersToCheck;
        if (checkAllPlayers) {
            playersToCheck = onlinePlayers;
        }
        else {
            playersToCheck = movedPlayers;
        }
        MutableViewers<T> addedPlayers = null;
        MutableViewers<T> removedPlayers = null;
        for (int size = playersToCheck.size(), i = 0; i < size; ++i) {
            final CachedPlayer player = playersToCheck.get(i);
            final Player bukkitPlayer = player.getBukkitPlayer();
            if (this.shouldTrackPlayer(player, maxViewRange)) {
                if (!this.viewers.containsKey(bukkitPlayer)) {
                    final T viewer = this.createViewer(player);
                    this.viewers.put(bukkitPlayer, viewer);
                    if (addedPlayers == null) {
                        addedPlayers = new MutableViewers<T>();
                    }
                    addedPlayers.add(viewer);
                }
            }
            else if (this.viewers.containsKey(bukkitPlayer)) {
                final T viewer = this.viewers.remove(bukkitPlayer);
                if (removedPlayers == null) {
                    removedPlayers = new MutableViewers<T>();
                }
                removedPlayers.add(viewer);
            }
        }
        if (addedPlayers != null) {
            this.sendSpawnPackets(addedPlayers);
        }
        if (removedPlayers != null) {
            this.sendDestroyPackets(removedPlayers);
        }
    }
    
    private boolean shouldTrackPlayer(final CachedPlayer player, final int maxViewRange) {
        final Location playerLocation = player.getLocation();
        if (playerLocation == null || playerLocation.getWorld() != this.getLine().getWorldIfLoaded()) {
            return false;
        }
        double viewRange = this.getViewRange();
        if (viewRange > maxViewRange) {
            viewRange = maxViewRange;
        }
        final double diffX = Math.abs(playerLocation.getX() - this.positionCoordinates.getX());
        final double diffZ = Math.abs(playerLocation.getZ() - this.positionCoordinates.getZ());
        return diffX <= viewRange && diffZ <= viewRange && this.getLine().isVisibleTo(player.getBukkitPlayer());
    }
    
    protected abstract double getViewRange();
    
    protected abstract T createViewer(final CachedPlayer p0);
    
    protected final boolean hasViewers() {
        return !this.viewers.isEmpty();
    }
    
    protected final Collection<T> getViewers() {
        return this.viewers.values();
    }
    
    protected final boolean isViewer(final Player player) {
        return this.viewers.containsKey(player);
    }
    
    protected final void removeViewer(final Player player) {
        this.viewers.remove(player);
    }
    
    protected boolean canInteract(final Player player) {
        return !this.getLine().isDeleted() && player.isOnline() && player.getGameMode() != GameMode.SPECTATOR && this.isViewer(player) && this.getLine().isVisibleTo(player);
    }
    
    @MustBeInvokedByOverriders
    protected void detectChanges() {
        final PositionCoordinates positionCoordinates = this.getLine().getCoordinates();
        if (!Objects.equals(this.positionCoordinates, positionCoordinates)) {
            this.positionCoordinates = positionCoordinates;
            this.positionChanged = true;
        }
        final String positionWorldName = this.getLine().getWorldName();
        if (!Objects.equals(this.positionWorldName, positionWorldName)) {
            this.positionWorldName = positionWorldName;
            this.positionChanged = true;
        }
    }
    
    @MustBeInvokedByOverriders
    protected void clearDetectedChanges() {
        this.positionChanged = false;
    }
    
    protected final void resetViewersAndSendDestroyPackets() {
        if (!this.hasViewers()) {
            return;
        }
        this.sendDestroyPackets(this.iterableViewers);
        this.viewers.clear();
    }
    
    protected abstract void sendSpawnPackets(final Viewers<T> p0);
    
    protected abstract void sendDestroyPackets(final Viewers<T> p0);
    
    @MustBeInvokedByOverriders
    protected void sendChangesPackets(final Viewers<T> viewers) {
        if (this.positionChanged) {
            this.sendPositionChangePackets(viewers);
        }
    }
    
    protected abstract void sendPositionChangePackets(final Viewers<T> p0);
}
