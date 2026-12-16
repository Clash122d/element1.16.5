// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirJetConfig;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.Location;
import com.projectkorra.projectkorra.airbending.AirSpout;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirJet extends AirAbility implements Upgradeable
{
    int level;
    private boolean avatarStateToggled;
    private long time;
    private long duration;
    private long cooldown;
    private double speed;
    private Random random;
    
    public AirJet(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.avatarStateToggled = false;
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.speed = 1.2;
        if (!this.isPlayerCanBend()) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "AirJet", player.getLocation())) {
            return;
        }
        final AirJet oldJet = CoreAbility.getAbility(player, AirJet.class);
        if (oldJet != null) {
            oldJet.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, AirSpout.class)) {
            final AirSpout abil = CoreAbility.getAbility(player, AirSpout.class);
            abil.remove();
        }
        this.random = new Random();
        if (this.canActivateAtLocation(player.getLocation())) {
            if (!this.trySetCooldown()) {
                return;
            }
            player.setVelocity(player.getEyeLocation().getDirection().clone().normalize().multiply(this.speed));
            ProjectKorra.flightHandler.createInstance(player, this.getName());
            player.setAllowFlight(true);
            this.time = System.currentTimeMillis();
            this.start();
        }
    }
    
    private boolean canActivateAtLocation(final Location location) {
        final Block block = location.getBlock();
        final Material blockType = block.getType();
        return this.bPlayer.isAvatarState() || this.isValidActivationMaterial(blockType);
    }
    
    private boolean isValidActivationMaterial(final Material material) {
        return material == Material.AIR || material == Material.CAVE_AIR || material == Material.VOID_AIR || (material == Material.WATER || material == Material.LAVA) || (material == Material.STONE_SLAB || material == Material.OAK_SLAB) || this.isTransparentMaterial(material);
    }
    
    private boolean isTransparentMaterial(final Material material) {
        return GeneralMethods.NON_OPAQUE_SET.contains(material) || material.name().contains("SNOW") || material.name().contains("GRASS") || material.name().contains("FLOWER") || material.name().contains("SAPLING");
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AirJet", this.player.getLocation())) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.duration && (!this.bPlayer.isAvatarState() || !this.avatarStateToggled)) {
            this.remove();
            return;
        }
        if (this.random.nextInt(2) == 0) {
            AirAbility.playAirbendingSound(this.player.getLocation());
        }
        AirAbility.playAirbendingParticles(this.player.getLocation(), 20);
        double timefactor;
        if (this.bPlayer.isAvatarState() && this.avatarStateToggled) {
            timefactor = 1.0;
        }
        else {
            timefactor = 1.0 - (System.currentTimeMillis() - this.time) / (2.0 * this.duration);
        }
        final Vector velocity = this.player.getEyeLocation().getDirection().clone().normalize().multiply(this.speed * timefactor);
        this.player.setVelocity(velocity);
        this.player.setFallDistance(0.0f);
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.player != null && this.player.isOnline()) {
            ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
        }
    }
    
    @Override
    public String getName() {
        return "AirJet";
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
    
    @Override
    public AirJetConfig getSkillConfig() {
        return AirJetConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
}
