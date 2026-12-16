// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.data;

import org.bukkit.entity.Player;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.comprador.event.SellItemEvent;

public class CompradorBooster extends BoosterData
{
    private double compradorMoneyModifier;
    
    public CompradorBooster() {
        this.compradorMoneyModifier = 1.25;
        this.subscribe(SellItemEvent.class, EventPriority.MONITOR, (EventHandler.TemporaryEvent<SellItemEvent>)(event -> {
            final Player player = event.getPlayer();
            if (this.hasBooster(player)) {
                event.setFinalPrice(event.getFinalPrice() * this.compradorMoneyModifier);
            }
        }));
    }
}
