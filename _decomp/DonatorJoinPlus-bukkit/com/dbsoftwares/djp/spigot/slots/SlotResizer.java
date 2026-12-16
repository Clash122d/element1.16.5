// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.slots;

import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import com.dbsoftwares.djp.spigot.utils.ReflectionUtils;
import org.bukkit.Bukkit;
import java.util.Collections;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;

public class SlotResizer
{
    private final int max;
    private final Map<UUID, SlotLimit> playerLimits;
    private final Map<SlotLimit, Integer> slotLimits;
    
    public SlotResizer() {
        this.playerLimits = Collections.synchronizedMap(new HashMap<UUID, SlotLimit>());
        this.slotLimits = Collections.synchronizedMap(new HashMap<SlotLimit, Integer>());
        this.max = Bukkit.getMaxPlayers();
    }
    
    public boolean isPlaceAvailable(final SlotLimit limit) {
        final int currentlyUsed = this.slotLimits.getOrDefault(limit, 0);
        return currentlyUsed < limit.getLimit();
    }
    
    public synchronized boolean grantSlot(final UUID uuid, final SlotLimit limit) {
        if (!this.isPlaceAvailable(limit)) {
            return false;
        }
        this.playerLimits.put(uuid, limit);
        this.slotLimits.put(limit, this.slotLimits.getOrDefault(limit, 0) + 1);
        return this.resize();
    }
    
    public synchronized void removePlayer(final UUID uuid) {
        if (!this.playerLimits.containsKey(uuid)) {
            return;
        }
        final SlotLimit limit = this.playerLimits.remove(uuid);
        final int currentlyUsed = this.slotLimits.getOrDefault(limit, 0) - 1;
        if (currentlyUsed > 0) {
            this.slotLimits.put(limit, currentlyUsed);
        }
        else {
            this.slotLimits.remove(limit);
        }
        this.resize();
    }
    
    public boolean isPlaceAvailable() {
        return this.getOnlinePlayers() < this.max;
    }
    
    private int calculateMax() {
        final int additional = this.slotLimits.values().stream().mapToInt(Integer::intValue).sum();
        return this.max + additional;
    }
    
    private boolean resize() {
        final int max = this.calculateMax();
        final Class<?> craftServer = ReflectionUtils.getCraftBukkitClass("CraftServer");
        final Object playerList = ReflectionUtils.getHandle(craftServer, Bukkit.getServer());
        final Field maxPlayers = ReflectionUtils.getField(playerList.getClass().getSuperclass(), "maxPlayers");
        try {
            maxPlayers.set(playerList, max);
            return true;
        }
        catch (final IllegalAccessException e) {
            return false;
        }
    }
    
    private int getOnlinePlayers() {
        return (int)Bukkit.getOnlinePlayers().stream().filter(p -> p != null && p.isOnline()).count();
    }
    
    public int getMax() {
        return this.max;
    }
}
