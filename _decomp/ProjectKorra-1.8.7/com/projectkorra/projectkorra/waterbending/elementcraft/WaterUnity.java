// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.WaterUnityConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.entity.Item;
import org.bukkit.block.Block;
import org.bukkit.util.RayTraceResult;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.FluidCollisionMode;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.potion.PotionEffect;
import org.bukkit.Material;
import java.util.List;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterUnity extends WaterAbility implements PassiveAbility, Upgradeable
{
    static List<Material> fishCollection;
    static PotionEffect DOLPHIN_GRACE;
    static PotionEffect NIGH_VISION;
    boolean isInWater;
    Expireable effectsCooldown;
    Expireable fishCooldown;
    
    public WaterUnity(final Player player) {
        super(player);
        this.isInWater = false;
        this.effectsCooldown = new Expireable(1000L);
        this.fishCooldown = new Expireable(1000L);
    }
    
    @Override
    public void progress() {
        if (!this.effectsCooldown.isExpiredAndReset()) {
            return;
        }
        final Material eyeType = this.player.getEyeLocation().getBlock().getType();
        final boolean isHeadInWater = eyeType == Material.WATER || eyeType == Material.BUBBLE_COLUMN;
        if (isHeadInWater) {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(this.player, this, 2, () -> this.player.addPotionEffect(WaterUnity.NIGH_VISION));
        }
        else {
            ProjectKorra.getSkillUpgradeService().ifHasLevel(this.player, this, 2, () -> this.player.removePotionEffect(PotionEffectType.NIGHT_VISION));
        }
        if (this.player.isInWater()) {
            this.isInWater = true;
            this.player.addPotionEffect(WaterUnity.DOLPHIN_GRACE);
            return;
        }
        if (!this.isInWater) {
            return;
        }
        this.isInWater = false;
    }
    
    public void fish() {
        if (!this.fishCooldown.isExpiredAndReset()) {
            return;
        }
        final Location location = this.player.getEyeLocation();
        final Vector direction = location.getDirection();
        final RayTraceResult rayTraceResult = location.getWorld().rayTrace(location, direction, 5.0, FluidCollisionMode.ALWAYS, false, 0.1, entity -> false);
        if (rayTraceResult == null) {
            return;
        }
        final Block hitBlock = rayTraceResult.getHitBlock();
        if (hitBlock == null || hitBlock.getType() != Material.WATER) {
            return;
        }
        final ItemStack fish = new ItemStack((Material)WaterUnity.fishCollection.get(ThreadLocalRandom.current().nextInt(4)));
        final Item drop_item = this.player.getWorld().dropItem(hitBlock.getLocation(), fish);
        drop_item.setVelocity(new Vector(0.0, 0.45, 0.0));
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> drop_item.setVelocity(this.player.getLocation().add(0.0, 1.35, 0.0).subtract(drop_item.getLocation()).toVector().normalize().multiply(0.65)), 5L);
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
        return 0L;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isInstantiable() {
        return true;
    }
    
    @Override
    public boolean isProgressable() {
        return true;
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    @Override
    public WaterUnityConfig getSkillConfig() {
        return WaterUnityConfig.getInstance();
    }
    
    static {
        WaterUnity.fishCollection = List.of(Material.COD, Material.SALMON, Material.TROPICAL_FISH, Material.PUFFERFISH);
        WaterUnity.DOLPHIN_GRACE = new PotionEffect(PotionEffectType.DOLPHINS_GRACE, 40, 0, false, false, false);
        WaterUnity.NIGH_VISION = new PotionEffect(PotionEffectType.NIGHT_VISION, 240, 0, false, false, false);
    }
}
