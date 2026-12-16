// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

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

public class AcrobatStance extends ChiAbility implements StanceAbility
{
    private long cooldown;
    private int speed;
    private int jump;
    private double chiBlockBoost;
    private double paralyzeDodgeBoost;
    
    public AcrobatStance(final Player player) {
        super(player);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Chi.AcrobatStance.Cooldown");
        this.speed = CoreAbility.getConfig().getInt("Abilities.Chi.AcrobatStance.Speed") + 1;
        this.jump = CoreAbility.getConfig().getInt("Abilities.Chi.AcrobatStance.Jump") + 1;
        this.chiBlockBoost = CoreAbility.getConfig().getDouble("Abilities.Chi.AcrobatStance.ChiBlockBoost");
        this.paralyzeDodgeBoost = CoreAbility.getConfig().getDouble("Abilities.Chi.AcrobatStance.ParalyzeChanceDecrease");
        final ChiAbility stance = this.bPlayer.getStance();
        if (stance != null) {
            stance.remove();
            if (stance instanceof AcrobatStance) {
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
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.SPEED, 20, this.speed, 100);
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.JUMP, 20, this.jump, 100);
    }
    
    @Override
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown(this);
        this.bPlayer.setStance(null);
        GeneralMethods.displayMovePreview(this.player);
        this.player.playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_SHOOT, 0.5f, 2.0f);
        this.player.removePotionEffect(PotionEffectType.SPEED);
        this.player.removePotionEffect(PotionEffectType.JUMP);
    }
    
    @Override
    public String getName() {
        return "AcrobatStance";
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
    
    public int getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final int speed) {
        this.speed = speed;
    }
    
    public int getJump() {
        return this.jump;
    }
    
    public void setJump(final int jump) {
        this.jump = jump;
    }
    
    public double getChiBlockBoost() {
        return this.chiBlockBoost;
    }
    
    public void setChiBlockBoost(final double chiBlockBoost) {
        this.chiBlockBoost = chiBlockBoost;
    }
    
    public double getParalyzeDodgeBoost() {
        return this.paralyzeDodgeBoost;
    }
    
    public void setParalyzeDodgeBoost(final double paralyzeDodgeBoost) {
        this.paralyzeDodgeBoost = paralyzeDodgeBoost;
    }
}
