// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils.entityspawner;

import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import org.bukkit.Location;

public interface EntitySpawner
{
    public static final EntitySpawner INSTANCE = EntitySpawnerProvider.get();
    
     <T extends Entity> T spawn(final Location p0, final Class<T> p1, final Consumer<? super T> p2);
}
