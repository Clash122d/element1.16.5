// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.service;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.event.entity.PlayerDeathEvent;
import ru.cwcode.tkach.elementutilities.config.Messages;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class DeathMessageService implements Listener
{
    Messages messages;
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void onDeath(final PlayerDeathEvent event) {
        final Location location = event.getEntity().getLocation();
        this.messages.deathMessage.send((Audience)event.getEntity(), Placeholder.add("x", location.getBlockX()).add("y", location.getBlockY()).add("z", location.getBlockZ()));
    }
}
