// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import org.bukkit.event.EventHandler;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.manager.PlayerController;
import org.bukkit.event.Listener;

public class DamageListener implements Listener
{
    private PlayerController playerController;
    private Properties properties;
    
    public DamageListener(final PlayerController playerController, final Properties properties) {
        this.playerController = playerController;
        this.properties = properties;
    }
    
    @EventHandler
    public void onDamage(final EntityDamageEvent entityDamageEvent) {
        if (entityDamageEvent.getEntity() instanceof Player) {
            if (!this.properties.isEnableAFKGodMod()) {
                return;
            }
            final AFKPlayer afkPlayer = this.playerController.getAFKPlayer((Player)entityDamageEvent.getEntity());
            if (afkPlayer == null) {
                return;
            }
            if (this.properties.getSecondsUntilAfk() != -1 && afkPlayer.getSecondsAFK() > this.properties.getSecondsUntilAfk()) {
                entityDamageEvent.setCancelled(true);
            }
        }
    }
}
