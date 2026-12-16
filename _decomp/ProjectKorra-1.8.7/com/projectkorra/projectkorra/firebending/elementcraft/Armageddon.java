// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.fire.ArmageddonConfig;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.util.RayTraceResult;
import org.bukkit.World;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.collision.Collider;
import com.projectkorra.projectkorra.util.CollisionDetector;
import org.bukkit.FluidCollisionMode;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.collision.Sphere;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class Armageddon extends FireAbility implements Upgradeable
{
    int level;
    private long cooldown;
    private long chargeTime;
    private double range;
    private double damage;
    private double fallSpeed;
    private double collisionRadius;
    private double heightOffset;
    private int prepCount;
    private int fallCount;
    private long startTime;
    private boolean falling;
    private Location loc;
    private LivingEntity target;
    private Sphere sphere;
    
    public Armageddon(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.chargeTime = this.getSkillConfig().getFallDelay(this.level);
        this.range = 30.0;
        this.damage = 16.0;
        this.fallSpeed = 2.0;
        this.collisionRadius = 2.0;
        this.heightOffset = 6.0;
        this.prepCount = 20;
        this.fallCount = 10;
        if (!this.trySetCooldown()) {
            return;
        }
        final Entity e = GeneralMethods.getTargetedEntity(player, this.range);
        if (!(e instanceof LivingEntity)) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Armageddon", e.getLocation())) {
            return;
        }
        this.target = (LivingEntity)e;
        this.startTime = System.currentTimeMillis();
        this.loc = this.target.getLocation().clone().add(0.0, this.heightOffset, 0.0);
        this.sphere = new Sphere(this.loc.toVector(), this.collisionRadius);
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Armageddon", this.player.getLocation())) {
            this.remove();
            return;
        }
        final long elapsed = System.currentTimeMillis() - this.startTime;
        if (!this.falling && elapsed < this.chargeTime) {
            if (this.target.isValid() && !this.target.isDead()) {
                this.loc = this.target.getLocation().clone().add(0.0, this.heightOffset, 0.0);
                this.sphere = this.sphere.at(this.loc.toVector());
            }
            ParticleEffect.FLAME.display(this.loc, 1.0f, 1.0f, 1.0f, 0.0f, this.prepCount);
            ParticleEffect.SMOKE_LARGE.display(this.loc, 1.0f, 1.0f, 1.0f, 0.0f, this.prepCount / 2);
            return;
        }
        if (!this.falling) {
            this.falling = true;
        }
        final Location prevCenter = this.loc.clone();
        this.loc.subtract(0.0, this.fallSpeed, 0.0);
        this.sphere = this.sphere.at(this.loc.toVector());
        ParticleEffect.FLAME.display(this.loc, 0.5f, 0.5f, 0.5f, 0.0f, this.fallCount);
        ParticleEffect.SMOKE_LARGE.display(this.loc, 0.5f, 0.5f, 0.5f, 0.0f, this.fallCount / 2);
        final World world = this.player.getWorld();
        final RayTraceResult wallHit = world.rayTraceBlocks(new Location(world, prevCenter.getX(), prevCenter.getY(), prevCenter.getZ()), this.loc.toVector().subtract(prevCenter.toVector()), prevCenter.distance(this.loc), FluidCollisionMode.ALWAYS);
        if (wallHit != null) {
            final Location hitLoc = wallHit.getHitPosition().toLocation(world);
            for (int i = 0; i < this.fallCount; ++i) {
                ParticleEffect.FLAME.display(hitLoc, 0.5f, 0.5f, 0.5f, 0.0f, this.fallCount);
                ParticleEffect.SMOKE_LARGE.display(hitLoc, 0.5f, 0.5f, 0.5f, 0.0f, this.fallCount / 2);
            }
            this.remove();
            return;
        }
        final double thresholdY = this.target.getEyeLocation().getY() + this.collisionRadius;
        if (this.loc.getY() <= thresholdY && CollisionDetector.checkEntityCollisions(this.player, this.sphere, this::doDamage)) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (this.loc.getY() < this.target.getLocation().getY() - 1.0) {
            this.remove();
        }
    }
    
    private boolean doDamage(final Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return false;
        }
        if (entity instanceof final Player targetPlayer) {
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Armageddon", targetPlayer.getLocation())) {
                return false;
            }
        }
        DamageHandler.damageEntity(entity, this.damage, this);
        return true;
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
        return "Armageddon";
    }
    
    @Override
    public Location getLocation() {
        return this.loc;
    }
    
    @Override
    public ArmageddonConfig getSkillConfig() {
        return ArmageddonConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.U;
    }
}
