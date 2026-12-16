// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.water.PoisonousGeyserConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.Bukkit;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class PoisonousGeyser extends WaterAbility implements Upgradeable
{
    int level;
    LivingEntity geyserTarget;
    int distance;
    int height;
    int maxTossHeight;
    int poisonDuration;
    long cooldown;
    Location startGeyserLocation;
    int currentY;
    List<TempBlock> toRevert;
    boolean launched;
    boolean damageDealt;
    
    public PoisonousGeyser(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.poisonDuration = this.getSkillConfig().getPoisonTicks(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.currentY = -1;
        this.toRevert = new ArrayList<TempBlock>();
        this.launched = false;
        this.damageDealt = false;
        final ConfigurationSection config = (ConfigurationSection)CoreAbility.getConfig();
        this.distance = config.getInt("Abilities.Water.PoisonousGeyser.Distance", 9);
        this.height = config.getInt("Abilities.Water.PoisonousGeyser.Height", 7);
        this.maxTossHeight = config.getInt("Abilities.Water.PoisonousGeyser.MaxTossHeight", 17);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "PoisonousGeyser", player.getLocation())) {
            return;
        }
        final Entity targetEntity = player.getTargetEntity(this.distance);
        if (!(targetEntity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity target = (LivingEntity)targetEntity;
        this.geyserTarget = target;
        if (GeneralMethods.isRegionProtectedFromBuild(player, "PoisonousGeyser", target.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.startGeyserLocation = target.getLocation().toCenterLocation().add(0.0, -0.5, 0.0);
        DamageHandler.damageEntity((Entity)target, 0.1, this);
        this.damageDealt = true;
        target.addPotionEffect(new PotionEffect(PotionEffectType.POISON, this.poisonDuration, 0));
        this.start();
    }
    
    @Override
    public void progress() {
        if (!this.launched) {
            final double g = 0.08;
            final double v = Math.sqrt(2.0 * g * this.height);
            this.geyserTarget.setVelocity(new Vector(0.0, v, 0.0));
            this.launched = true;
        }
        if (this.geyserTarget.getLocation().getBlockY() - this.startGeyserLocation.getBlockY() >= this.maxTossHeight) {
            this.geyserTarget.setVelocity(new Vector(0, 0, 0));
        }
        if (this.currentY == this.height && this.toRevert.isEmpty()) {
            this.remove();
            return;
        }
        TempBlock tempBlock = null;
        this.toRevert.removeIf(tempBlock -> {
            if (tempBlock.getRevertTime() < System.currentTimeMillis()) {
                tempBlock.revertBlock();
            }
            return tempBlock.isReverted();
        });
        if (this.currentY == this.height) {
            return;
        }
        if (Bukkit.getCurrentTick() % 2 != 0) {
            return;
        }
        final Location location = this.startGeyserLocation.clone().add(0.0, (double)this.currentY, 0.0);
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, location)) {
            return;
        }
        for (int offSet = (this.currentY >= this.height - 2) ? 2 : ((this.currentY > 2) ? 1 : 0), x = -offSet; x <= offSet; ++x) {
            for (int z = -offSet; z <= offSet; ++z) {
                if (x == -offSet || x == offSet || z == -offSet || z == offSet) {
                    final Location blockLocation = location.clone().add((double)x, 0.0, (double)z);
                    if (!GeneralMethods.isRegionProtectedFromBuild(this.player, blockLocation)) {
                        if (this.canCreateTempBlock(blockLocation)) {
                            tempBlock = TempBlockManager.createTempBlock(blockLocation.getBlock(), Material.WATER, true, 200 + 50 * this.currentY, false);
                            this.toRevert.add(tempBlock);
                        }
                    }
                }
            }
        }
        ++this.currentY;
    }
    
    private boolean canCreateTempBlock(final Location location) {
        final Material blockType = location.getBlock().getType();
        return !GeneralMethods.NON_BREAKABLE_SET.contains(blockType) && !this.isSpecialBlock(blockType) && !TempBlockManager.isTempBlock(location.getBlock());
    }
    
    private boolean isSpecialBlock(final Material material) {
        return material == Material.END_PORTAL_FRAME || material == Material.END_PORTAL || material == Material.NETHER_PORTAL || material == Material.END_GATEWAY || material == Material.COMMAND_BLOCK || material == Material.CHAIN_COMMAND_BLOCK || material == Material.REPEATING_COMMAND_BLOCK || material == Material.STRUCTURE_BLOCK || material == Material.JIGSAW || material == Material.SPAWNER || material == Material.BARRIER;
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
        return this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    @Override
    public PoisonousGeyserConfig getSkillConfig() {
        return PoisonousGeyserConfig.getInstance();
    }
}
