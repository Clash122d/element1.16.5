// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import java.math.BigDecimal;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.CashTransferProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMEarnMoneyCashTransferDepositEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CashTransferProperties cashTransferProperties;
    private final Player killer;
    private BigDecimal amount;
    private final Player victim;
    private final BigDecimal damage;
    private boolean cancelled;
    
    public KMEarnMoneyCashTransferDepositEvent(final CashTransferProperties cashTransferProperties, final Player killer, final BigDecimal amount, final Player victim, final BigDecimal damage) {
        this.cashTransferProperties = cashTransferProperties;
        this.killer = killer;
        this.amount = amount;
        this.victim = victim;
        this.damage = damage;
    }
    
    public HandlerList getHandlers() {
        return KMEarnMoneyCashTransferDepositEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMEarnMoneyCashTransferDepositEvent.handlers;
    }
    
    public CashTransferProperties getMoneyProperties() {
        return this.cashTransferProperties;
    }
    
    public Player getKiller() {
        return this.killer;
    }
    
    public BigDecimal getAmount() {
        return this.amount;
    }
    
    public void setAmount(final BigDecimal amount) {
        this.amount = amount;
    }
    
    public Player getVictim() {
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
