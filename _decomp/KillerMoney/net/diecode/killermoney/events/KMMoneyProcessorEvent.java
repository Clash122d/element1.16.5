// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.LivingEntity;
import net.diecode.killermoney.objects.EntityDamage;
import java.util.ArrayList;
import net.diecode.killermoney.objects.MoneyProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMMoneyProcessorEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final MoneyProperties moneyProperties;
    private final ArrayList<EntityDamage> damagers;
    private final LivingEntity victim;
    private boolean cancelled;
    
    public KMMoneyProcessorEvent(final MoneyProperties moneyProperties, final ArrayList<EntityDamage> killers, final LivingEntity victim) {
        this.moneyProperties = moneyProperties;
        this.damagers = killers;
        this.victim = victim;
    }
    
    public HandlerList getHandlers() {
        return KMMoneyProcessorEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMMoneyProcessorEvent.handlers;
    }
    
    public MoneyProperties getMoneyProperties() {
        return this.moneyProperties;
    }
    
    public ArrayList<EntityDamage> getDamagers() {
        return this.damagers;
    }
    
    public LivingEntity getVictim() {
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
