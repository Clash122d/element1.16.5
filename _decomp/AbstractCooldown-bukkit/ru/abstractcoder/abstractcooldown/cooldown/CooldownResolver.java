// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.UUID;

public interface CooldownResolver
{
    Optional<Cooldown> resolveCooldown(final UUID uuid, final String cmd);
    
    default Optional<Cooldown> resolveCooldown(final Player player, final String cmd) {
        return this.resolveCooldown(player.getUniqueId(), cmd);
    }
}
