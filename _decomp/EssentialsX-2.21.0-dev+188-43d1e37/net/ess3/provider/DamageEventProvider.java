// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;

public interface DamageEventProvider extends Provider
{
    EntityDamageEvent callDamageEvent(final Player player, final EntityDamageEvent.DamageCause cause, final double damage);
}
