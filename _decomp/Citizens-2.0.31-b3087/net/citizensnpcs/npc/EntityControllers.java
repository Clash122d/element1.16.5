// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import com.google.common.collect.Maps;
import com.google.common.base.Throwables;
import java.lang.reflect.Constructor;
import org.bukkit.entity.EntityType;
import java.util.Map;

public class EntityControllers
{
    private static final Map<EntityType, Constructor<? extends EntityController>> TYPES;
    
    public static boolean controllerExistsForType(final EntityType type) {
        return EntityControllers.TYPES.containsKey(type);
    }
    
    public static EntityController createForType(final EntityType type) {
        final Constructor<? extends EntityController> constructor = EntityControllers.TYPES.get(type);
        if (constructor == null) {
            throw new IllegalArgumentException("Unknown EntityType: " + type);
        }
        try {
            return (EntityController)constructor.newInstance(new Object[0]);
        }
        catch (final Throwable ex) {
            Throwables.getRootCause(ex).printStackTrace();
            return null;
        }
    }
    
    public static void setEntityControllerForType(final EntityType type, final Class<? extends EntityController> controller) {
        try {
            final Constructor<? extends EntityController> constructor = controller.getConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            EntityControllers.TYPES.put(type, constructor);
        }
        catch (final NoSuchMethodException e) {
            e.printStackTrace();
        }
        catch (final SecurityException e2) {
            e2.printStackTrace();
        }
    }
    
    static {
        TYPES = Maps.newEnumMap((Class)EntityType.class);
    }
}
