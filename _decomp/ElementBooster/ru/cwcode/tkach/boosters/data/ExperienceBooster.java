// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.data;

import org.bukkit.entity.Player;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDeathEvent;

public class ExperienceBooster extends BoosterData
{
    private double dropExpModifier;
    
    public ExperienceBooster() {
        this.dropExpModifier = 1.25;
        this.subscribe(EntityDeathEvent.class, EventPriority.MONITOR, (EventHandler.TemporaryEvent<EntityDeathEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            final Player killer = event.getEntity().getKiller();
            if (this.hasBooster(killer)) {
                event.setDroppedExp((int)(event.getDroppedExp() * this.dropExpModifier));
            }
        }));
    }
}
