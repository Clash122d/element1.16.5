// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.EarthTremblingConfig;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import java.util.HashSet;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.potion.PotionEffectType;
import java.util.ArrayList;
import java.util.HashMap;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.entity.FallingBlock;
import java.util.Map;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthTrembling extends EarthAbility implements Upgradeable
{
    int level;
    Location location;
    int range;
    double damageRange;
    int dealDamageAtRange;
    double damage;
    long cooldown;
    double velocity;
    long cooldownPerBlockMs;
    Expireable expireable;
    int currentRange;
    Map<FallingBlock, Expireable> fallingBlocks;
    List<Block> affected;
    private final PotionEffect poison;
    
    public EarthTrembling(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.range = this.getSkillConfig().getRange();
        this.damageRange = this.getSkillConfig().getDamageRange();
        this.dealDamageAtRange = this.getSkillConfig().getDealDamageAtRange(this.level);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.velocity = this.getSkillConfig().getVelocity();
        this.cooldownPerBlockMs = this.getSkillConfig().getCooldownPerBlockMs();
        this.currentRange = 0;
        this.fallingBlocks = new HashMap<FallingBlock, Expireable>();
        this.affected = new ArrayList<Block>();
        this.poison = new PotionEffect(PotionEffectType.POISON, 1, 0, false, false, false);
        if (!this.isPlayerCanBend()) {
            return;
        }
        final Location groundLocation = this.findGroundLocation(player.getLocation());
        if (groundLocation == null) {
            return;
        }
        this.location = groundLocation;
        if (GeneralMethods.isRegionProtectedFromBuild(player, "EarthTrembling", this.location)) {
            return;
        }
        if (!this.hasValidBlocksInRange()) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.expireable = new Expireable(this.cooldownPerBlockMs);
        this.start();
    }
    
    private Location findGroundLocation(final Location playerLocation) {
        final Location checkLocation = playerLocation.clone();
        for (int i = 0; i < 10; ++i) {
            checkLocation.subtract(0.0, 1.0, 0.0);
            final Block block = checkLocation.getBlock();
            if (block.isSolid() && this.canUseBlock(block)) {
                return checkLocation.clone();
            }
            if (i > 5 && checkLocation.getY() < playerLocation.getY() - 5.0) {
                break;
            }
        }
        return null;
    }
    
    private boolean hasValidBlocksInRange() {
        int validBlocksFound = 0;
        final int requiredBlocks = 3;
        for (int x = -2; x <= 2; ++x) {
            for (int z = -2; z <= 2; ++z) {
                if (x != 0 || z != 0) {
                    final Block block = this.location.getBlock().getRelative(x, 0, z);
                    if (this.canUseBlock(block) && ++validBlocksFound >= requiredBlocks) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public void progress() {
        if (!this.expireable.isExpiredAndReset()) {
            return;
        }
        Block block = null;
        this.affected.removeIf(block -> {
            BendingPlayer.getPlayersWhoSeeChunk(block.getChunk()).forEach(bendingPlayer -> bendingPlayer.getPlayer().sendBlockChange(block.getLocation(), block.getBlockData()));
            return true;
        });
        if (this.currentRange >= this.range) {
            this.fallingBlocks.entrySet().removeIf(entry -> {
                final boolean expired = entry.getValue().isExpired();
                if (expired) {
                    entry.getKey().remove();
                }
                return expired;
            });
            if (this.fallingBlocks.isEmpty()) {
                this.remove();
            }
            return;
        }
        ++this.currentRange;
        final double angle = Math.toRadians(45.0);
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final Set<Block> perimeterBlocks = new HashSet<Block>(this.currentRange * 8);
        for (int x = -this.currentRange; x <= this.currentRange; ++x) {
            this.addRotatedBlock(x, this.currentRange, cos, sin, this.location, perimeterBlocks);
            this.addRotatedBlock(x, -this.currentRange, cos, sin, this.location, perimeterBlocks);
        }
        for (int z = -this.currentRange + 1; z < this.currentRange; ++z) {
            this.addRotatedBlock(this.currentRange, z, cos, sin, this.location, perimeterBlocks);
            this.addRotatedBlock(-this.currentRange, z, cos, sin, this.location, perimeterBlocks);
        }
        final Iterator<Block> iterator = perimeterBlocks.iterator();
        while (iterator.hasNext()) {
            block = iterator.next();
            if (this.canUseBlock(block)) {
                this.spawnBouncingBlock(block, block);
            }
        }
        EarthAbility.playEarthbendingSound(this.location);
        if (this.dealDamageAtRange == this.currentRange) {
            final double rangeSquared = this.damageRange * this.damageRange;
            this.player.getWorld().getNearbyLivingEntities(this.location, this.damageRange, livingEntity -> livingEntity.getLocation().distanceSquared(this.location) < rangeSquared).forEach(nearbyEntity -> {
                if (nearbyEntity != this.player) {
                    nearbyEntity.addPotionEffect(this.poison);
                    DamageHandler.damageEntity((Entity)nearbyEntity, this.damage, this);
                    nearbyEntity.setVelocity(new Vector(0.0, this.velocity, 0.0));
                }
            });
        }
    }
    
    private boolean canUseBlock(final Block block) {
        if (block == null) {
            return false;
        }
        if (!block.isSolid() || !block.getRelative(BlockFace.UP).isEmpty()) {
            return false;
        }
        final Material blockType = block.getType();
        return !GeneralMethods.NON_BREAKABLE_SET.contains(blockType) && !this.isPortalBlock(blockType) && !GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation()) && !this.isForbiddenMaterial(blockType);
    }
    
    private boolean isForbiddenMaterial(final Material material) {
        return material == Material.WATER || material == Material.LAVA || material == Material.AIR || material == Material.VOID_AIR || material == Material.CAVE_AIR || material.name().contains("SAPLING") || material.name().contains("FLOWER") || material.name().contains("TORCH") || material.name().contains("DOOR") || material.name().contains("GLASS") || material == Material.FIRE || material == Material.SOUL_FIRE;
    }
    
    private boolean isPortalBlock(final Material material) {
        return material == Material.END_PORTAL_FRAME || material == Material.END_PORTAL || material == Material.NETHER_PORTAL || material == Material.END_GATEWAY || material == Material.BEDROCK || material == Material.BARRIER || material == Material.COMMAND_BLOCK || material == Material.CHAIN_COMMAND_BLOCK || material == Material.REPEATING_COMMAND_BLOCK || material == Material.STRUCTURE_BLOCK || material == Material.JIGSAW;
    }
    
    private void addRotatedBlock(final int x, final int z, final double cos, final double sin, final Location center, final Set<Block> blocks) {
        final double xRotated = x * cos - z * sin;
        final double zRotated = x * sin + z * cos;
        final int xBlock = (int)Math.round(xRotated);
        final int zBlock = (int)Math.round(zRotated);
        final Block targetBlock = center.getBlock().getRelative(xBlock, 0, zBlock);
        blocks.add(targetBlock);
    }
    
    private void spawnBouncingBlock(final Block originBlock, final Block block) {
        final Location loc = block.getLocation().toCenterLocation();
        final FallingBlock fallingBlock = GeneralMethods.spawnFallingBlock(loc, originBlock.getType(), originBlock.getData(), true);
        fallingBlock.setDropItem(false);
        GeneralMethods.setVelocity((Entity)fallingBlock, new Vector(0.0, 0.3, 0.0));
        this.fallingBlocks.put(fallingBlock, new Expireable(1000L, System.currentTimeMillis()));
        this.affected.add(block);
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return this.damage == 0.0;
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
        return this.location;
    }
    
    @Override
    public EarthTremblingConfig getSkillConfig() {
        return EarthTremblingConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.A;
    }
}
