// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.data;

import org.bukkit.entity.Player;
import java.math.BigDecimal;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import net.diecode.killermoney.events.KMMoneyItemGenerationEvent;

public class MoneyBooster extends BoosterData
{
    private double dropMoneyModifier;
    
    public MoneyBooster() {
        this.dropMoneyModifier = 1.25;
        this.subscribe(KMMoneyItemGenerationEvent.class, EventPriority.MONITOR, (EventHandler.TemporaryEvent<KMMoneyItemGenerationEvent>)(event -> {
            final Player killer = event.getPlayer();
            if (this.hasBooster(killer)) {
                event.setReward(event.getReward().multiply(BigDecimal.valueOf(this.dropMoneyModifier)));
            }
        }));
    }
}
