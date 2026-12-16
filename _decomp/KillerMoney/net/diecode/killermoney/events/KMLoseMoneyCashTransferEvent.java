// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import java.math.BigDecimal;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.EntityDamage;
import java.util.ArrayList;
import net.diecode.killermoney.objects.CashTransferProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMLoseMoneyCashTransferEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CashTransferProperties cashTransferProperties;
    private final ArrayList<EntityDamage> damagers;
    private final Player victim;
    private BigDecimal amount;
    private boolean cancelled;
    
    public KMLoseMoneyCashTransferEvent(final CashTransferProperties cashTransferProperties, final ArrayList<EntityDamage> damagers, final Player victim, final BigDecimal amount) {
        this.cashTransferProperties = cashTransferProperties;
        this.damagers = damagers;
        this.victim = victim;
        this.amount = amount;
    }
    
    public HandlerList getHandlers() {
        return KMLoseMoneyCashTransferEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMLoseMoneyCashTransferEvent.handlers;
    }
    
    public CashTransferProperties getCashTransferProperties() {
        return this.cashTransferProperties;
    }
    
    public ArrayList<EntityDamage> getDamagers() {
        return this.damagers;
    }
    
    public Player getVictim() {
        return this.victim;
    }
    
    public BigDecimal getAmount() {
        return this.amount;
    }
    
    public void setAmount(final BigDecimal amount) {
        this.amount = amount;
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
