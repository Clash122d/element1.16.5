// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util;

import org.bukkit.Bukkit;
import java.lang.reflect.Method;
import com.google.common.base.Function;
import org.bukkit.entity.Player;
import java.util.UUID;
import javax.annotation.Nullable;

public final class InteropUtils
{
    @Nullable
    private static final Class<?> forgeFakePlayerClass;
    private static final UUID forgeFakePlayerUuid;
    private static final PlayerHandleFunction playerHandleFunction;
    
    @Nullable
    private static Class<?> findClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
    
    private InteropUtils() {
    }
    
    public static boolean isFakePlayer(final Player player) {
        final UUID uuid = player.getUniqueId();
        final String name = player.getName();
        if (player.hasMetadata("NPC")) {
            return true;
        }
        if (uuid.equals(InteropUtils.forgeFakePlayerUuid)) {
            return true;
        }
        if (InteropUtils.forgeFakePlayerClass != null && InteropUtils.playerHandleFunction != null) {
            final Object handle = InteropUtils.playerHandleFunction.apply(player);
            if (handle != null && InteropUtils.forgeFakePlayerClass.isAssignableFrom(handle.getClass())) {
                return true;
            }
        }
        return name.length() >= 3 && name.charAt(0) == '[' && name.charAt(name.length() - 1) == ']';
    }
    
    static {
        forgeFakePlayerUuid = UUID.fromString("41c82c87-7afb-4024-ba57-13d2c99cae77");
        forgeFakePlayerClass = findClass("net.minecraftforge.common.util.FakePlayer");
        PlayerHandleFunction function;
        try {
            function = new PlayerHandleFunction();
        }
        catch (final Exception e) {
            function = null;
        }
        playerHandleFunction = function;
    }
    
    private static final class PlayerHandleFunction implements Function<Object, Object>
    {
        private final Class<?> craftPlayerClass;
        private final Method getHandleMethod;
        
        private PlayerHandleFunction() throws NoSuchMethodException, ClassNotFoundException {
            this.craftPlayerClass = Class.forName(Bukkit.getServer().getClass().getCanonicalName().replaceAll("CraftServer$", "entity.CraftPlayer"));
            this.getHandleMethod = this.craftPlayerClass.getMethod("getHandle", (Class<?>[])new Class[0]);
        }
        
        @Nullable
        public Object apply(final Object o) {
            if (this.craftPlayerClass.isAssignableFrom(o.getClass())) {
                try {
                    return this.getHandleMethod.invoke(o, new Object[0]);
                }
                catch (final Throwable t) {}
            }
            return null;
        }
    }
}
