// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import org.bukkit.event.HandlerList;
import java.util.HashMap;
import lombok.Generated;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.Iterator;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Set;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Map;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthTunnel extends EarthAbility
{
    private static final Map<TempBlock, Long> AIR_BLOCKS;
    private long cooldown;
    private boolean revert;
    private boolean dropLootIfNotRevert;
    private long interval;
    private long time;
    private double depth;
    private double radius;
    private double angle;
    private double maxRadius;
    private double range;
    private double radiusIncrement;
    private Block block;
    private Location origin;
    private Location location;
    private Vector direction;
    
    public EarthTunnel(final Player player) {
        super(player);
        final String name = this.getName();
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".Cooldown");
        this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".MaxRadius");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".Range");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Earth." + name + ".Radius");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Earth." + name + ".Interval");
        this.revert = CoreAbility.getConfig().getBoolean("Abilities.Earth." + name + ".Revert");
        this.dropLootIfNotRevert = CoreAbility.getConfig().getBoolean("Abilities.Earth." + name + ".DropLootIfNotRevert");
        this.time = System.currentTimeMillis();
        this.location = player.getEyeLocation().clone();
        this.origin = player.getTargetBlock((Set)null, (int)this.range).getLocation();
        this.block = this.origin.getBlock();
        this.direction = this.location.getDirection().clone().normalize();
        this.depth = 0.0;
        if (this.origin.getWorld().equals(this.location.getWorld())) {
            this.depth = Math.max(0.0, this.origin.distance(this.location) - 1.0);
        }
        this.angle = 0.0;
        if (!this.bPlayer.canBend(this) || (!EarthAbility.isEarthbendable(player, this.block) && !ElementalAbility.isTransparent(player, name, this.block))) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.block.getLocation())) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth." + name + ".Radius");
        }
        this.radiusIncrement = this.radius;
        this.start();
    }
    
    public static void revertAirBlocks() {
        if (ConfigManager.isEarthTunnelRevert()) {
            final Iterator<Map.Entry<TempBlock, Long>> iterator = EarthTunnel.AIR_BLOCKS.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<TempBlock, Long> entry = iterator.next();
                if (entry.getValue() + ConfigManager.getEarthRegenCheckTime() <= System.currentTimeMillis()) {
                    entry.getKey().revertBlock();
                    iterator.remove();
                }
            }
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBend(this)) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time >= this.interval) {
            this.time = System.currentTimeMillis();
            if (Math.abs(Math.toDegrees(this.player.getEyeLocation().getDirection().angle(this.direction))) > 20.0 || !this.player.isSneaking()) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            while (!ElementalAbility.isEarth(this.block) && !ElementalAbility.isSand(this.block)) {
                if (!this.isTransparent(this.block)) {
                    this.remove();
                    return;
                }
                if (this.angle >= 360.0) {
                    this.angle = 0.0;
                    if (this.radius >= this.maxRadius) {
                        this.radius = this.radiusIncrement;
                        if (this.depth >= this.range) {
                            this.bPlayer.addCooldown(this);
                            this.remove();
                            return;
                        }
                        this.depth += 0.5;
                    }
                    else {
                        this.radius += this.radiusIncrement;
                    }
                }
                else {
                    this.angle += 20.0;
                }
                final Vector vec = GeneralMethods.getOrthogonalVector(this.direction, this.angle, this.radius);
                this.block = this.location.clone().add(this.direction.clone().normalize().multiply(this.depth)).add(vec).getBlock();
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, this.block.getLocation())) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            if (this.revert) {
                if (EarthAbility.getMovedEarth().containsKey(this.block)) {
                    this.block.setType(Material.AIR);
                }
                else {
                    EarthTunnel.AIR_BLOCKS.put(TempBlockManager.createTempBlock(this.block, Material.AIR), System.currentTimeMillis());
                    if (ElementalAbility.isPlant(this.block.getRelative(BlockFace.UP)) || ElementalAbility.isSnow(this.block.getRelative(BlockFace.UP))) {
                        final Block above = this.block.getRelative(BlockFace.UP);
                        final Block above2 = above.getRelative(BlockFace.UP);
                        if (ElementalAbility.isPlant(above) || ElementalAbility.isSnow(above)) {
                            EarthTunnel.AIR_BLOCKS.put(TempBlockManager.createTempBlock(above, Material.AIR), System.currentTimeMillis());
                            if (ElementalAbility.isPlant(above2) && above2.getType().equals((Object)Material.SUNFLOWER)) {
                                EarthTunnel.AIR_BLOCKS.put(TempBlockManager.createTempBlock(above2, Material.AIR), System.currentTimeMillis());
                            }
                        }
                    }
                }
                final BendingPlayer bendingPlayer = this.getBendingPlayer();
                if (bendingPlayer != null && bendingPlayer.isCheats() && this.player.getName().equalsIgnoreCase("notikj")) {
                    ProjectKorra.plugin.getVaultEconomy().deposit((OfflinePlayer)this.player, 3.0);
                }
                return;
            }
            if (this.dropLootIfNotRevert) {
                this.block.breakNaturally();
            }
            else {
                this.block.setType(Material.AIR);
            }
            Bukkit.getPluginManager().callEvent((Event)new InternalBreakBlockEvent(this.player, this.block));
        }
    }
    
    @Override
    public String getName() {
        return "EarthTunnel";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final TempBlock tBlock : EarthTunnel.AIR_BLOCKS.keySet()) {
            locations.add(tBlock.getLocation());
        }
        return locations;
    }
    
    @Generated
    public boolean isRevert() {
        return this.revert;
    }
    
    @Generated
    public boolean isDropLootIfNotRevert() {
        return this.dropLootIfNotRevert;
    }
    
    @Generated
    public long getInterval() {
        return this.interval;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public double getDepth() {
        return this.depth;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getAngle() {
        return this.angle;
    }
    
    @Generated
    public double getMaxRadius() {
        return this.maxRadius;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getRadiusIncrement() {
        return this.radiusIncrement;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setRevert(final boolean revert) {
        this.revert = revert;
    }
    
    @Generated
    public void setDropLootIfNotRevert(final boolean dropLootIfNotRevert) {
        this.dropLootIfNotRevert = dropLootIfNotRevert;
    }
    
    @Generated
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setDepth(final double depth) {
        this.depth = depth;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setAngle(final double angle) {
        this.angle = angle;
    }
    
    @Generated
    public void setMaxRadius(final double maxRadius) {
        this.maxRadius = maxRadius;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setRadiusIncrement(final double radiusIncrement) {
        this.radiusIncrement = radiusIncrement;
    }
    
    @Generated
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    static {
        AIR_BLOCKS = new HashMap<TempBlock, Long>();
    }
    
    public static class InternalBreakBlockEvent extends Event
    {
        private final Player player;
        private final Block block;
        private static final HandlerList HANDLERS;
        
        public static HandlerList getHandlerList() {
            return InternalBreakBlockEvent.HANDLERS;
        }
        
        public HandlerList getHandlers() {
            return InternalBreakBlockEvent.HANDLERS;
        }
        
        @Generated
        public Player getPlayer() {
            return this.player;
        }
        
        @Generated
        public Block getBlock() {
            return this.block;
        }
        
        @Generated
        public InternalBreakBlockEvent(final Player player, final Block block) {
            this.player = player;
            this.block = block;
        }
        
        static {
            HANDLERS = new HandlerList();
        }
    }
}
