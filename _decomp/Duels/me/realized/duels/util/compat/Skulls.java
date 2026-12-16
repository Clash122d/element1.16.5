// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import me.realized.duels.util.reflect.ReflectionUtil;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.meta.SkullMeta;
import java.lang.reflect.InvocationTargetException;
import com.mojang.authlib.GameProfile;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class Skulls
{
    private static final Method GET_PROFILE;
    private static final Field PROFILE;
    private static final Method SET_PROFILE;
    private static final LoadingCache<Player, GameProfile> cache;
    
    private Skulls() {
    }
    
    private static GameProfile getProfile(final Player player) throws InvocationTargetException, IllegalAccessException {
        return (GameProfile)Skulls.GET_PROFILE.invoke(player, new Object[0]);
    }
    
    public static void setProfile(final SkullMeta meta, final Player player) {
        if (Skulls.SET_PROFILE != null) {
            meta.setOwningPlayer((OfflinePlayer)player);
            return;
        }
        try {
            final GameProfile cached = (GameProfile)Skulls.cache.get((Object)player);
            Skulls.PROFILE.set(meta, cached);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    static {
        cache = CacheBuilder.newBuilder().maximumSize(1000L).weakKeys().expireAfterAccess(1L, TimeUnit.HOURS).build((CacheLoader)new CacheLoader<Player, GameProfile>() {
            public GameProfile load(@NotNull final Player player) throws InvocationTargetException, IllegalAccessException {
                return Skulls.getProfile(player);
            }
        });
        final Class<?> CB_PLAYER = ReflectionUtil.getCBClass("entity.CraftPlayer");
        GET_PROFILE = ReflectionUtil.getMethod(CB_PLAYER, "getProfile", (Class<?>[])new Class[0]);
        final Class<?> CB_SKULL_META = ReflectionUtil.getCBClass("inventory.CraftMetaSkull");
        PROFILE = ReflectionUtil.getDeclaredField(CB_SKULL_META, "profile");
        SET_PROFILE = ReflectionUtil.getDeclaredMethodUnsafe(CB_SKULL_META, "setProfile", GameProfile.class);
    }
}
