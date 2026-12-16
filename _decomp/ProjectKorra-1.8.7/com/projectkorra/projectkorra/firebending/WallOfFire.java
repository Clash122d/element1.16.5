// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.List;
import java.util.Random;
import com.projectkorra.projectkorra.ability.FireAbility;

public class WallOfFire extends FireAbility
{
    private final Random random;
    private final List<Block> blocks;
    private boolean active;
    private int damageTick;
    private int intervalTick;
    private int range;
    private int height;
    private int width;
    private int damage;
    private long cooldown;
    private long damageInterval;
    private long duration;
    private long time;
    private long interval;
    private double fireTicks;
    private double maxAngle;
    private Location origin;
    
    public WallOfFire(final Player player) {
        super(player);
        this.active = true;
        this.maxAngle = CoreAbility.getConfig().getDouble("Abilities.Fire.WallOfFire.MaxAngle");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Fire.WallOfFire.Interval");
        this.range = CoreAbility.getConfig().getInt("Abilities.Fire.WallOfFire.Range");
        this.height = CoreAbility.getConfig().getInt("Abilities.Fire.WallOfFire.Height");
        this.width = CoreAbility.getConfig().getInt("Abilities.Fire.WallOfFire.Width");
        this.damage = CoreAbility.getConfig().getInt("Abilities.Fire.WallOfFire.Damage");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.WallOfFire.Cooldown");
        this.damageInterval = CoreAbility.getConfig().getLong("Abilities.Fire.WallOfFire.DamageInterval");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Fire.WallOfFire.Duration");
        this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.WallOfFire.FireTicks");
        this.random = new Random();
        this.blocks = new ArrayList<Block>();
        if (CoreAbility.hasAbility(player, WallOfFire.class) && !this.bPlayer.isAvatarState()) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.origin = GeneralMethods.getTargetedLocation(player, this.range);
        if (ElementalAbility.isDay(player.getWorld())) {
            this.width = (int)this.getDayFactor(this.width);
            this.height = (int)this.getDayFactor(this.height);
            this.duration = (long)this.getDayFactor((double)this.duration);
            this.damage = (int)this.getDayFactor(this.damage);
        }
        if (this.bPlayer.isAvatarState()) {
            this.width = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.WallOfFire.Width");
            this.height = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.WallOfFire.Height");
            this.duration = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Fire.WallOfFire.Duration");
            this.damage = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.WallOfFire.Damage");
            this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.WallOfFire.FireTicks");
        }
        this.time = System.currentTimeMillis();
        final Block block = this.origin.getBlock();
        if (block.isLiquid() || GeneralMethods.isSolid(block)) {
            return;
        }
        final Vector direction = player.getEyeLocation().getDirection();
        final Vector compare = direction.clone();
        compare.setY(0);
        if (Math.abs(direction.angle(compare)) > Math.toRadians(this.maxAngle)) {
            return;
        }
        this.initializeBlocks();
        this.start();
        this.bPlayer.addCooldown(this);
    }
    
    private void affect(final Entity entity) {
        GeneralMethods.setVelocity(entity, new Vector(0, 0, 0));
        if (entity instanceof final LivingEntity livingEntity) {
            final Block block = livingEntity.getEyeLocation().getBlock();
            if (TempBlockManager.isTempBlock(block) && ElementalAbility.isIce(block)) {
                return;
            }
            DamageHandler.damageEntity(entity, this.damage, this);
            AirAbility.breakBreathbendingHold(entity);
        }
        entity.setFireTicks((int)(this.fireTicks * 20.0));
        new FireDamageTimer(entity, this.player);
    }
    
    private void damage() {
        double radius = this.height;
        if (radius < this.width) {
            radius = this.width;
        }
        ++radius;
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.origin, radius);
        entities.remove(this.player);
        for (final Entity entity : entities) {
            if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                continue;
            }
            for (final Block block : this.blocks) {
                if (entity.getLocation().distanceSquared(block.getLocation()) <= 2.25) {
                    this.affect(entity);
                    break;
                }
            }
        }
    }
    
    private void display() {
        for (final Block block : this.blocks) {
            if (!this.isTransparent(block)) {
                continue;
            }
            ParticleEffect.FLAME.display(block.getLocation(), 0.6f, 0.6f, 0.6f, 0.0f, 3);
            ParticleEffect.SMOKE.display(block.getLocation(), 0.6f, 0.6f, 0.6f, 0.0f, 1);
            if (this.random.nextInt(7) != 0) {
                continue;
            }
            FireAbility.playFirebendingSound(block.getLocation());
        }
    }
    
    private void initializeBlocks() {
        Vector direction = this.player.getEyeLocation().getDirection();
        direction = direction.normalize();
        Vector ortholr = GeneralMethods.getOrthogonalVector(direction, 0.0, 1.0);
        ortholr = ortholr.normalize();
        Vector orthoud = GeneralMethods.getOrthogonalVector(direction, 90.0, 1.0);
        orthoud = orthoud.normalize();
        final double w = this.width;
        final double h = this.height;
        for (double i = -w; i <= w; ++i) {
            for (double j = -h; j <= h; ++j) {
                Location location = this.origin.clone().add(orthoud.clone().multiply(j));
                location = location.add(ortholr.clone().multiply(i));
                if (!GeneralMethods.isRegionProtectedFromBuild(this, location)) {
                    final Block block = location.getBlock();
                    if (!this.blocks.contains(block)) {
                        this.blocks.add(block);
                    }
                }
            }
        }
    }
    
    @Override
    public void progress() {
        this.time = System.currentTimeMillis();
        if (this.time - this.getStartTime() > this.cooldown) {
            this.remove();
            return;
        }
        if (!this.active) {
            return;
        }
        if (this.time - this.getStartTime() > this.duration) {
            this.active = false;
            return;
        }
        if (this.time - this.getStartTime() > this.intervalTick * this.interval) {
            ++this.intervalTick;
            this.display();
        }
        if (this.time - this.getStartTime() > this.damageTick * this.damageInterval) {
            ++this.damageTick;
            this.damage();
        }
    }
    
    @Override
    public String getName() {
        return "WallOfFire";
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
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
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final Block block : this.blocks) {
            locations.add(block.getLocation());
        }
        return locations;
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    public int getDamageTick() {
        return this.damageTick;
    }
    
    public void setDamageTick(final int damageTick) {
        this.damageTick = damageTick;
    }
    
    public int getIntervalTick() {
        return this.intervalTick;
    }
    
    public void setIntervalTick(final int intervalTick) {
        this.intervalTick = intervalTick;
    }
    
    public int getRange() {
        return this.range;
    }
    
    public void setRange(final int range) {
        this.range = range;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void setHeight(final int height) {
        this.height = height;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    public int getDamage() {
        return this.damage;
    }
    
    public void setDamage(final int damage) {
        this.damage = damage;
    }
    
    public long getDamageInterval() {
        return this.damageInterval;
    }
    
    public void setDamageInterval(final long damageInterval) {
        this.damageInterval = damageInterval;
    }
    
    public long getDuration() {
        return this.duration;
    }
    
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public double getFireTicks() {
        return this.fireTicks;
    }
    
    public void setFireTicks(final double fireTicks) {
        this.fireTicks = fireTicks;
    }
    
    public double getMaxAngle() {
        return this.maxAngle;
    }
    
    public void setMaxAngle(final double maxAngle) {
        this.maxAngle = maxAngle;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public List<Block> getBlocks() {
        return this.blocks;
    }
}
