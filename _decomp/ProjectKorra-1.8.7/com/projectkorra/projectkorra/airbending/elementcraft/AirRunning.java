// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import lombok.Generated;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirRunningConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirRunning extends AirAbility implements Upgradeable
{
    int level;
    @Attribute("Speed")
    private double speed;
    private double interval;
    @Attribute("Radius")
    private double radius;
    @Attribute("Cooldown")
    private long cooldown;
    private long duration;
    private double originHeight;
    private Block floorblock;
    private Random random;
    private ArrayList<Double> angles;
    private double phi;
    
    public AirRunning(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.phi = 0.0;
        if (check(player)) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirRunning.Speed", 1.0);
        this.interval = CoreAbility.getConfig().getDouble("Abilities.Air.AirRunning.Interval", 1.0);
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air.AirRunning.Radius", 1.0);
        this.random = new Random();
        this.angles = new ArrayList<Double>();
        ProjectKorra.flightHandler.createInstance(player, this.getName());
        player.setAllowFlight(true);
        player.setFlying(true);
        player.setSprinting(false);
        player.setSneaking(false);
        for (int i = 0; i < 5; ++i) {
            this.angles.add((double)(60 * i));
        }
        this.originHeight = player.getLocation().getY();
        this.start();
    }
    
    public static boolean check(final Player player) {
        if (CoreAbility.hasAbility(player, AirRunning.class)) {
            CoreAbility.getAbility(player, AirRunning.class).remove();
            return true;
        }
        return false;
    }
    
    private void getFloor() {
        this.floorblock = null;
        for (int i = 0; i <= this.originHeight; ++i) {
            final Block block = this.player.getEyeLocation().getBlock().getRelative(BlockFace.DOWN, i);
            if (GeneralMethods.isSolid(block) || block.isLiquid()) {
                this.floorblock = block;
                return;
            }
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        this.getFloor();
        if (this.floorblock == null) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        Vector velocity = this.player.getEyeLocation().getDirection().clone().normalize();
        velocity = velocity.clone().normalize().multiply(this.speed);
        if (System.currentTimeMillis() > this.getStartTime() + this.interval) {
            if (!this.player.isOnGround() && this.player.getVelocity().length() < this.speed * 0.1) {
                this.remove();
                return;
            }
            this.spinScooter();
        }
        final double distance = this.player.getLocation().getY() - this.originHeight;
        final double dx = Math.abs(distance - 2.4);
        if (distance > 2.75) {
            velocity.setY(-0.25 * dx * dx);
        }
        else if (distance < 2.0) {
            velocity.setY(0.25 * dx * dx);
        }
        else {
            velocity.setY(0);
        }
        GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 2.0).forEach(entity -> {
            if (entity == this.player) {
                return;
            }
            else {
                entity.setVelocity(entity.getLocation().subtract(this.player.getLocation()).toVector().add(new Vector(0, 1, 0)).normalize().multiply(3));
                return;
            }
        });
        final Location loc = this.player.getLocation();
        if (!ElementalAbility.isWater(this.player.getLocation().add(0.0, 2.0, 0.0).getBlock())) {
            loc.setY(this.floorblock.getY() + 1.5);
            this.player.setSprinting(false);
            this.player.setVelocity(velocity);
            if (this.random.nextInt(4) == 0) {
                AirAbility.playAirbendingSound(this.player.getLocation());
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
        this.bPlayer.addCooldown(this);
    }
    
    private void spinScooter() {
        final Location origin = this.player.getLocation();
        final Location origin2 = this.player.getLocation();
        this.phi += 1.2566370614359172;
        for (double theta = 0.0; theta <= 6.283185307179586; theta += 0.3141592653589793) {
            final double r = 0.6;
            final double x = 0.6 * Math.cos(theta) * Math.sin(this.phi);
            final double y = 0.6 * Math.cos(this.phi);
            final double z = 0.6 * Math.sin(theta) * Math.sin(this.phi);
            origin.add(x, y, z);
            AirAbility.playAirbendingParticles(origin, 1, 0.0f, 0.0f, 0.0f);
            origin.subtract(x, y, z);
        }
        for (double theta = 0.0; theta <= 6.283185307179586; theta += 0.3141592653589793) {
            final double r = 0.6;
            final double x = 0.6 * Math.cos(theta) * Math.sin(this.phi);
            final double y = 0.6 * Math.cos(this.phi);
            final double z = 0.6 * Math.sin(theta) * Math.sin(this.phi);
            origin2.subtract(x, y, z);
            AirAbility.playAirbendingParticles(origin2, 1, 0.0f, 0.0f, 0.0f);
            origin2.add(x, y, z);
        }
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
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
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    @Override
    public AirRunningConfig getSkillConfig() {
        return AirRunningConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public void setInterval(final double interval) {
        this.interval = interval;
    }
    
    @Generated
    public double getInterval() {
        return this.interval;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public void setOriginHeight(final double originHeight) {
        this.originHeight = originHeight;
    }
    
    @Generated
    public double getOriginHeight() {
        return this.originHeight;
    }
    
    @Generated
    public void setFloorblock(final Block floorblock) {
        this.floorblock = floorblock;
    }
    
    @Generated
    public Block getFloorblock() {
        return this.floorblock;
    }
}
