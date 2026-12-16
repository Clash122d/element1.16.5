// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import lombok.Generated;
import java.math.BigDecimal;
import java.util.UUID;

public class EntityDamage
{
    private final UUID puuid;
    private BigDecimal damage;
    private BigDecimal baseMoney;
    private BigDecimal multiplier;
    
    public EntityDamage(final UUID puuid, final BigDecimal damage) {
        this.puuid = puuid;
        this.damage = damage;
    }
    
    public EntityDamage(final UUID puuid, final BigDecimal damage, final BigDecimal baseMoney, final BigDecimal multiplier) {
        this.puuid = puuid;
        this.damage = damage;
        this.baseMoney = baseMoney;
        this.multiplier = multiplier;
    }
    
    public UUID getPlayerUUID() {
        return this.puuid;
    }
    
    public void increaseDamage(final BigDecimal damage) {
        this.damage = this.damage.add(damage);
    }
    
    public BigDecimal calculateMoney() {
        return this.getBaseMoney().multiply(this.getMultiplier());
    }
    
    public BigDecimal getBonusMoney() {
        return this.calculateMoney().subtract(this.getBaseMoney());
    }
    
    @Generated
    public BigDecimal getDamage() {
        return this.damage;
    }
    
    @Generated
    public void setBaseMoney(final BigDecimal baseMoney) {
        this.baseMoney = baseMoney;
    }
    
    @Generated
    public BigDecimal getBaseMoney() {
        return this.baseMoney;
    }
    
    @Generated
    public void setMultiplier(final BigDecimal multiplier) {
        this.multiplier = multiplier;
    }
    
    @Generated
    public BigDecimal getMultiplier() {
        return this.multiplier;
    }
}
