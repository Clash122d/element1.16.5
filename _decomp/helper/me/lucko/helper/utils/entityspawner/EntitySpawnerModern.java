// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils.entityspawner;

import org.bukkit.World;
import java.util.Objects;
import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import org.bukkit.Location;

enum EntitySpawnerModern implements EntitySpawner
{
    INSTANCE;
    
    @Override
    public <T extends Entity> T spawn(final Location location, final Class<T> entityClass, final Consumer<? super T> beforeAdd) {
        final World world = location.getWorld();
        Objects.requireNonNull(beforeAdd);
        return (T)world.spawn(location, (Class)entityClass, beforeAdd::accept);
    }
}
