// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.chiblocking;

import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.chiblocking.passive.ChiPassive;
import com.projectkorra.projectkorra.ability.Ability;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Backstab extends ChiAbility implements AddonAbility
{
    public Backstab(final Player player) {
        super(player);
    }
    
    public static boolean punch(final Player player, final LivingEntity target) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final CoreAbility ability = CoreAbility.getAbility("Backstab");
        if (bPlayer == null || !bPlayer.canBend(ability)) {
            return false;
        }
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        final double activationAngle = Math.toRadians(config.getInt("Abilities.Chi.Backstab.MaxActivationAngle", 90));
        final Vector targetDirection = target.getLocation().getDirection().setY(0).normalize();
        final Vector toTarget = target.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0).normalize();
        final double angle = toTarget.angle(targetDirection);
        if (angle <= activationAngle && target.getLocation().distanceSquared(player.getLocation()) <= 25.0) {
            bPlayer.addCooldown((Ability)ability);
            if (target instanceof final Player targetPlayer) {
                ChiPassive.blockChi(targetPlayer);
            }
            return true;
        }
        return false;
    }
    
    public static double getDamage(final World world) {
        final ConfigurationSection config = JedCoreConfig.getConfig(world);
        return config.getDouble("Abilities.Chi.Backstab.Damage");
    }
    
    public long getCooldown() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getLong("Abilities.Chi.Backstab.Cooldown");
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Backstab";
    }
    
    public boolean isHarmlessAbility() {
        return false;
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
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Chi.Backstab.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Chi.Backstab.Enabled");
    }
    
    public void progress() {
    }
}
