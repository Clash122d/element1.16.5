// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.passive;

import org.bukkit.Location;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.chiblocking.AcrobatStance;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.airbending.passive.AirAgility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class ChiAgility extends ChiAbility implements PassiveAbility
{
    private int jumpPower;
    private int speedPower;
    
    public ChiAgility(final Player player) {
        super(player);
        this.setFields();
    }
    
    public void setFields() {
        this.jumpPower = ConfigManager.getConfig().getInt("Abilities.Chi.Passive.ChiAgility.JumpPower");
        this.speedPower = ConfigManager.getConfig().getInt("Abilities.Chi.Passive.ChiAgility.SpeedPower");
    }
    
    @Override
    public long getProgressDelay() {
        return 500L;
    }
    
    @Override
    public void progress() {
        if (!this.player.isSprinting() || !this.bPlayer.canBendPassive(this)) {
            return;
        }
        final AirAgility airAgility = CoreAbility.getAbility(this.player, AirAgility.class);
        if (airAgility != null && this.bPlayer.canBendPassive(CoreAbility.getAbility(AirAbility.class))) {
            if (airAgility.getJumpPower() > this.jumpPower) {
                this.jumpPower = airAgility.getJumpPower();
            }
            if (airAgility.getSpeedPower() > this.speedPower) {
                this.speedPower = airAgility.getSpeedPower();
            }
        }
        final AcrobatStance stance = CoreAbility.getAbility(this.player, AcrobatStance.class);
        if (stance != null) {
            this.jumpPower = Math.max(this.jumpPower, stance.getJump());
            this.speedPower = Math.max(this.speedPower, stance.getSpeed());
        }
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.JUMP, 5, this.jumpPower - 1, 100);
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.SPEED, 5, this.speedPower - 1, 100);
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "ChiAgility";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public boolean isInstantiable() {
        return true;
    }
    
    @Override
    public boolean isProgressable() {
        return true;
    }
    
    public int getJumpPower() {
        return this.jumpPower;
    }
    
    public int getSpeedPower() {
        return this.speedPower;
    }
}
