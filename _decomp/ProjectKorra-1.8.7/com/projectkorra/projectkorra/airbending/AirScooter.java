// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import org.bukkit.Location;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.util.Vector;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirScooter extends AirAbility
{
    @Attribute("Speed")
    private double speed;
    private double interval;
    @Attribute("Radius")
    private double radius;
    @Attribute("Cooldown")
    private long cooldown;
    private long duration;
    private double maxHeightFromGround;
    private Block floorblock;
    private Random random;
    private ArrayList<Double> angles;
    private double phi;
    
    public AirScooter(final Player player) {
        super(player);
        this.phi = 0.0;
        if (check(player)) {
            return;
        }
        if (!player.isSprinting() || GeneralMethods.isSolid(player.getEyeLocation().getBlock()) || player.getEyeLocation().getBlock().isLiquid()) {
            return;
        }
        if (GeneralMethods.isSolid(player.getLocation().add(0.0, -0.5, 0.0).getBlock())) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirScooter.Speed");
        this.interval = CoreAbility.getConfig().getDouble("Abilities.Air.AirScooter.Interval");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air.AirScooter.Radius");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirScooter.Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Air.AirScooter.Duration");
        this.maxHeightFromGround = CoreAbility.getConfig().getDouble("Abilities.Air.AirScooter.MaxHeightFromGround");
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
        this.start();
    }
    
    public static boolean check(final Player player) {
        if (CoreAbility.hasAbility(player, AirScooter.class)) {
            CoreAbility.getAbility(player, AirScooter.class).remove();
            return true;
        }
        return false;
    }
    
    private void getFloor() {
        this.floorblock = null;
        for (int i = 0; i <= this.maxHeightFromGround; ++i) {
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
            if (this.player.getVelocity().length() < this.speed * 0.3) {
                this.remove();
                return;
            }
            this.spinScooter();
        }
        final double distance = this.player.getLocation().getY() - this.floorblock.getY();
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
        final Vector v = velocity.clone().setY(0);
        final Block b = this.floorblock.getLocation().clone().add(v.multiply(1.2)).getBlock();
        if (!GeneralMethods.isSolid(b) && !b.isLiquid()) {
            velocity.add(new Vector(0.0, -0.6, 0.0));
        }
        else if (GeneralMethods.isSolid(b.getRelative(BlockFace.UP)) || b.getRelative(BlockFace.UP).isLiquid()) {
            velocity.add(new Vector(0.0, 1.0, 0.0));
        }
        final Location loc = this.player.getLocation();
        if (!ElementalAbility.isWater(this.player.getLocation().add(0.0, 2.0, 0.0).getBlock())) {
            loc.setY(this.floorblock.getY() + 1.5);
            this.player.setSprinting(false);
            this.player.removePotionEffect(PotionEffectType.SPEED);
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
        return "AirScooter";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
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
        return true;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    public double getInterval() {
        return this.interval;
    }
    
    public void setInterval(final double interval) {
        this.interval = interval;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    public double getMaxHeightFromGround() {
        return this.maxHeightFromGround;
    }
    
    public void setMaxHeightFromGround(final double maxHeightFromGround) {
        this.maxHeightFromGround = maxHeightFromGround;
    }
    
    public Block getFloorblock() {
        return this.floorblock;
    }
    
    public void setFloorblock(final Block floorblock) {
        this.floorblock = floorblock;
    }
}
