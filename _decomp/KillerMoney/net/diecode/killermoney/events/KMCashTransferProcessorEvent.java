// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.EntityDamage;
import java.util.ArrayList;
import net.diecode.killermoney.objects.CashTransferProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMCashTransferProcessorEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CashTransferProperties cashTransferProperties;
    private final ArrayList<EntityDamage> damagers;
    private final Player killer;
    private final Player victim;
    private boolean cancelled;
    
    public KMCashTransferProcessorEvent(final CashTransferProperties cashTransferProperties, final ArrayList<EntityDamage> damagers, final Player killer, final Player victim) {
        this.cashTransferProperties = cashTransferProperties;
        this.damagers = damagers;
        this.killer = killer;
        this.victim = victim;
    }
    
    public HandlerList getHandlers() {
        return KMCashTransferProcessorEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMCashTransferProcessorEvent.handlers;
    }
    
    public CashTransferProperties getCashTransferProperties() {
        return this.cashTransferProperties;
    }
    
    public ArrayList<EntityDamage> getDamagers() {
        return this.damagers;
    }
    
    public Player getKiller() {
        return this.killer;
    }
    
    public Player getVictim() {
        return this.victim;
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
