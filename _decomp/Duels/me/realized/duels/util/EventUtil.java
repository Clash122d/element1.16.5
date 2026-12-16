// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import org.bukkit.entity.Projectile;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class EventUtil
{
    private EventUtil() {
    }
    
    public static Player getDamager(final EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof final Player player) {
            return player;
        }
        if (event.getDamager() instanceof Projectile && ((Projectile)event.getDamager()).getShooter() instanceof Player) {
            return (Player)((Projectile)event.getDamager()).getShooter();
        }
        return null;
    }
}
