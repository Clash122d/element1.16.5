// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.managers;

import lombok.Generated;
import java.util.HashMap;
import org.bukkit.Location;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import ru.elementcraft.elementarenaregen.region.Zone;
import java.util.Map;
import org.bukkit.plugin.Plugin;

public class ZoneManager
{
    private final Plugin plugin;
    private final Map<String, Zone> zones;
    private BukkitTask task;
    
    public void load() {
        if (this.task == null) {
            this.task = new BukkitRunnable() {
                public void run() {
                    for (Zone zone : ZoneManager.this.zones.values()) {
                        try {
                            zone.handle();
                        }
                        catch (final Exception e) {
                            ZoneManager.this.plugin.getLogger().log(Level.SEVERE, "Exception on zone " + zone.getName() + " handling", (Throwable)e);
                        }
                    }
                }
            }.runTaskTimer(this.plugin, 1L, 1L);
        }
    }
    
    public void unload() {
        if (this.task != null) {
            this.task.cancel();
            this.task = null;
        }
        for (final Zone zone : new ArrayList(this.zones.values())) {
            this.unregisterZone(zone);
        }
    }
    
    public Zone registerZone(final String name) {
        return this.zones.computeIfAbsent(name, s -> new Zone(s, this.plugin.getDataFolder(), this.plugin.getLogger()));
    }
    
    public Zone getZoneByName(final String name) {
        return this.zones.get(name);
    }
    
    public Zone findZoneByLocation(final Location loc) {
        for (final Zone zone : this.zones.values()) {
            if (zone.isInside(loc)) {
                return zone;
            }
        }
        return null;
    }
    
    public void unregisterZone(final String name) {
        final Zone zone = this.zones.get(name);
        if (zone != null) {
            zone.forceRegen();
            this.zones.remove(name);
        }
    }
    
    public void unregisterZone(final Zone zone) {
        this.unregisterZone(zone.getName());
    }
    
    @Generated
    public ZoneManager(final Plugin plugin) {
        this.zones = new HashMap<String, Zone>();
        this.task = null;
        this.plugin = plugin;
    }
}
