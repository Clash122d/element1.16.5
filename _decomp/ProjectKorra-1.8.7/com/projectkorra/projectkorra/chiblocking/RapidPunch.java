// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.airbending.Suffocate;
import com.projectkorra.projectkorra.chiblocking.passive.ChiPassive;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class RapidPunch extends ChiAbility
{
    @Attribute("Damage")
    private double damage;
    @Attribute("Hits")
    private int punches;
    @Attribute("Cooldown")
    private long cooldown;
    private int numPunches;
    private long interval;
    private Entity target;
    
    public RapidPunch(final Player sourceplayer, final Entity targetentity) {
        super(sourceplayer);
        if (!this.bPlayer.canBendIgnoreRegion(this)) {
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Chi.RapidPunch.Damage");
        this.punches = CoreAbility.getConfig().getInt("Abilities.Chi.RapidPunch.Punches");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.RapidPunch.Cooldown");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Chi.RapidPunch.Interval");
        this.target = targetentity;
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.numPunches < this.punches && this.target != null) {
            final Entity target = this.target;
            if (target instanceof final LivingEntity livingEntity) {
                final long last = 0L;
                if (System.currentTimeMillis() >= last + this.interval) {
                    DamageHandler.damageEntity(this.target, this.damage, this);
                    final Entity target2 = this.target;
                    if (target2 instanceof final Player targetPlayer) {
                        if (ChiPassive.willChiBlock(this.player, targetPlayer)) {
                            ChiPassive.blockChi(targetPlayer);
                        }
                        if (Suffocate.isChannelingSphere(targetPlayer)) {
                            Suffocate.remove(targetPlayer);
                        }
                    }
                    livingEntity.setNoDamageTicks(0);
                    ++this.numPunches;
                }
                return;
            }
        }
        this.remove();
    }
    
    @Override
    public String getName() {
        return "RapidPunch";
    }
    
    @Override
    public Location getLocation() {
        return (this.target != null) ? this.target.getLocation() : null;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isIgnoredInRegion() {
        return true;
    }
    
    @Override
    public void remove() {
        final Entity target = this.target;
        if (target instanceof final Player playerTarget) {
            playerTarget.setSneaking(false);
        }
        super.remove();
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setPunches(final int punches) {
        this.punches = punches;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setNumPunches(final int numPunches) {
        this.numPunches = numPunches;
    }
    
    @Generated
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    @Generated
    public void setTarget(final Entity target) {
        this.target = target;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public int getPunches() {
        return this.punches;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public int getNumPunches() {
        return this.numPunches;
    }
    
    @Generated
    public long getInterval() {
        return this.interval;
    }
    
    @Generated
    public Entity getTarget() {
        return this.target;
    }
}
