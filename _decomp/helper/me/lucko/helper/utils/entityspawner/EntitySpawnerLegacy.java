// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils.entityspawner;

import me.lucko.helper.reflect.ServerReflection;
import org.bukkit.World;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.Entity;
import java.util.function.Consumer;
import org.bukkit.Location;
import java.lang.reflect.Method;

enum EntitySpawnerLegacy implements EntitySpawner
{
    INSTANCE;
    
    private static final Method CREATE_ENTITY_METHOD;
    private static final Method ADD_ENTITY_METHOD;
    private static final Method GET_BUKKIT_ENTITY_METHOD;
    
    @Override
    public <T extends Entity> T spawn(final Location location, final Class<T> entityClass, final Consumer<? super T> beforeAdd) {
        final World world = location.getWorld();
        try {
            final Object entity = EntitySpawnerLegacy.CREATE_ENTITY_METHOD.invoke(world, location, entityClass);
            final T bukkitEntity = entityClass.cast(EntitySpawnerLegacy.GET_BUKKIT_ENTITY_METHOD.invoke(entity, new Object[0]));
            beforeAdd.accept(bukkitEntity);
            EntitySpawnerLegacy.ADD_ENTITY_METHOD.invoke(world, entity, CreatureSpawnEvent.SpawnReason.CUSTOM);
            return bukkitEntity;
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            final Class<?> craftWorldClass = ServerReflection.obcClass("CraftWorld");
            final Class<?> entityClass = ServerReflection.nmsClass("Entity");
            CREATE_ENTITY_METHOD = craftWorldClass.getDeclaredMethod("createEntity", Location.class, Class.class);
            ADD_ENTITY_METHOD = craftWorldClass.getDeclaredMethod("addEntity", entityClass, CreatureSpawnEvent.SpawnReason.class);
            GET_BUKKIT_ENTITY_METHOD = entityClass.getDeclaredMethod("getBukkitEntity", (Class<?>[])new Class[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
