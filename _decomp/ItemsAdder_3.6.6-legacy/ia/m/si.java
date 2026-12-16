// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class si extends EntityDamageByEntityEvent
{
    public si(final Entity entity, final Entity entity2, final EntityDamageEvent$DamageCause entityDamageEvent$DamageCause, final double n) {
        super(entity, entity2, entityDamageEvent$DamageCause, n);
    }
}
