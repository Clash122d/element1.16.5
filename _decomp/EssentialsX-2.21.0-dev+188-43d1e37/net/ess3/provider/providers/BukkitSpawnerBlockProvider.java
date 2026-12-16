// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.block.CreatureSpawner;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnerBlockProvider;

@ProviderData(description = "1.12+ Spawner Block Provider", weight = 1)
public class BukkitSpawnerBlockProvider implements SpawnerBlockProvider
{
    @Override
    public void setMaxSpawnDelay(final CreatureSpawner spawner, final int delay) {
        spawner.setMaxSpawnDelay(delay);
    }
    
    @Override
    public void setMinSpawnDelay(final CreatureSpawner spawner, final int delay) {
        spawner.setMinSpawnDelay(delay);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            CreatureSpawner.class.getMethod("setMaxSpawnDelay", Integer.TYPE);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
