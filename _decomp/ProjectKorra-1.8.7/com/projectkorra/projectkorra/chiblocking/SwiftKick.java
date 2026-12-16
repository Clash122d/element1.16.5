// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import org.bukkit.Location;
import com.projectkorra.projectkorra.chiblocking.passive.ChiPassive;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class SwiftKick extends ChiAbility
{
    @Attribute("Damage")
    private double damage;
    private int blockChance;
    @Attribute("Cooldown")
    private long cooldown;
    private Entity target;
    
    public SwiftKick(final Player sourceplayer, final Entity targetentity) {
        super(sourceplayer);
        if (!this.bPlayer.canBendIgnoreRegion(this)) {
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Chi.SwiftKick.Damage");
        this.blockChance = CoreAbility.getConfig().getInt("Abilities.Chi.SwiftKick.ChiBlockChance");
        this.cooldown = CoreAbility.getConfig().getInt("Abilities.Chi.SwiftKick.Cooldown");
        this.target = targetentity;
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.target == null) {
            this.remove();
            return;
        }
        if (this.player.getLocation().subtract(0.0, 0.5, 0.0).getBlock().getType() != Material.AIR) {
            this.remove();
            return;
        }
        DamageHandler.damageEntity(this.target, this.damage, this);
        final Entity target = this.target;
        if (target instanceof final Player targetPlayer) {
            if (ChiPassive.willChiBlock(this.player, targetPlayer)) {
                ChiPassive.blockChi(targetPlayer);
            }
        }
        this.bPlayer.addCooldown(this);
        this.remove();
    }
    
    @Override
    public String getName() {
        return "SwiftKick";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public int getBlockChance() {
        return this.blockChance;
    }
    
    public void setBlockChance(final int blockChance) {
        this.blockChance = blockChance;
    }
    
    public Entity getTarget() {
        return this.target;
    }
    
    public void setTarget(final Entity target) {
        this.target = target;
    }
}
