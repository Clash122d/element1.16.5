// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.Element;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class WarriorStance extends ChiAbility implements StanceAbility
{
    private long cooldown;
    private int strength;
    private double damageMultiplier;
    
    public WarriorStance(final Player player) {
        super(player);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.WarriorStance.Cooldown");
        this.strength = CoreAbility.getConfig().getInt("Abilities.Chi.WarriorStance.Strength") - 1;
        this.damageMultiplier = CoreAbility.getConfig().getDouble("Abilities.Chi.WarriorStance.DamageMultiplier", 1.25);
        final ChiAbility stance = this.bPlayer.getStance();
        if (stance != null) {
            stance.remove();
            if (stance instanceof WarriorStance) {
                this.bPlayer.setStance(null);
                return;
            }
        }
        this.start();
        this.bPlayer.setStance(this);
        GeneralMethods.displayMovePreview(player);
        player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_HURT, 0.5f, 2.0f);
    }
    
    @Override
    public long getProgressDelay() {
        return 500L;
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBend(this, true, false, false, true) || !this.bPlayer.hasElement(Element.CHI)) {
            this.remove();
            return;
        }
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.INCREASE_DAMAGE, 20, this.strength, 100);
    }
    
    @Override
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown(this);
        this.bPlayer.setStance(null);
        GeneralMethods.displayMovePreview(this.player);
        this.player.playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_SHOOT, 0.5f, 2.0f);
        this.player.removePotionEffect(PotionEffectType.INCREASE_DAMAGE);
    }
    
    @Override
    public String getName() {
        return "WarriorStance";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public int getStrength() {
        return this.strength;
    }
    
    @Generated
    public double getDamageMultiplier() {
        return this.damageMultiplier;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setStrength(final int strength) {
        this.strength = strength;
    }
    
    @Generated
    public void setDamageMultiplier(final double damageMultiplier) {
        this.damageMultiplier = damageMultiplier;
    }
}
