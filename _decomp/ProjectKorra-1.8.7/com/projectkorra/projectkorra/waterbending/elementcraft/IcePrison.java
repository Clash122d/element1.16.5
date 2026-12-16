// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.IcePrisonConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Particle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.persistence.PersistentDataType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.NamespacedKey;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class IcePrison extends WaterAbility implements Upgradeable
{
    int level;
    public static NamespacedKey icePrisonMoveKey;
    public static NamespacedKey icePrisonAttackKey;
    LivingEntity prisonTarget;
    int distance;
    long duration;
    long cooldown;
    long startFreezing;
    double currentParticlesY;
    long fullViewed;
    
    public IcePrison(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.currentParticlesY = 2.0;
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.distance = config.getInt("Abilities.Water.IcePrison.Distance", 9);
        final Entity targetEntity = player.getTargetEntity(this.distance);
        if (!(targetEntity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity target = (LivingEntity)targetEntity;
        this.prisonTarget = target;
        if (!this.trySetCooldown()) {
            return;
        }
        this.startFreezing = System.currentTimeMillis();
        Location location = target.getLocation().toCenterLocation().add(0.0, -0.5, 0.0);
        target.teleport(location);
        location = location.add(0.0, -1.0, 0.0);
        if (!GeneralMethods.isRegionProtectedFromBuild(player, location)) {
            if (GeneralMethods.NON_BREAKABLE_SET.contains(location.getBlock().getType())) {
                return;
            }
            TempBlockManager.createTempBlock(location.getBlock(), Material.FROSTED_ICE, true, (int)this.duration, false);
        }
        target.getPersistentDataContainer().set(IcePrison.icePrisonMoveKey, PersistentDataType.LONG, (Object)(System.currentTimeMillis() + this.duration));
        ProjectKorra.getSkillUpgradeService().ifHasLevel(player, this, 5, () -> target.getPersistentDataContainer().set(IcePrison.icePrisonAttackKey, PersistentDataType.LONG, (Object)(System.currentTimeMillis() + this.duration)));
        this.start();
    }
    
    public boolean isExpired() {
        return this.startFreezing + this.duration <= System.currentTimeMillis();
    }
    
    @Override
    public void progress() {
        if (this.isExpired()) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 2 != 0) {
            return;
        }
        if (this.currentParticlesY < 0.0) {
            this.currentParticlesY = 2.0;
            this.fullViewed = System.currentTimeMillis();
            return;
        }
        final Location location = this.prisonTarget.getLocation().toCenterLocation().add(0.0, this.currentParticlesY - 0.5, 0.0);
        for (int degrees = 0; degrees < 360; degrees += 18) {
            Particle.SNOW_SHOVEL.builder().location(location.clone().add(Math.cos(degrees), 0.0, Math.sin(degrees))).count(0).spawn();
        }
        this.currentParticlesY -= 0.5;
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
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.prisonTarget.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.G;
    }
    
    @Override
    public IcePrisonConfig getSkillConfig() {
        return IcePrisonConfig.getInstance();
    }
    
    static {
        IcePrison.icePrisonMoveKey = new NamespacedKey((Plugin)ProjectKorra.plugin, "ice-prison-move");
        IcePrison.icePrisonAttackKey = new NamespacedKey((Plugin)ProjectKorra.plugin, "ice-prison-attack");
    }
}
