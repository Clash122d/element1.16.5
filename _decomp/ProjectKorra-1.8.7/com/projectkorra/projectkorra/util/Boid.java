// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.firebending.elementcraft.FireMan;
import org.bukkit.entity.Player;

public class Boid
{
    private final Player player;
    private final FireMan fireMan;
    private final Location location;
    private final Vector direction;
    private final double lineOfSightRange;
    private double speed;
    private double alignmentPower;
    private double pushPower;
    private double blockPushPower;
    private double turnSpeed;
    private final Vector gravity;
    private double range;
    private final double damage;
    private int ticksLived;
    
    public Boid(final Player player, final FireMan fireMan, final Location loc, final Vector dir, final double damage, final double range) {
        this.speed = 1.0;
        this.alignmentPower = 0.2;
        this.pushPower = 0.01;
        this.blockPushPower = 0.75;
        this.turnSpeed = 0.75;
        this.gravity = new Vector(0.0, -0.01, 0.0);
        this.player = player;
        this.fireMan = fireMan;
        this.location = loc;
        this.direction = dir;
        this.lineOfSightRange = 2.0;
        this.ticksLived = 0;
        this.range = range;
        this.damage = damage;
    }
    
    public void update() {
        if (this.range <= 0.0 || GeneralMethods.isSolid(this.location.getBlock())) {
            this.ticksLived = this.fireMan.getMaximumTick();
        }
        if (this.ticksLived > this.fireMan.getMaximumTick()) {
            return;
        }
        ++this.ticksLived;
        this.location.add(this.direction.normalize().multiply(this.speed));
        this.speed -= 0.01;
        this.range -= this.direction.length();
        final Vector newDirection = this.direction.clone();
        newDirection.add(this.seperationVector());
        newDirection.add(this.alignmentVector());
        final Vector turnVector = newDirection.clone().subtract(this.direction).multiply(this.turnSpeed);
        this.direction.add(turnVector);
        this.direction.add(this.gravity);
        this.pushPower += 0.005;
    }
    
    public void show() {
        if (this.ticksLived > this.fireMan.getMaximumTick()) {
            return;
        }
        FireAbility.playFirebendingParticles(this.location, 1, 0.075f, 0.075f, 0.075f);
    }
    
    public Vector seperationVector() {
        final Vector seperationVector = new Vector(0, 0, 0);
        for (final FireMan fs : CoreAbility.getAbilities(FireMan.class)) {
            if (fs.getPlayer().getWorld().equals(this.player.getWorld())) {
                boolean flag = false;
                for (final Boid b : fs.getBoids()) {
                    if (b.getLocation().distance(this.location) <= this.lineOfSightRange) {
                        if (fs.getPlayer().getUniqueId().equals(this.player.getUniqueId())) {
                            seperationVector.add(this.calculatePushVector(b, 1.0));
                        }
                        else {
                            seperationVector.add(this.calculatePushVector(b, 25.0));
                            flag = true;
                        }
                    }
                }
                if (!flag) {
                    continue;
                }
                this.ticksLived += this.fireMan.getMaximumTick() / 3;
            }
        }
        boolean flag = false;
        for (final Block b2 : GeneralMethods.getBlocksAroundPoint(this.location, this.lineOfSightRange - 0.5)) {
            if (GeneralMethods.isSolid(b2) || b2.isLiquid()) {
                seperationVector.add(this.calculatePushVector(b2, 1.0));
                flag = true;
            }
        }
        if (flag) {
            this.ticksLived += this.fireMan.getMaximumTick() / 6;
        }
        return seperationVector;
    }
    
    public Vector alignmentVector() {
        final Vector alignmentVector = new Vector(0, 0, 0);
        for (final Boid b : this.fireMan.getBoids()) {
            if (b.getLocation().distance(this.location) <= this.lineOfSightRange) {
                alignmentVector.add(b.getDirection());
            }
        }
        alignmentVector.normalize().multiply(this.alignmentPower);
        return alignmentVector;
    }
    
    public Vector calculatePushVector(final Boid b, final double power) {
        final double push = this.pushPower * (1.0 / (b.getLocation().distanceSquared(this.getLocation()) + 0.1)) * power;
        return this.getLocation().clone().toVector().subtract(b.getLocation().clone().toVector()).multiply(push);
    }
    
