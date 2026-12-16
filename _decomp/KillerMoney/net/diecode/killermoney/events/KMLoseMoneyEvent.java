// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.LivingEntity;
import java.math.BigDecimal;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.MoneyProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMLoseMoneyEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final MoneyProperties moneyProperties;
    private final Player player;
    private BigDecimal amount;
    private final LivingEntity victim;
    private final BigDecimal damage;
    private boolean cancelled;
    
    public KMLoseMoneyEvent(final MoneyProperties moneyProperties, final Player player, final BigDecimal amount, final LivingEntity victim, final BigDecimal damage) {
        this.moneyProperties = moneyProperties;
        this.player = player;
        this.amount = amount;
        this.victim = victim;
        this.damage = damage;
    }
    
    public HandlerList getHandlers() {
        return KMLoseMoneyEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMLoseMoneyEvent.handlers;
    }
    
    public MoneyProperties getMoneyProperties() {
        return this.moneyProperties;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public BigDecimal getAmount() {
        return this.amount;
    }
    
    public void setAmount(final BigDecimal amount) {
        this.amount = amount;
    }
    
    public LivingEntity getVictim() {
        return this.victim;
    }
    
    public BigDecimal getDamage() {
        return this.damage;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
