// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Field;
import net.ess3.nms.refl.ReflUtil;
import org.bukkit.block.CreatureSpawner;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SpawnerBlockProvider;

@ProviderData(description = "Reflection Spawner Block Provider")
public class ReflSpawnerBlockProvider implements SpawnerBlockProvider
{
    @Override
    public void setMaxSpawnDelay(final CreatureSpawner spawner, final int delay) {
        final Class<?> mobSpawnerAbstract = ReflUtil.getNMSClass("MobSpawnerAbstract");
        final Field maxSpawnDelay = ReflUtil.getFieldCached(mobSpawnerAbstract, "maxSpawnDelay");
        if (maxSpawnDelay != null) {
            try {
                maxSpawnDelay.setInt(this.getNMSSpawner(spawner), delay);
            }
            catch (final IllegalAccessException ex) {}
        }
    }
    
    @Override
    public void setMinSpawnDelay(final CreatureSpawner spawner, final int delay) {
        final Class<?> mobSpawnerAbstract = ReflUtil.getNMSClass("MobSpawnerAbstract");
        final Field minSpawnDelay = ReflUtil.getFieldCached(mobSpawnerAbstract, "minSpawnDelay");
        if (minSpawnDelay != null) {
            try {
                minSpawnDelay.setInt(this.getNMSSpawner(spawner), delay);
            }
            catch (final IllegalAccessException ex) {}
        }
    }
    
    private Object getNMSSpawner(final CreatureSpawner spawner) {
        try {
            final Class<?> craftWorld = ReflUtil.getOBCClass("CraftWorld");
            final Class<?> tileEntityMobSpawner = ReflUtil.getNMSClass("TileEntityMobSpawner");
            final Method getSpawner = ReflUtil.getMethodCached(tileEntityMobSpawner, "getSpawner");
            final Method getTileEntityAt = ReflUtil.getMethodCached(craftWorld, "getTileEntityAt", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            if (getSpawner != null && getTileEntityAt != null) {
                final Object craftTileEntity = getTileEntityAt.invoke(spawner.getWorld(), spawner.getX(), spawner.getY(), spawner.getZ());
                return getSpawner.invoke(craftTileEntity, new Object[0]);
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
        return null;
    }
}
