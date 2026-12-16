// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.DamageEventProvider;

@ProviderData(description = "Legacy Damage Event Provider")
public class LegacyDamageEventProvider implements DamageEventProvider
{
    @Override
    public EntityDamageEvent callDamageEvent(final Player player, final EntityDamageEvent.DamageCause cause, final double damage) {
        final EntityDamageEvent ede = new EntityDamageEvent((Entity)player, cause, damage);
        player.getServer().getPluginManager().callEvent((Event)ede);
        return ede;
    }
}
