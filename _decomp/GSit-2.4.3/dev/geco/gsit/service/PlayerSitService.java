// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import org.bukkit.entity.Entity;
import dev.geco.gsit.api.event.PlayerStopPlayerSitEvent;
import java.util.Objects;
import dev.geco.gsit.api.event.PrePlayerStopPlayerSitEvent;
import dev.geco.gsit.api.event.PlayerPlayerSitEvent;
import org.bukkit.event.Event;
import dev.geco.gsit.api.event.PrePlayerPlayerSitEvent;
import java.util.Iterator;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.AbstractMap;
import java.util.UUID;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;

public class PlayerSitService
{
    public static final String PLAYERSIT_ENTITY_TAG = "GSit_PlayerSeatEntity";
    private final GSitMain gSitMain;
    private final int seatEntityStackCount;
    private final HashMap<UUID, AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>> bottomToTopStacks;
    private final HashMap<UUID, AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>> topToBottomStacks;
    private final Set<Player> preventDismountStackPlayers;
    private final HashMap<String, Long> spawnTimes;
    private int playerSitUsageCount;
    private long playerSitUsageNanoTime;
    
    public PlayerSitService(final GSitMain gSitMain) {
        this.bottomToTopStacks = new HashMap<UUID, AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>>();
        this.topToBottomStacks = new HashMap<UUID, AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>>();
        this.preventDismountStackPlayers = new HashSet<Player>();
        this.spawnTimes = new HashMap<String, Long>();
        this.playerSitUsageCount = 0;
        this.playerSitUsageNanoTime = 0L;
        this.gSitMain = gSitMain;
        this.seatEntityStackCount = (gSitMain.getVersionManager().isNewerOrVersion(20, 2) ? 1 : 2);
    }
    
    public int getSeatEntityStackCount() {
        return this.seatEntityStackCount;
    }
    
    public Set<Player> getPreventDismountStackPlayers() {
        return this.preventDismountStackPlayers;
    }
    
    public boolean isPlayerInPlayerSitStack(final Player player) {
        return this.bottomToTopStacks.containsKey(player.getUniqueId()) || this.topToBottomStacks.containsKey(player.getUniqueId());
    }
    
    public void removeAllPlayerSitStacks() {
        for (final UUID topPlayerUuid : new ArrayList(this.topToBottomStacks.keySet())) {
            final Player topPlayer = Bukkit.getPlayer(topPlayerUuid);
            if (topPlayer != null) {
                this.stopPlayerSit(topPlayer, GStopReason.PLUGIN, false, true, true);
            }
        }
        this.bottomToTopStacks.clear();
        this.topToBottomStacks.clear();
        this.preventDismountStackPlayers.clear();
    }
    
    public boolean sitOnPlayer(final Player player, final Player target) {
        if (!this.gSitMain.getEntityUtil().isPlayerSitLocationValid(target.getLocation())) {
            return false;
        }
        final PrePlayerPlayerSitEvent prePlayerPlayerSitEvent = new PrePlayerPlayerSitEvent(player, target);
        Bukkit.getPluginManager().callEvent((Event)prePlayerPlayerSitEvent);
        if (prePlayerPlayerSitEvent.isCancelled()) {
            return false;
        }
        final Set<UUID> playerSeatEntityIds = this.gSitMain.getEntityUtil().createPlayerSeatEntities(player, target);
        if (this.gSitMain.getConfigService().CUSTOM_MESSAGE) {
            this.gSitMain.getMessageService().sendActionBarMessage(player, "Messages.action-playersit-info", new Object[0]);
        }
        ++this.playerSitUsageCount;
        this.bottomToTopStacks.put(target.getUniqueId(), new AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>(player.getUniqueId(), playerSeatEntityIds));
        this.topToBottomStacks.put(player.getUniqueId(), new AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>>(target.getUniqueId(), playerSeatEntityIds));
        Bukkit.getPluginManager().callEvent((Event)new PlayerPlayerSitEvent(player, target));
        this.spawnTimes.put(target.getUniqueId().toString() + String.valueOf(player.getUniqueId()), Long.valueOf(System.nanoTime()));
        return true;
    }
    
