// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import java.util.Iterator;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirSpout extends AirAbility
{
    private int angle;
    private long animTime;
    private long interval;
    private long duration;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Height")
    private double height;
    private Location oldLocation;
    private int ticks;
    private int speedViolations;
    private static final int DIRECTIONS = 8;
    private static final double MAX_SPEED_PER_TICK = 0.16;
    private static final int MAX_SPEED_VIOLATIONS_PER_SECOND = 7;
    
    public AirSpout(final Player player) {
        super(player);
        this.ticks = 0;
        this.speedViolations = 0;
        final AirSpout spout = CoreAbility.getAbility(player, AirSpout.class);
        if (spout != null) {
            this.bPlayer.addCooldown(spout);
            spout.remove();
            return;
        }
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.angle = 0;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirSpout.Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Air.AirSpout.Duration");
        this.animTime = System.currentTimeMillis();
        this.interval = CoreAbility.getConfig().getLong("Abilities.Air.AirSpout.Interval");
        this.height = CoreAbility.getConfig().getDouble("Abilities.Air.AirSpout.Height");
        final double heightRemoveThreshold = 2.0;
        if (!this.isWithinMaxSpoutHeight(2.0)) {
            return;
        }
        ProjectKorra.flightHandler.createInstance(player, this.getName());
        if (this.bPlayer.isAvatarState()) {
            this.height = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirSpout.Height");
        }
        this.oldLocation = player.getLocation();
        this.start();
    }
    
    @Deprecated
    public static boolean removeSpouts(Location loc0, final double radius, final Player sourceplayer) {
        boolean removed = false;
        for (final AirSpout spout : CoreAbility.getAbilities(AirSpout.class)) {
            if (!spout.player.equals(sourceplayer)) {
                final Location loc = spout.player.getLocation().getBlock().getLocation();
                loc0 = loc0.getBlock().getLocation();
                final double dx = loc.getX() - loc0.getX();
                final double dy = loc.getY() - loc0.getY();
                final double dz = loc.getZ() - loc0.getZ();
                final double distance = Math.sqrt(dx * dx + dz * dz);
                if (distance > radius || dy <= 0.0 || dy >= spout.height) {
                    continue;
                }
                spout.remove();
                removed = true;
            }
        }
        return removed;
    }
    
    private void allowFlight() {
        if (!this.player.getAllowFlight()) {
            this.player.setAllowFlight(true);
        }
        if (!this.player.isFlying()) {
            this.player.setFlying(true);
        }
    }
    
    private boolean isWithinMaxSpoutHeight(final double threshold) {
        final Block ground = this.getGround();
        if (ground == null) {
            return false;
        }
        final double playerHeight = this.player.getLocation().getY();
        return playerHeight <= ground.getLocation().getY() + this.height + threshold;
    }
    
    private Block getGround() {
        final Block standingblock = this.player.getLocation().getBlock();
        for (int i = 0; i <= this.height + 5.0; ++i) {
            final Block block = standingblock.getRelative(BlockFace.DOWN, i);
            if (GeneralMethods.isSolid(block) || block.isLiquid()) {
                return block;
            }
        }
        return null;
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || !this.bPlayer.canBendIgnoreBinds(this) || !this.bPlayer.canBind(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        final Location oldLocation = this.oldLocation;
        final Location newLocation = this.player.getLocation();
        this.oldLocation = newLocation;
        if (distanceSquared(oldLocation, newLocation) > 0.16) {
            ++this.speedViolations;
        }
        ++this.ticks;
        if (this.ticks >= 20) {
            this.ticks = 0;
            if (this.speedViolations > 7) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            this.speedViolations = 0;
        }
        final double heightRemoveThreshold = 2.0;
        if (!this.isWithinMaxSpoutHeight(2.0)) {
            this.remove();
            return;
        }
        final Block eyeBlock = this.player.getEyeLocation().getBlock();
        if (eyeBlock.isLiquid() || GeneralMethods.isSolid(eyeBlock)) {
            this.remove();
            return;
        }
        this.player.setFallDistance(0.0f);
        this.player.setSprinting(false);
        if (new Random().nextInt(4) == 0) {
            AirAbility.playAirbendingSound(this.player.getLocation());
        }
        final Block block = this.getGround();
        if (block != null) {
            final double dy = this.player.getLocation().getY() - block.getY();
            if (dy > this.height) {
                this.removeFlight();
            }
            else {
                this.allowFlight();
            }
            this.rotateAirColumn(block);
        }
        else {
            this.remove();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
    }
    
    private void removeFlight() {
        if (this.player.getAllowFlight()) {
            this.player.setAllowFlight(false);
        }
        if (this.player.isFlying()) {
            this.player.setFlying(false);
        }
    }
    
    private void rotateAirColumn(final Block block) {
        if (!this.player.getWorld().equals(block.getWorld())) {
            return;
        }
        if (System.currentTimeMillis() >= this.animTime + this.interval) {
            this.animTime = System.currentTimeMillis();
            Location location = block.getLocation();
            final Location playerLoc = this.player.getLocation();
            location = new Location(location.getWorld(), playerLoc.getX(), location.getY(), playerLoc.getZ());
            int index = this.angle;
            final double dy = Math.min(playerLoc.getY() - block.getY(), this.height);
            this.angle = ((this.angle >= 8) ? 0 : (this.angle + 1));
            for (int i = 1; i <= dy; ++i) {
                index = ((index >= 8) ? 0 : (index + 1));
                final Location effectLoc = new Location(location.getWorld(), location.getX(), (double)(block.getY() + i), location.getZ());
                AirAbility.playAirbendingParticles(effectLoc, 3, 0.4f, 0.4f, 0.4f);
            }
        }
    }
    
    @Override
    public String getName() {
        return "AirSpout";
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
    public boolean isCollidable() {
        return true;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        final Location topLoc = this.player.getLocation().getBlock().getLocation();
        final double ySpacing = 3.0;
        for (double i = 0.0; i <= this.height; i += 3.0) {
            locations.add(topLoc.clone().add(0.0, -i, 0.0));
        }
        return locations;
    }
    
    public int getAngle() {
        return this.angle;
    }
    
    public void setAngle(final int angle) {
        this.angle = angle;
    }
    
    public long getAnimTime() {
        return this.animTime;
    }
    
    public void setAnimTime(final long animTime) {
        this.animTime = animTime;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public double getHeight() {
        return this.height;
    }
    
    public void setHeight(final double height) {
        this.height = height;
    }
    
    private static double distanceSquared(final Location first, final Location second) {
        if (first.getWorld() != second.getWorld()) {
            return Double.MAX_VALUE;
        }
        return first.distanceSquared(second);
    }
}
