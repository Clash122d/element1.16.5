// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.DiggingTunnelsConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Set;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class DiggingTunnels extends EarthAbility implements Upgradeable
{
    int level;
    private long cooldown;
    private long duration;
    private long revertTime;
    private double speed;
    
    public DiggingTunnels(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.revertTime = 5000L;
        this.speed = 0.5;
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        final Block b = this.player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), 6);
        if (!this.isEarthbendable(b)) {
            this.player.setVelocity(this.player.getEyeLocation().getDirection().normalize().multiply(0.9));
            this.remove();
            return;
        }
        for (final Block block : GeneralMethods.getBlocksAroundPoint(this.player.getEyeLocation(), 2.0)) {
            if (this.isEarthbendable(block)) {
                ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(block.getType(), (byte)0), 0.25f, 0.25f, 0.25f, 1.0f, 5, block.getLocation().add(0.5, 0.5, 0.5), new ArrayList<Player>(Bukkit.getOnlinePlayers()));
                if (GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation())) {
                    continue;
                }
                TempBlockManager.createTempBlock(block, Material.AIR, true, false).setRevertTime(this.revertTime).setRevertTask(bc -> {
                    if (bc.getBoundingBox().overlaps(this.player.getBoundingBox())) {
                        bc.setType(Material.AIR, false);
                    }
                    return;
                });
            }
        }
        ParticleEffect.CRIT.display(this.player.getEyeLocation(), 0.6f, 0.6f, 0.6f, 1.0f, 7);
        this.player.setGliding(true);
        this.player.setVelocity(this.player.getEyeLocation().getDirection().normalize().multiply(this.speed));
        if (this.player.hasPotionEffect(PotionEffectType.NIGHT_VISION)) {
            final PotionEffect potionEffect = this.player.getPotionEffect(PotionEffectType.NIGHT_VISION);
            this.player.removePotionEffect(PotionEffectType.NIGHT_VISION);
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, potionEffect.getDuration() + 1, potionEffect.getAmplifier()));
        }
        else {
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 10, 1));
        }
    }
    
    @Override
    public void remove() {
        this.bPlayer.addCooldown(this);
        this.player.setGliding(false);
        super.remove();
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
        return this.player.getEyeLocation();
    }
    
    @Override
    public DiggingTunnelsConfig getSkillConfig() {
        return DiggingTunnelsConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.G;
    }
}
