// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.IceAbility;
import org.bukkit.block.BlockFace;
import com.jedk1.jedcore.JCMethods;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Skate extends WaterAbility implements AddonAbility, PassiveAbility
{
    private final int speedFactor;
    
    public Skate(final Player player) {
        super(player);
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.speedFactor = config.getInt("Abilities.Water.Ice.Passive.Skate.SpeedFactor");
    }
    
    public long getProgressDelay() {
        return 500L;
    }
    
    public void progress() {
        if (!this.bPlayer.canBendPassive((CoreAbility)this)) {
            return;
        }
        if (!this.bPlayer.canIcebend() || !this.bPlayer.isElementToggled(Element.WATER) || !this.bPlayer.hasElement(Element.WATER) || JCMethods.isDisabledWorld(this.player.getWorld()) || !this.player.isSprinting() || !IceAbility.isIce(this.player.getLocation().getBlock().getRelative(BlockFace.DOWN)) || !this.player.isOnGround()) {
            return;
        }
        ParticleEffect.SNOW_SHOVEL.display((float)Math.random() / 2.0f, (float)Math.random() / 2.0f, (float)Math.random() / 2.0f, 0.0f, 15, this.player.getLocation().clone().add(0.0, 0.2, 0.0), 257.0);
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.SPEED, 5, this.speedFactor, 60);
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Skate";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.Ice.Passive.Skate.Enabled");
    }
    
    public boolean isInstantiable() {
        return true;
    }
    
    public boolean isProgressable() {
        return true;
    }
}
