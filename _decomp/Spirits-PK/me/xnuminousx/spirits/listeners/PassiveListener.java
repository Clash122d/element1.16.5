// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.listeners;

import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.Listener;

public class PassiveListener implements Listener
{
    @EventHandler
    public void onFallDamage(final EntityDamageEvent event) {
        if (event.getEntity() instanceof Player) {
            final Element spirit = Element.getElement("Spirit");
            final Player player = (Player)event.getEntity();
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (event.isCancelled() || bPlayer == null || bPlayer.hasElement(Element.AIR) || bPlayer.hasElement(Element.EARTH)) {
                return;
            }
            if (bPlayer.hasElement(spirit) && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
                event.setDamage(0.0);
                event.setCancelled(true);
            }
        }
    }
}