    public boolean stopPlayerSit(final Player source, final GStopReason stopReason) {
        return this.stopPlayerSit(source, stopReason, true, true, true);
    }
    
    public boolean stopPlayerSit(final Player source, final GStopReason stopReason, final boolean removePassengers, final boolean removeVehicle, final boolean callPreEvent) {
        final AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>> passengers = removePassengers ? this.bottomToTopStacks.get(source.getUniqueId()) : null;
        final AbstractMap.SimpleImmutableEntry<UUID, Set<UUID>> vehicles = removeVehicle ? this.topToBottomStacks.get(source.getUniqueId()) : null;
        if (passengers == null && vehicles == null) {
            return true;
        }
        if (callPreEvent) {
            final PrePlayerStopPlayerSitEvent prePlayerStopPlayerSitEvent = new PrePlayerStopPlayerSitEvent(source, stopReason);
            Bukkit.getPluginManager().callEvent((Event)prePlayerStopPlayerSitEvent);
            if (prePlayerStopPlayerSitEvent.isCancelled() && stopReason.isCancellable()) {
                return false;
            }
        }
        if (passengers != null) {
            this.bottomToTopStacks.remove(source.getUniqueId());
            this.topToBottomStacks.remove(passengers.getKey());
            for (final UUID passenger : passengers.getValue()) {
                final Entity passengerEntity = Bukkit.getEntity(passenger);
                if (passengerEntity == null) {
                    continue;
                }
                if (this.gSitMain.isFoliaServer()) {
                    final TaskService taskService = this.gSitMain.getTaskService();
                    final Entity obj = passengerEntity;
                    Objects.requireNonNull(obj);
                    taskService.run(obj::remove, passengerEntity);
                }
                else {
                    passengerEntity.remove();
                }
            }
            final String key = source.getUniqueId().toString() + String.valueOf(passengers.getKey());
            final Long spawnTime = this.spawnTimes.get(key);
            if (spawnTime != null) {
                this.playerSitUsageNanoTime += System.nanoTime() - spawnTime;
                this.spawnTimes.remove(key);
            }
        }
        if (vehicles != null) {
            this.topToBottomStacks.remove(source.getUniqueId());
            this.bottomToTopStacks.remove(vehicles.getKey());
            for (final UUID vehicle : vehicles.getValue()) {
                final Entity vehicleEntity = Bukkit.getEntity(vehicle);
                if (vehicleEntity == null) {
                    continue;
                }
                if (this.gSitMain.isFoliaServer()) {
                    final TaskService taskService2 = this.gSitMain.getTaskService();
                    final Entity obj2 = vehicleEntity;
                    Objects.requireNonNull(obj2);
                    taskService2.run(obj2::remove, vehicleEntity);
                }
                else {
                    vehicleEntity.remove();
                }
            }
            final String key = vehicles.getKey().toString() + String.valueOf(source.getUniqueId());
            final Long spawnTime = this.spawnTimes.get(key);
            if (spawnTime != null) {
                this.playerSitUsageNanoTime += System.nanoTime() - spawnTime;
                this.spawnTimes.remove(key);
            }
        }
        Bukkit.getPluginManager().callEvent((Event)new PlayerStopPlayerSitEvent(source, stopReason));
        return true;
    }
    
    public int getPlayerSitUsageCount() {
        return this.playerSitUsageCount;
    }
    
    public long getPlayerSitUsageTimeInSeconds() {
        return this.playerSitUsageNanoTime / 1000000000L;
    }
    
    public void resetPlayerSitUsageStats() {
        this.spawnTimes.clear();
        this.playerSitUsageCount = 0;
        this.playerSitUsageNanoTime = 0L;
    }
}
