// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.instances;

import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.comphenix.protocol.reflect.accessors.Accessors;
import org.bukkit.entity.EntityType;
import com.comphenix.protocol.wrappers.BukkitConverters;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import java.util.Map;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.UUID;

public class MinecraftGenerator
{
    public static final UUID SYS_UUID;
    public static final Object AIR_ITEM_STACK;
    private static Object DEFAULT_ENTITY_TYPES;
    private static final MethodAccessor NON_NULL_LIST_CREATE;
    private static final Map<Class<?>, ConstructorAccessor> FAST_MAP_CONSTRUCTORS;
    public static final InstanceProvider INSTANCE;
    
    static {
        try {
            SYS_UUID = new UUID(0L, 0L);
            AIR_ITEM_STACK = BukkitConverters.getItemStackConverter().getGeneric(new ItemStack(Material.AIR));
            FAST_MAP_CONSTRUCTORS = new HashMap<Class<?>, ConstructorAccessor>();
            NON_NULL_LIST_CREATE = MinecraftReflection.getNonNullListCreateAccessor();
        }
        catch (final Throwable ex) {
            throw new RuntimeException("Failed to create static fields in MinecraftGenerator", ex);
        }
        INSTANCE = (type -> {
            if (type != null) {
                if (type == UUID.class) {
                    return MinecraftGenerator.SYS_UUID;
                }
                else if (type.isEnum()) {
                    return type.getEnumConstants()[0];
                }
                else if (type == MinecraftReflection.getItemStackClass()) {
                    return MinecraftGenerator.AIR_ITEM_STACK;
                }
                else if (type == MinecraftReflection.getEntityTypes()) {
                    if (MinecraftGenerator.DEFAULT_ENTITY_TYPES == null) {
                        try {
                            MinecraftGenerator.DEFAULT_ENTITY_TYPES = BukkitConverters.getEntityTypeConverter().getGeneric(EntityType.AREA_EFFECT_CLOUD);
                        }
                        catch (final Exception ex2) {}
                    }
                    return MinecraftGenerator.DEFAULT_ENTITY_TYPES;
                }
                else if (Map.class.isAssignableFrom(type)) {
                    final ConstructorAccessor ctor = MinecraftGenerator.FAST_MAP_CONSTRUCTORS.computeIfAbsent(type, __ -> {
                        try {
                            String name = type.getName();
                            if (name.contains("it.unimi.dsi.fastutil")) {
                                if (!name.endsWith("OpenHashMap")) {
                                    name = name.replace("Map", "OpenHashMap");
                                }
                                final Class<?> hashMapClass = Class.forName(name);
                                return Accessors.getConstructorAccessorOrNull(hashMapClass, (Class<?>[])new Class[0]);
                            }
                        }
                        catch (final Exception ex4) {}
                        return ConstructorAccessor.NO_OP_ACCESSOR;
                    });
                    if (ctor != ConstructorAccessor.NO_OP_ACCESSOR) {
                        try {
                            return ctor.invoke(new Object[0]);
                        }
                        catch (final Exception ex3) {}
                    }
                }
                else if (MinecraftGenerator.NON_NULL_LIST_CREATE != null && type == MinecraftReflection.getNonNullListClass()) {
                    return MinecraftGenerator.NON_NULL_LIST_CREATE.invoke(null, new Object[0]);
                }
            }
            return null;
        });
    }
}
