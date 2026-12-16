// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.Listener;

public class TNTExplodeListener implements Listener
{
    @EventHandler(priority = EventPriority.LOW)
    public void onEntityExplode(final EntityExplodeEvent event) {
        if (!(event.getEntity() instanceof TNTPrimed)) {
            return;
        }
        if (!event.getEntity().hasMetadata("ess_tnt_proj")) {
            return;
        }
        event.setCancelled(true);
        event.getLocation().getWorld().createExplosion(event.getLocation(), 0.0f);
    }
}
