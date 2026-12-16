// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class RaiseEarthWall extends EarthAbility
{
    private int selectRange;
    private int height;
    private int width;
    private long cooldown;
    private Location location;
    
    public RaiseEarthWall(final Player player) {
        super(player);
        this.selectRange = CoreAbility.getConfig().getInt("Abilities.Earth.RaiseEarth.Wall.SelectRange");
        this.height = CoreAbility.getConfig().getInt("Abilities.Earth.RaiseEarth.Wall.Height");
        this.width = CoreAbility.getConfig().getInt("Abilities.Earth.RaiseEarth.Wall.Width");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.RaiseEarth.Wall.Cooldown");
        if (!this.bPlayer.canBend(this) || this.bPlayer.isOnCooldown("RaiseEarthWall")) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.height = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Earth.RaiseEarth.Wall.Height");
            this.width = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Earth.RaiseEarth.Wall.Width");
        }
        final Vector direction = player.getEyeLocation().getDirection().normalize();
        direction.setY(0);
        final double ox = -direction.getZ();
        final double oy = 0.0;
        final double oz = direction.getX();
        Vector orth = new Vector(ox, oy, oz);
        orth = orth.normalize();
        orth = getDegreeRoundedVector(orth, 0.25);
        final Block sblock = BlockSource.getEarthSourceBlock(player, this.selectRange, ClickType.SHIFT_DOWN);
        if (sblock == null) {
            this.location = this.getTargetEarthBlock(this.selectRange).getLocation();
        }
        else {
            this.location = sblock.getLocation();
        }
        final World world = this.location.getWorld();
        boolean shouldAddCooldown = false;
        for (int i = 0; i < this.width; ++i) {
            final double adjustedI = i - this.width / 2.0;
            Block block = world.getBlockAt(this.location.clone().add(orth.clone().multiply(adjustedI)));
            if (this.isTransparent(block)) {
                for (int j = 1; j < this.height; ++j) {
                    block = block.getRelative(BlockFace.DOWN);
                    if (this.isEarthbendable(block)) {
                        shouldAddCooldown = true;
                        new RaiseEarth(player, block.getLocation(), this.height);
                    }
                    else if (!this.isTransparent(block)) {
                        break;
                    }
                }
            }
            else if (this.isEarthbendable(block.getRelative(BlockFace.UP))) {
                for (int j = 1; j < this.height; ++j) {
                    block = block.getRelative(BlockFace.UP);
                    if (this.isTransparent(block)) {
                        shouldAddCooldown = true;
                        new RaiseEarth(player, block.getRelative(BlockFace.DOWN).getLocation(), this.height);
                    }
                    else if (!this.isEarthbendable(block)) {
                        break;
                    }
                }
            }
            else if (this.isEarthbendable(block)) {
                shouldAddCooldown = true;
                new RaiseEarth(player, block.getLocation(), this.height);
            }
        }
        if (shouldAddCooldown) {
            this.bPlayer.addCooldown("RaiseEarthWall", this.cooldown);
        }
    }
    
    private static Vector getDegreeRoundedVector(Vector vec, final double degreeIncrement) {
        if (vec == null) {
            return null;
        }
        vec = vec.normalize();
        final double[] dims = { vec.getX(), vec.getY(), vec.getZ() };
        for (int i = 0; i < dims.length; ++i) {
            final double dim = dims[i];
            final int sign = (dim >= 0.0) ? 1 : -1;
            final int dimDivIncr = (int)(dim / degreeIncrement);
            final double lowerBound = dimDivIncr * degreeIncrement;
            final double upperBound = (dimDivIncr + 1 * sign) * degreeIncrement;
            if (Math.abs(dim - lowerBound) < Math.abs(dim - upperBound)) {
                dims[i] = lowerBound;
            }
            else {
                dims[i] = upperBound;
            }
        }
        return new Vector(dims[0], dims[1], dims[2]);
    }
    
    @Override
    public String getName() {
        return "RaiseEarth";
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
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
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public int getRange() {
        return this.selectRange;
    }
    
    public void setRange(final int range) {
        this.selectRange = range;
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
    
    public int getSelectRange() {
        return this.selectRange;
    }
    
    public void setSelectRange(final int selectRange) {
        this.selectRange = selectRange;
    }
}
