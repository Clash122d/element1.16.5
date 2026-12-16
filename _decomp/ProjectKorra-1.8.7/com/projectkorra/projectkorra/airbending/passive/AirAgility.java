// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.passive;

import org.bukkit.Location;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.ChiAbility;
import com.projectkorra.projectkorra.chiblocking.passive.ChiAgility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirAgility extends AirAbility implements PassiveAbility
{
    private int jumpPower;
    private int speedPower;
    
    public AirAgility(final Player player) {
        super(player);
        this.setFields();
    }
    
    public void setFields() {
        this.jumpPower = ConfigManager.getConfig().getInt("Abilities.Air.Passive.AirAgility.JumpPower");
        this.speedPower = ConfigManager.getConfig().getInt("Abilities.Air.Passive.AirAgility.SpeedPower");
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
        final ChiAgility chiAgility = CoreAbility.getAbility(this.player, ChiAgility.class);
        if (chiAgility != null && this.bPlayer.canBendPassive(CoreAbility.getAbility(ChiAbility.class))) {
            if (chiAgility.getJumpPower() > this.jumpPower) {
                this.jumpPower = chiAgility.getJumpPower();
            }
            if (chiAgility.getSpeedPower() > this.speedPower) {
                this.speedPower = chiAgility.getSpeedPower();
            }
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
        return "AirAgility";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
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
