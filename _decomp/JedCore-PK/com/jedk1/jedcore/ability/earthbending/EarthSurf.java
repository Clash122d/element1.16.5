// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.Ability;
import com.jedk1.jedcore.util.TempFallingBlock;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.BlockFace;
import com.jedk1.jedcore.util.VersionUtil;
import com.jedk1.jedcore.util.MaterialUtil;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.GameMode;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashSet;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Set;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthSurf extends EarthAbility implements AddonAbility
{
    private static final double TARGET_HEIGHT = 1.5;
    private Location location;
    private double prevHealth;
    private double distOffset;
    private long cooldown;
    private long minimumCooldown;
    private long duration;
    private boolean cooldownEnabled;
    private boolean durationEnabled;
    private boolean removeOnAnyDamage;
    private double speed;
    private double springStiffness;
    private Set<Block> ridingBlocks;
    private CollisionDetector collisionDetector;
    private DoubleSmoother heightSmoother;
    private boolean canFly;
    
    public EarthSurf(final Player player) {
        super(player);
        this.distOffset = 2.5;
        this.ridingBlocks = new HashSet<Block>();
        this.collisionDetector = new DefaultCollisionDetector();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)EarthSurf.class)) {
            ((EarthSurf)getAbility(player, (Class)EarthSurf.class)).remove();
            return;
        }
        this.setFields();
        this.location = player.getLocation();
        this.canFly = (player.getAllowFlight() && player.getGameMode() == GameMode.CREATIVE);
        if (this.canStart()) {
            this.prevHealth = player.getHealth();
            player.setAllowFlight(true);
            player.setFlying(false);
            this.start();
        }
    }
    
    private boolean canStart() {
        final Block beneath = this.getBlockBeneath(this.player.getLocation().clone());
        final double maxHeight = this.getMaxHeight();
        return isEarthbendable(this.player, beneath) && !isMetal(beneath) && beneath.getLocation().distanceSquared(this.player.getLocation()) <= maxHeight * maxHeight;
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.EarthSurf.Cooldown.Cooldown");
        this.minimumCooldown = config.getLong("Abilities.Earth.EarthSurf.Cooldown.MinimumCooldown");
        this.duration = config.getLong("Abilities.Earth.EarthSurf.Duration.Duration");
        this.cooldownEnabled = config.getBoolean("Abilities.Earth.EarthSurf.Cooldown.Enabled");
        this.durationEnabled = config.getBoolean("Abilities.Earth.EarthSurf.Duration.Enabled");
        this.removeOnAnyDamage = config.getBoolean("Abilities.Earth.EarthSurf.RemoveOnAnyDamage");
        this.speed = config.getDouble("Abilities.Earth.EarthSurf.Speed");
        this.springStiffness = config.getDouble("Abilities.Earth.EarthSurf.SpringStiffness");
        final int smootherSize = config.getInt("Abilities.Earth.EarthSurf.HeightTolerance");
        this.heightSmoother = new DoubleSmoother(Math.max(smootherSize, 1));
        if (config.getBoolean("Abilities.Earth.EarthSurf.RelaxedCollisions")) {
            this.collisionDetector = new RelaxedCollisionDetector();
        }
        if (!config.getBoolean("Abilities.Earth.EarthSurf.Cooldown.Scaled")) {
            this.minimumCooldown = this.cooldown;
        }
    }
    
    public void progress() {
        if (this.shouldRemove()) {
            this.remove();
            return;
        }
        this.player.setFlying(false);
        if (!this.collisionDetector.isColliding(this.player) && this.player.getHealth() >= this.prevHealth) {
            this.movePlayer();
            if (this.removeOnAnyDamage) {
                this.prevHealth = this.player.getHealth();
            }
        }
        else {
            this.remove();
        }
    }
    
    private boolean shouldRemove() {
        return this.player == null || this.player.isDead() || !this.player.isOnline() || !this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this) || !isEarthbendable(this.player, this.getBlockBeneath(this.player.getLocation().clone())) || (this.durationEnabled && System.currentTimeMillis() > this.getStartTime() + this.duration) || this.player.isSneaking();
    }
    
    private void movePlayer() {
        (this.location = this.player.getEyeLocation().clone()).setPitch(0.0f);
        final Vector direction = this.location.getDirection().normalize();
        final double height = this.getPlayerDistance();
        final double maxHeight = this.getMaxHeight();
        final double smoothedHeight = this.heightSmoother.add(height);
        if (smoothedHeight > maxHeight) {
            this.remove();
            return;
        }
        final double displacement = height - 1.5;
        double force = -this.springStiffness * displacement;
        final double maxForce = 0.5;
        if (Math.abs(force) > 0.5) {
            force = force / Math.abs(force) * 0.5;
        }
        final Vector velocity = direction.clone().multiply(this.speed).setY(force);
        this.rideWave();
        GeneralMethods.setVelocity((Entity)this.player, velocity);
        this.player.setFallDistance(0.0f);
    }
    
    private double getMaxHeight() {
        return 3.5;
    }
    
    private double getPlayerDistance() {
        final Location l = this.player.getLocation().clone();
        while (l.getBlock() != null) {
            if (l.getBlockY() <= 1 || (l.getBlock().getType() == Material.AIR && this.ridingBlocks.contains(l.getBlock())) || GeneralMethods.isSolid(l.getBlock())) {
                return this.player.getLocation().getY() - l.getY();
            }
            l.add(0.0, -0.1, 0.0);
        }
        return this.player.getLocation().getY() - l.getY();
    }
    
    private Block getBlockBeneath(final Location l) {
        while (l.getBlock() != null && l.getBlockY() > 1 && MaterialUtil.isTransparent(l.getBlock())) {
            l.add(0.0, -0.5, 0.0);
        }
        return l.getBlock();
    }
    
    private void rideWave() {
        for (int i = 0; i < 3; ++i) {
            final Location loc = this.location.clone();
            if (i < 2) {
                loc.add(this.getSideDirection(i));
            }
            final Location bL = loc.clone().add(0.0, -2.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset)).toLocation(this.player.getWorld());
            while (loc.clone().add(0.0, -2.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset)).toLocation(this.player.getWorld()).getBlock().getType() != Material.AIR) {
                loc.add(0.0, 0.1, 0.0);
            }
            if (isEarthbendable(this.player, this.getBlockBeneath(loc.clone().add(0.0, -2.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset)).toLocation(this.player.getWorld()))) && this.getBlockBeneath(bL) != null) {
                final Block block = loc.clone().add(0.0, -3.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset - 0.5)).toLocation(this.player.getWorld()).getBlock();
                final Location temp = loc.clone().add(0.0, -2.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset)).toLocation(this.player.getWorld());
                if (block.getLocation().getY() <= this.player.getLocation().getY()) {
                    if (VersionUtil.isPassiveSand(block)) {
                        VersionUtil.revertSand(block);
                    }
                    if (!GeneralMethods.isSolid(block.getLocation().add(0.0, 1.0, 0.0).getBlock()) && block.getLocation().add(0.0, 1.0, 0.0).getBlock().getType() != null && block.getLocation().add(0.0, 1.0, 0.0).getBlock().getType() != Material.AIR) {
                        if (VersionUtil.isPassiveSand(block.getRelative(BlockFace.UP))) {
                            VersionUtil.revertSand(block.getRelative(BlockFace.UP));
                        }
                        TempBlockManager.createTempBlock(block.getRelative(BlockFace.UP), Material.AIR);
                    }
                    if (GeneralMethods.isSolid(block)) {
                        this.ridingBlocks.add(block);
                        RegenTempBlock.addTempRegen(block, Material.AIR, (byte)0, 1000L, b -> this.ridingBlocks.remove(b));
                    }
                    else {
                        RegenTempBlock.addTempRegen(block, Material.AIR, (byte)0, 1000L);
                    }
                    new TempFallingBlock(temp, this.getBlockBeneath(bL).getType(), this.getBlockBeneath(bL).getData(), new Vector(0.0, 0.25, 0.0), (Ability)this, true);
                    for (final Entity e : GeneralMethods.getEntitiesAroundPoint(loc.clone().add(0.0, -2.9, 0.0).toVector().add(this.location.clone().getDirection().multiply(this.distOffset)).toLocation(this.player.getWorld()), 1.5)) {
                        if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                            e.setVelocity(new Vector(0.0, 0.3, 0.0));
                        }
                    }
                }
            }
        }
    }
    
    private Vector getSideDirection(final int side) {
        final Vector direction = this.location.clone().getDirection().normalize();
        switch (side) {
            case 0: {
                return new Vector(-direction.getZ(), 0.0, direction.getX()).normalize();
            }
            case 1: {
                return new Vector(direction.getZ(), 0.0, -direction.getX()).normalize();
            }
            default: {
                return null;
            }
        }
    }
    
    public void remove() {
        this.player.setAllowFlight(this.canFly);
        this.player.setFlying(false);
        if (this.cooldownEnabled && this.player.isOnline()) {
            long scaledCooldown = this.cooldown;
            if (this.durationEnabled && this.duration > 0L) {
                final double t = Math.min((System.currentTimeMillis() - this.getStartTime()) / (double)this.duration, 1.0);
                scaledCooldown = Math.max((long)(this.cooldown * t), this.minimumCooldown);
            }
            this.bPlayer.addCooldown((Ability)this, scaledCooldown);
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "EarthSurf";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthSurf.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthSurf.Enabled");
    }
    
    private static class DoubleSmoother
    {
        private double[] values;
        private int size;
        private int index;
        
        public DoubleSmoother(final int size) {
            this.size = size;
            this.index = 0;
            this.values = new double[size];
        }
        
        public double add(final double value) {
            this.values[this.index] = value;
            this.index = (this.index + 1) % this.size;
            return this.get();
        }
        
        public double get() {
            return Arrays.stream(this.values).sum() / this.size;
        }
    }
    
    private abstract class AbstractCollisionDetector implements CollisionDetector
    {
        protected boolean isCollision(final Location location) {
            final Block block = location.getBlock();
            return !MaterialUtil.isTransparent(block) || block.isLiquid() || block.getType().isSolid();
        }
    }
    
    private class DefaultCollisionDetector extends AbstractCollisionDetector
    {
        @Override
        public boolean isColliding(final Player player) {
            final Location front = player.getEyeLocation().clone();
            front.setPitch(0.0f);
            final Vector direction = front.getDirection().clone().setY(0).normalize();
            final double playerSpeed = player.getVelocity().clone().setY(0).length();
            front.add(direction.clone().multiply(Math.max(EarthSurf.this.speed, playerSpeed)));
            for (int i = 0; i < 3; ++i) {
                final Location location = front.clone().add(0.0, (double)(-i), 0.0);
                if (this.isCollision(location)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    private class RelaxedCollisionDetector extends AbstractCollisionDetector
    {
        @Override
        public boolean isColliding(final Player player) {
            final Location front = player.getEyeLocation().clone().subtract(0.0, 0.5, 0.0);
            front.setPitch(0.0f);
            final Vector direction = front.getDirection().clone().setY(0).normalize();
            final double playerSpeed = player.getVelocity().clone().setY(0).length();
            front.add(direction.clone().multiply(Math.max(EarthSurf.this.speed, playerSpeed)));
            return this.isCollision(front);
        }
    }
    
    private interface CollisionDetector
    {
        boolean isColliding(final Player p0);
    }
}
