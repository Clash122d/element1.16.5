// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.lang.reflect.Field;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import org.bukkit.entity.Player;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;

public final class MinecraftFields
{
    private static volatile FieldAccessor CONNECTION_ACCESSOR;
    private static volatile FieldAccessor NETWORK_ACCESSOR;
    private static volatile FieldAccessor CONNECTION_ENTITY_ACCESSOR;
    
    private MinecraftFields() {
    }
    
    public static Object getNetworkManager(final Player player) {
        final Object nmsPlayer = BukkitUnwrapper.getInstance().unwrapItem(player);
        if (MinecraftFields.NETWORK_ACCESSOR == null) {
            final Class<?> networkClass = MinecraftReflection.getNetworkManagerClass();
            final Class<?> connectionClass = MinecraftReflection.getPlayerConnectionClass();
            MinecraftFields.NETWORK_ACCESSOR = FuzzyReflection.fromClass(connectionClass, true).getDeclaredFields(Object.class).stream().filter(field -> field.getType().equals(networkClass)).findFirst().map((Function<? super Object, ? extends FieldAccessor>)Accessors::getFieldAccessor).orElseThrow(() -> new IllegalArgumentException("Unable to find the NetworkManager field in PlayerConnection"));
        }
        final Object playerConnection = getPlayerConnection(nmsPlayer);
        if (playerConnection != null) {
            return MinecraftFields.NETWORK_ACCESSOR.get(playerConnection);
        }
        return null;
    }
    
    public static Object getPlayerConnection(final Player player) {
        return getPlayerConnection(BukkitUnwrapper.getInstance().unwrapItem(player));
    }
    
    public static Object getPlayerConnection(final Object nmsPlayer) {
        if (MinecraftFields.CONNECTION_ACCESSOR == null) {
            final Class<?> connectionClass = MinecraftReflection.getPlayerConnectionClass();
            MinecraftFields.CONNECTION_ACCESSOR = Accessors.getFieldAccessor(nmsPlayer.getClass(), connectionClass, true);
        }
        return MinecraftFields.CONNECTION_ACCESSOR.get(nmsPlayer);
    }
    
    public static Object getPlayerFromConnection(final Object playerConnection) {
        if (MinecraftFields.CONNECTION_ENTITY_ACCESSOR == null) {
            final Class<?> connectionClass = MinecraftReflection.getPlayerConnectionClass();
            final Class<?> entityPlayerClass = MinecraftReflection.getEntityPlayerClass();
            MinecraftFields.CONNECTION_ENTITY_ACCESSOR = Accessors.getFieldAccessor(connectionClass, entityPlayerClass, true);
        }
        return MinecraftFields.CONNECTION_ENTITY_ACCESSOR.get(playerConnection);
    }
}
