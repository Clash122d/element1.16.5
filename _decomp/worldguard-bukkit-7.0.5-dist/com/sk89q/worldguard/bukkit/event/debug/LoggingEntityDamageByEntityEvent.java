// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import java.util.List;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class LoggingEntityDamageByEntityEvent extends EntityDamageByEntityEvent implements CancelLogging
{
    private final CancelLogger logger;
    
    public LoggingEntityDamageByEntityEvent(final Entity damager, final Entity damagee, final EntityDamageEvent.DamageCause cause, final double damage) {
        super(damager, damagee, cause, damage);
        this.logger = new CancelLogger();
    }
    
    public List<CancelAttempt> getCancels() {
        return this.logger.getCancels();
    }
    
    public void setCancelled(final boolean cancel) {
        this.logger.log(this.isCancelled(), cancel, new Exception().getStackTrace());
        super.setCancelled(cancel);
    }
}
