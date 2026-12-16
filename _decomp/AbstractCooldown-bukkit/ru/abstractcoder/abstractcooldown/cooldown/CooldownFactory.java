// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import org.bukkit.entity.Player;
import java.time.Duration;
import java.util.UUID;

public interface CooldownFactory
{
    Cooldown createCooldown(final UUID uuid, final String cmd, final Duration duration);
    
    default Cooldown createCooldown(final Player player, final String cmd, final Duration duration) {
        return this.createCooldown(player.getUniqueId(), cmd, duration);
    }
}
