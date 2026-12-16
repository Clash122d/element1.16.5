// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import org.bukkit.World;
import java.util.Objects;
import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import org.bukkit.Location;
import java.lang.reflect.Method;

public final class EntitySpawnUtil
{
    private static Method method;
    
    private EntitySpawnUtil() {
    }
    
    public static <T extends Entity> T spawn(final Location location, final Class<T> clazz, final Consumer<T> function) {
        final World world = location.getWorld();
        if (EntitySpawnUtil.method == null) {
            return (T)world.spawn(location, (Class)clazz, (Consumer)function);
        }
        try {
            final Method method = EntitySpawnUtil.method;
            final World obj = world;
            final Object[] args = { location, clazz, null };
            final int n = 2;
            Objects.requireNonNull(function);
            args[n] = function::accept;
            return (T)method.invoke(obj, args);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            EntitySpawnUtil.method = World.class.getMethod("spawn", Location.class, Class.class, org.bukkit.util.Consumer.class);
        }
        catch (final ReflectiveOperationException ex) {}
    }
}
