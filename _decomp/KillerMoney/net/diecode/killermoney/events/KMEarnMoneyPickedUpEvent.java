// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import java.math.BigDecimal;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.MoneyProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMEarnMoneyPickedUpEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final MoneyProperties moneyProperties;
    private final Player player;
    private final EntityType entityType;
    private final String entityName;
    private BigDecimal baseMoney;
    private BigDecimal multiplier;
    private boolean cancelled;
    
    public KMEarnMoneyPickedUpEvent(final MoneyProperties moneyProperties, final Player player, final EntityType entityType, final String entityName, final BigDecimal baseMoney, final BigDecimal multiplier) {
        this.cancelled = false;
        this.moneyProperties = moneyProperties;
        this.player = player;
        this.entityType = entityType;
        this.entityName = entityName;
        this.baseMoney = baseMoney;
        this.multiplier = multiplier;
    }
    
    public BigDecimal calculateMoney() {
        return this.getBaseMoney().multiply(this.getMultiplier());
    }
    
    public BigDecimal getBonusMoney() {
        return this.calculateMoney().subtract(this.getBaseMoney());
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return KMEarnMoneyPickedUpEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMEarnMoneyPickedUpEvent.handlers;
    }
    
    @Generated
    public MoneyProperties getMoneyProperties() {
        return this.moneyProperties;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    @Generated
    public String getEntityName() {
        return this.entityName;
    }
    
    @Generated
    public BigDecimal getBaseMoney() {
        return this.baseMoney;
    }
    
    @Generated
    public BigDecimal getMultiplier() {
        return this.multiplier;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setBaseMoney(final BigDecimal baseMoney) {
        this.baseMoney = baseMoney;
    }
    
    @Generated
    public void setMultiplier(final BigDecimal multiplier) {
        this.multiplier = multiplier;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
