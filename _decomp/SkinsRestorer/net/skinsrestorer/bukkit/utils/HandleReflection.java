// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import org.bukkit.entity.Player;

public class HandleReflection
{
    public static <S> S getHandle(final Player player, final Class<S> serverPlayerClass) {
        try {
            return serverPlayerClass.cast(player.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(player, new Object[0]));
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Failed to get handle of player", e);
        }
    }
}
