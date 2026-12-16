// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.spawn;

import java.util.Iterator;
import org.bukkit.World;
import java.util.Locale;
import org.bukkit.Location;
import java.io.File;
import java.util.HashMap;
import com.earth2me.essentials.config.entities.LazyLocation;
import java.util.Map;
import com.earth2me.essentials.config.EssentialsConfiguration;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.IConf;
import com.earth2me.essentials.IEssentialsModule;

public class SpawnStorage implements IEssentialsModule, IConf
{
    private final IEssentials ess;
    private final EssentialsConfiguration config;
    private final Map<String, LazyLocation> spawns;
    
    SpawnStorage(final IEssentials ess) {
        this.spawns = new HashMap<String, LazyLocation>();
        this.ess = ess;
        this.config = new EssentialsConfiguration(new File(ess.getDataFolder(), "spawn.yml"));
        this.reloadConfig();
    }
    
    public void reloadConfig() {
        synchronized (this.spawns) {
            this.config.load();
            this.spawns.clear();
            this.spawns.putAll(this.config.getLocationSectionMap("spawns"));
        }
    }
    
    void setSpawn(final Location loc, String group) {
        group = group.toLowerCase(Locale.ENGLISH);
        synchronized (this.spawns) {
            this.spawns.put(group, LazyLocation.fromLocation(loc));
            this.config.setProperty("spawns." + group, loc);
            this.config.save();
        }
    }
    
    Location getSpawn(String group) {
        if (group == null) {
            return this.getWorldSpawn();
        }
        group = group.toLowerCase(Locale.ENGLISH);
        synchronized (this.spawns) {
            if (this.spawns.containsKey(group)) {
                return this.spawns.get(group).location();
            }
            if (this.spawns.containsKey("default")) {
                return this.spawns.get("default").location();
            }
            return this.getWorldSpawn();
        }
    }
    
    private Location getWorldSpawn() {
        for (final World world : this.ess.getServer().getWorlds()) {
            if (world.getEnvironment() != World.Environment.NORMAL) {
                continue;
            }
            return world.getSpawnLocation();
        }
        return this.ess.getServer().getWorlds().get(0).getSpawnLocation();
    }
}
