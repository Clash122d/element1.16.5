// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.event.Event;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;
import org.bukkit.damage.DamageType;
import org.bukkit.damage.DamageSource;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.DamageEventProvider;

@ProviderData(description = "1.20.4+ Damage Event Provider", weight = 1)
public class ModernDamageEventProvider implements DamageEventProvider
{
    private final DamageSource MAGIC_SOURCE;
    
    public ModernDamageEventProvider() {
        this.MAGIC_SOURCE = DamageSource.builder(DamageType.MAGIC).build();
    }
    
    @Override
    public EntityDamageEvent callDamageEvent(final Player player, final EntityDamageEvent.DamageCause cause, final double damage) {
        final EntityDamageEvent ede = new EntityDamageEvent((Entity)player, cause, this.MAGIC_SOURCE, damage);
        player.getServer().getPluginManager().callEvent((Event)ede);
        return ede;
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.damage.DamageSource");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
