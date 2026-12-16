// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.LivingEntity;
import java.math.BigDecimal;
import org.bukkit.entity.Player;
import net.diecode.killermoney.objects.MoneyProperties;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMEarnMoneyDepositEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final MoneyProperties moneyProperties;
    private final Player player;
    private BigDecimal baseMoney;
    private BigDecimal multiplier;
    private final LivingEntity victim;
    private final BigDecimal damage;
    private boolean cancelled;
    
    public KMEarnMoneyDepositEvent(final MoneyProperties moneyProperties, final Player player, final BigDecimal baseMoney, final BigDecimal multiplier, final LivingEntity victim, final BigDecimal damage) {
        this.cancelled = false;
        this.moneyProperties = moneyProperties;
        this.player = player;
        this.baseMoney = baseMoney;
        this.multiplier = multiplier;
        this.victim = victim;
        this.damage = damage;
    }
    
    public BigDecimal calculateMoney() {
        return this.getBaseMoney().multiply(this.getMultiplier());
    }
    
    public BigDecimal getBonusMoney() {
        return this.calculateMoney().subtract(this.getBaseMoney());
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return KMEarnMoneyDepositEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMEarnMoneyDepositEvent.handlers;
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
    public BigDecimal getBaseMoney() {
        return this.baseMoney;
    }
    
    @Generated
    public BigDecimal getMultiplier() {
        return this.multiplier;
    }
    
    @Generated
    public LivingEntity getVictim() {
        return this.victim;
    }
    
    @Generated
    public BigDecimal getDamage() {
        return this.damage;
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
