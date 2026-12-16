// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.fire.FireBulletConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.collision.Collider;
import com.projectkorra.projectkorra.util.CollisionDetector;
import com.projectkorra.projectkorra.util.collision.Sphere;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireBullet extends FireAbility implements Upgradeable
{
    int level;
    private Location location;
    private Vector direction;
    private double distanceTravelled;
    private final long range = 30L;
    private final long cooldown;
    private final long fireDurationTicks;
    private final double damage;
    private final double collisionRadius = 1.0;
    private final double speed = 0.75;
    private List<TempBlock> burnedBlocks;
    
    public FireBullet(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.fireDurationTicks = this.getSkillConfig().getFireTicks(this.level);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.burnedBlocks = new ArrayList<TempBlock>();
        if (!this.trySetCooldown()) {
            return;
        }
        this.location = player.getLocation().add(0.0, 1.2, 0.0);
        this.direction = player.getEyeLocation().getDirection().normalize().multiply(0.75);
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.distanceTravelled >= 30.0) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Fireball", this.location)) {
            this.remove();
            return;
        }
        this.location = this.location.add(this.direction);
        this.distanceTravelled += 0.75;
        final Block currentBlock = this.location.getBlock();
        if (this.shouldStopAtBlock(currentBlock)) {
            this.remove();
            return;
        }
        this.burnVegetation(currentBlock);
        ParticleEffect.LARGE_SMOKE.display(this.location, 0.2f, 0.2f, 0.2f, 0.05f, 5);
        for (int i = 0; i < 8; ++i) {
            final double offsetX = (Math.random() - 0.5) * 0.4;
            final double offsetY = (Math.random() - 0.5) * 0.4;
            final double offsetZ = (Math.random() - 0.5) * 0.4;
            final Location flameLocation = this.location.clone().add(offsetX, offsetY, offsetZ);
            ParticleEffect.FLAME.display(flameLocation, 0.0f, 0.0f, 0.0f, 0.08f, 1);
        }
        for (int i = 0; i < 3; ++i) {
            final double offsetX = (Math.random() - 0.5) * 0.5;
            final double offsetY = Math.random() * 0.5;
            final double offsetZ = (Math.random() - 0.5) * 0.5;
            final Location sparkLocation = this.location.clone().add(offsetX, offsetY, offsetZ);
            ParticleEffect.FLAME.display(sparkLocation, 0.0f, 0.0f, 0.0f, 0.12f, 1);
        }
        final boolean hit = CollisionDetector.checkEntityCollisions(this.player, new Sphere(this.location.toVector(), 1.0), this::doDamage);
        if (hit) {
            this.remove();
        }
    }
    
    private boolean shouldStopAtBlock(final Block block) {
        final Material type = block.getType();
        return ElementalAbility.isWater(block) || (type != Material.AIR && !this.isBurnableVegetation(type) && GeneralMethods.isSolid(block));
    }
    
    private boolean isBurnableVegetation(final Material type) {
        switch (type) {
            case GRASS:
            case TALL_GRASS:
            case FERN:
            case LARGE_FERN:
            case DEAD_BUSH:
            case DANDELION:
            case POPPY:
            case BLUE_ORCHID:
            case ALLIUM:
            case AZURE_BLUET:
            case RED_TULIP:
            case ORANGE_TULIP:
            case WHITE_TULIP:
            case PINK_TULIP:
            case OXEYE_DAISY:
            case CORNFLOWER:
            case LILY_OF_THE_VALLEY:
            case SUNFLOWER:
            case LILAC:
            case ROSE_BUSH:
            case PEONY:
            case WHEAT:
            case CARROTS:
            case POTATOES:
            case BEETROOTS:
            case SWEET_BERRY_BUSH:
            case VINE:
            case KELP:
            case KELP_PLANT:
            case SEAGRASS:
            case TALL_SEAGRASS: {
                return true;
            }
            default: {
                final String name = type.name();
                return name.contains("LEAVES") || name.contains("SAPLING") || name.contains("_GRASS") || name.contains("FLOWER") || name.contains("MUSHROOM");
            }
        }
    }
    
    private void burnVegetation(final Block block) {
        final Material type = block.getType();
        if (this.isBurnableVegetation(type)) {
            if (TempBlockManager.isTempBlock(block)) {
                return;
            }
            final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.AIR, true, null, 3000);
            this.burnedBlocks.add(tempBlock);
            ParticleEffect.FLAME.display(block.getLocation().add(0.5, 0.5, 0.5), 0.3f, 0.3f, 0.3f, 0.1f, 3);
            ParticleEffect.LARGE_SMOKE.display(block.getLocation().add(0.5, 0.5, 0.5), 0.2f, 0.2f, 0.2f, 0.05f, 2);
        }
    }
    
    private boolean doDamage(final Entity entity) {
        if (entity instanceof final LivingEntity target) {
            DamageHandler.damageEntity(entity, this.damage, this);
            if (target.getFireTicks() < this.fireDurationTicks) {
                target.setFireTicks((int)this.fireDurationTicks);
            }
            this.distanceTravelled = 30.0;
            return true;
        }
        return false;
    }
    
    @Override
    public void remove() {
        for (final TempBlock tempBlock : this.burnedBlocks) {
            if (tempBlock != null && !tempBlock.isReverted()) {
                tempBlock.revertBlock();
            }
        }
        this.burnedBlocks.clear();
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
        return "FireBullet";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    @Override
    public FireBulletConfig getSkillConfig() {
        return FireBulletConfig.getInstance();
    }
}
