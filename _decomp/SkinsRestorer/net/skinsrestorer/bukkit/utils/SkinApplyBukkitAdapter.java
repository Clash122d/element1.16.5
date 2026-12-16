// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shared.utils.ReflectionUtil;
import java.util.Optional;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.entity.Player;

public interface SkinApplyBukkitAdapter
{
    void applyProperty(final Player player, final SkinProperty property);
    
    Optional<SkinProperty> getSkinProperty(final Player player);
    
    default <G> G getGameProfile(final Player player, final Class<G> gClass) throws ReflectiveOperationException {
        final Object serverPlayer = HandleReflection.getHandle(player, Object.class);
        Object profile;
        try {
            profile = ReflectionUtil.invokeObjectMethod(serverPlayer, "getProfile", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
        }
        catch (final ReflectiveOperationException e) {
            profile = ReflectionUtil.getFieldByType(serverPlayer, "GameProfile");
        }
        return gClass.cast(profile);
    }
}
