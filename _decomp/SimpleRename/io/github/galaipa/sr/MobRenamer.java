// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.ChatColor;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class MobRenamer implements Listener
{
    Map<Player, String> queue;
    
    public MobRenamer() {
        this.queue = new HashMap<Player, String>();
    }
    
    public void addToQueue(final Player p, final String name) {
        this.queue.put(p, ChatColor.translateAlternateColorCodes('&', name));
    }
    
    @EventHandler
    public void onEntityInteract(final PlayerInteractEntityEvent event) {
        final Player player = event.getPlayer();
        final Entity entity = event.getRightClicked();
        if (entity instanceof LivingEntity && this.queue.get(player) != null) {
            entity.setCustomName((String)this.queue.get(player));
            this.queue.remove(player);
        }
    }
}
