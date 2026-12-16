// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import lombok.Generated;
import java.math.BigDecimal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class KMMoneyItemGenerationEvent extends Event
{
    private static final HandlerList handlers;
    final Player player;
    final Entity victimEntity;
    BigDecimal reward;
    BigDecimal multiplier;
    
    public static HandlerList getHandlerList() {
        return KMMoneyItemGenerationEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return KMMoneyItemGenerationEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public Entity getVictimEntity() {
        return this.victimEntity;
    }
    
    @Generated
    public BigDecimal getReward() {
        return this.reward;
    }
    
    @Generated
    public BigDecimal getMultiplier() {
        return this.multiplier;
    }
    
    @Generated
    public void setReward(final BigDecimal reward) {
        this.reward = reward;
    }
    
    @Generated
    public void setMultiplier(final BigDecimal multiplier) {
        this.multiplier = multiplier;
    }
    
    @Generated
    public KMMoneyItemGenerationEvent(final Player player, final Entity victimEntity, final BigDecimal reward, final BigDecimal multiplier) {
        this.player = player;
        this.victimEntity = victimEntity;
        this.reward = reward;
        this.multiplier = multiplier;
    }
    
    static {
        handlers = new HandlerList();
    }
}