    public Vector calculatePushVector(final Block b, final double power) {
        final double push = this.blockPushPower * (1.0 / (b.getLocation().add(0.5, 0.5, 0.5).distanceSquared(this.getLocation()) + 0.1)) * power;
        return this.location.clone().toVector().subtract(b.getLocation().clone().toVector()).multiply(push);
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public FireMan getFireMan() {
        return this.fireMan;
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public double getLineOfSightRange() {
        return this.lineOfSightRange;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getAlignmentPower() {
        return this.alignmentPower;
    }
    
    @Generated
    public double getPushPower() {
        return this.pushPower;
    }
    
    @Generated
    public double getBlockPushPower() {
        return this.blockPushPower;
    }
    
    @Generated
    public double getTurnSpeed() {
        return this.turnSpeed;
    }
    
    @Generated
    public Vector getGravity() {
        return this.gravity;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public int getTicksLived() {
        return this.ticksLived;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setAlignmentPower(final double alignmentPower) {
        this.alignmentPower = alignmentPower;
    }
    
    @Generated
    public void setPushPower(final double pushPower) {
        this.pushPower = pushPower;
    }
    
    @Generated
    public void setBlockPushPower(final double blockPushPower) {
        this.blockPushPower = blockPushPower;
    }
    
    @Generated
    public void setTurnSpeed(final double turnSpeed) {
        this.turnSpeed = turnSpeed;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setTicksLived(final int ticksLived) {
        this.ticksLived = ticksLived;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Boid)) {
            return false;
        }
        final Boid other = (Boid)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getLineOfSightRange(), other.getLineOfSightRange()) != 0) {
            return false;
        }
        if (Double.compare(this.getSpeed(), other.getSpeed()) != 0) {
            return false;
        }
        if (Double.compare(this.getAlignmentPower(), other.getAlignmentPower()) != 0) {
            return false;
        }
        if (Double.compare(this.getPushPower(), other.getPushPower()) != 0) {
            return false;
        }
        if (Double.compare(this.getBlockPushPower(), other.getBlockPushPower()) != 0) {
            return false;
        }
        if (Double.compare(this.getTurnSpeed(), other.getTurnSpeed()) != 0) {
            return false;
        }
        if (Double.compare(this.getRange(), other.getRange()) != 0) {
            return false;
        }
        if (Double.compare(this.getDamage(), other.getDamage()) != 0) {
            return false;
        }
        if (this.getTicksLived() != other.getTicksLived()) {
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        Label_0206: {
            if (this$player == null) {
                if (other$player == null) {
                    break Label_0206;
                }
            }
            else if (this$player.equals(other$player)) {
                break Label_0206;
            }
            return false;
        }
        final Object this$fireMan = this.getFireMan();
        final Object other$fireMan = other.getFireMan();
        Label_0243: {
            if (this$fireMan == null) {
                if (other$fireMan == null) {
                    break Label_0243;
                }
            }
            else if (this$fireMan.equals(other$fireMan)) {
                break Label_0243;
            }
            return false;
        }
        final Object this$location = this.getLocation();
        final Object other$location = other.getLocation();
        Label_0280: {
            if (this$location == null) {
                if (other$location == null) {
                    break Label_0280;
                }
            }
            else if (this$location.equals(other$location)) {
                break Label_0280;
            }
            return false;
        }
        final Object this$direction = this.getDirection();
        final Object other$direction = other.getDirection();
        Label_0317: {
            if (this$direction == null) {
                if (other$direction == null) {
                    break Label_0317;
                }
            }
            else if (this$direction.equals(other$direction)) {
                break Label_0317;
            }
            return false;
        }
        final Object this$gravity = this.getGravity();
        final Object other$gravity = other.getGravity();
        if (this$gravity == null) {
            if (other$gravity == null) {
                return true;
            }
        }
        else if (this$gravity.equals(other$gravity)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Boid;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $lineOfSightRange = Double.doubleToLongBits(this.getLineOfSightRange());
        result = result * 59 + (int)($lineOfSightRange >>> 32 ^ $lineOfSightRange);
        final long $speed = Double.doubleToLongBits(this.getSpeed());
        result = result * 59 + (int)($speed >>> 32 ^ $speed);
        final long $alignmentPower = Double.doubleToLongBits(this.getAlignmentPower());
        result = result * 59 + (int)($alignmentPower >>> 32 ^ $alignmentPower);
        final long $pushPower = Double.doubleToLongBits(this.getPushPower());
        result = result * 59 + (int)($pushPower >>> 32 ^ $pushPower);
        final long $blockPushPower = Double.doubleToLongBits(this.getBlockPushPower());
        result = result * 59 + (int)($blockPushPower >>> 32 ^ $blockPushPower);
        final long $turnSpeed = Double.doubleToLongBits(this.getTurnSpeed());
        result = result * 59 + (int)($turnSpeed >>> 32 ^ $turnSpeed);
        final long $range = Double.doubleToLongBits(this.getRange());
        result = result * 59 + (int)($range >>> 32 ^ $range);
        final long $damage = Double.doubleToLongBits(this.getDamage());
        result = result * 59 + (int)($damage >>> 32 ^ $damage);
        result = result * 59 + this.getTicksLived();
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        final Object $fireMan = this.getFireMan();
        result = result * 59 + (($fireMan == null) ? 43 : $fireMan.hashCode());
        final Object $location = this.getLocation();
        result = result * 59 + (($location == null) ? 43 : $location.hashCode());
        final Object $direction = this.getDirection();
        result = result * 59 + (($direction == null) ? 43 : $direction.hashCode());
        final Object $gravity = this.getGravity();
        result = result * 59 + (($gravity == null) ? 43 : $gravity.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Boid(player=" + String.valueOf(this.getPlayer()) + ", fireMan=" + String.valueOf(this.getFireMan()) + ", location=" + String.valueOf(this.getLocation()) + ", direction=" + String.valueOf(this.getDirection()) + ", lineOfSightRange=" + this.getLineOfSightRange() + ", speed=" + this.getSpeed() + ", alignmentPower=" + this.getAlignmentPower() + ", pushPower=" + this.getPushPower() + ", blockPushPower=" + this.getBlockPushPower() + ", turnSpeed=" + this.getTurnSpeed() + ", gravity=" + String.valueOf(this.getGravity()) + ", range=" + this.getRange() + ", damage=" + this.getDamage() + ", ticksLived=" + this.getTicksLived();
    }
}
