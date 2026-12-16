// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import org.bukkit.event.EventHandler;
import net.diecode.killermoney.configs.DefaultConfig;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.util.UUID;
import java.util.ArrayList;
import org.bukkit.event.Listener;

public class AntiFarmingHandler implements Listener
{
    private static final ArrayList<UUID> spawnedEntities;
    
    @EventHandler
    public void onCreatureSpawn(final CreatureSpawnEvent event) {
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER && DefaultConfig.isAntiFarmingSpawner()) {
            AntiFarmingHandler.spawnedEntities.add(event.getEntity().getUniqueId());
            return;
        }
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER_EGG && DefaultConfig.isAntiFarmingSpawnerEgg()) {
            AntiFarmingHandler.spawnedEntities.add(event.getEntity().getUniqueId());
        }
    }
    
    public static ArrayList<UUID> getSpawnedEntities() {
        return AntiFarmingHandler.spawnedEntities;
    }
    
    static {
        spawnedEntities = new ArrayList<UUID>();
    }
}
