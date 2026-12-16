// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils.entityspawner;

import org.bukkit.Location;
import org.bukkit.World;

class EntitySpawnerProvider
{
    static EntitySpawner get() {
        try {
            final Class<?> consumerClass = Class.forName("org.bukkit.util.Consumer");
            World.class.getDeclaredMethod("spawn", Location.class, Class.class, consumerClass);
            return EntitySpawnerModern.INSTANCE;
        }
        catch (final ReflectiveOperationException e) {
            return EntitySpawnerLegacy.INSTANCE;
        }
    }
}
