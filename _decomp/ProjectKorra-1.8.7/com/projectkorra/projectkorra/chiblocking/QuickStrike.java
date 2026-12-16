// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.chiblocking.passive.ChiPassive;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class QuickStrike extends ChiAbility
{
    @Attribute("Damage")
    private double damage;
    private int blockChance;
    private Entity target;
    @Attribute("Cooldown")
    private long cooldown;
    
    public QuickStrike(final Player sourceplayer, final Entity targetentity) {
        super(sourceplayer);
        if (!this.bPlayer.canBendIgnoreRegion(this)) {
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Chi.QuickStrike.Damage");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.QuickStrike.Cooldown");
        this.blockChance = CoreAbility.getConfig().getInt("Abilities.Chi.QuickStrike.ChiBlockChance");
        this.target = targetentity;
        if (this.target == null) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.bPlayer.isOnCooldown(this)) {
            this.remove();
            return;
        }
        if (this.target == null) {
            this.remove();
            return;
        }
        this.bPlayer.addCooldown(this);
        DamageHandler.damageEntity(this.target, this.damage, this);
        final Entity target = this.target;
        if (target instanceof final Player targetPlayer) {
            if (ChiPassive.willChiBlock(this.player, targetPlayer)) {
                ChiPassive.blockChi(targetPlayer);
            }
        }
        this.remove();
    }
    
    @Override
    public String getName() {
        return "QuickStrike";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setBlockChance(final int blockChance) {
        this.blockChance = blockChance;
    }
    
    @Generated
    public void setTarget(final Entity target) {
        this.target = target;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public int getBlockChance() {
        return this.blockChance;
    }
    
    @Generated
    public Entity getTarget() {
        return this.target;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
}
