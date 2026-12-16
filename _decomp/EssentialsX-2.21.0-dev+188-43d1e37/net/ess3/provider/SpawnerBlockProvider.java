// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.block.CreatureSpawner;

public interface SpawnerBlockProvider extends Provider
{
    void setMaxSpawnDelay(final CreatureSpawner spawner, final int delay);
    
    void setMinSpawnDelay(final CreatureSpawner spawner, final int delay);
}
