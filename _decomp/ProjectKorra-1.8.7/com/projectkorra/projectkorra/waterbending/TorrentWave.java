// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.List;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import org.bukkit.util.Vector;
import java.util.Iterator;
import java.util.Random;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.Block;
import java.util.Collection;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class TorrentWave extends WaterAbility
{
    private long time;
    private long interval;
    private long cooldown;
    private double radius;
    private double maxRadius;
    private double knockback;
    private double maxHeight;
    private double growSpeed;
    private Location origin;
    private ArrayList<TempBlock> blocks;
    private ArrayList<Entity> affectedEntities;
    private Map<Integer, ConcurrentHashMap<Integer, Double>> heights;
    
    public TorrentWave(final Player player, final double radius) {
        this(player, player.getEyeLocation(), radius);
    }
    
    public TorrentWave(final Player player, final Location location, final double radius) {
        super(player);
        if (this.bPlayer.isOnCooldown("TorrentWave")) {
            return;
        }
        this.radius = radius;
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water.Torrent.Wave.Interval");
        this.maxHeight = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Wave.Height");
        this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Wave.Radius");
        this.knockback = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Wave.Knockback");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.Torrent.Wave.Cooldown");
        this.growSpeed = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Wave.GrowSpeed");
        this.origin = location.clone();
        this.time = System.currentTimeMillis();
        this.heights = new ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Double>>();
        this.blocks = new ArrayList<TempBlock>();
        this.affectedEntities = new ArrayList<Entity>();
        this.knockback = this.getNightFactor(this.knockback);
        this.maxRadius = this.getNightFactor(this.maxRadius);
        this.initializeHeightsMap();
        this.start();
        this.bPlayer.addCooldown("TorrentWave", this.cooldown);
    }
    
    private void initializeHeightsMap() {
        for (int i = -1; i <= this.maxHeight; ++i) {
            final ConcurrentHashMap<Integer, Double> angles = new ConcurrentHashMap<Integer, Double>();
            final double dtheta = Math.toDegrees(1.0 / (this.maxRadius + 2.0));
            int j = 0;
            for (double theta = 0.0; theta < 360.0; theta += dtheta) {
                angles.put(j, theta);
                ++j;
            }
            this.heights.put(i, angles);
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.interval) {
            if (this.radius >= this.maxRadius) {
                this.remove();
                this.returnWater();
                return;
            }
            this.radius += this.growSpeed;
            this.formBurst();
            this.time = System.currentTimeMillis();
        }
    }
    
    private void formBurst() {
        for (final TempBlock tempBlock : this.blocks) {
            tempBlock.revertBlock();
        }
        this.blocks.clear();
        this.affectedEntities.clear();
        final ArrayList<Entity> indexList = new ArrayList<Entity>();
        indexList.addAll(GeneralMethods.getEntitiesAroundPoint(this.origin, this.radius + 2.0));
        final ArrayList<Block> torrentBlocks = new ArrayList<Block>();
        indexList.remove(this.player);
        for (final int id : this.heights.keySet()) {
            final ConcurrentHashMap<Integer, Double> angles = this.heights.get(id);
            for (final int index : angles.keySet()) {
                final double angle = angles.get(index);
                final double theta = Math.toRadians(angle);
                final double dx = Math.cos(theta) * this.radius;
                final double dy = id;
                final double dz = Math.sin(theta) * this.radius;
                final Location location = this.origin.clone().add(dx, dy, dz);
                final Block block = location.getBlock();
                if (torrentBlocks.contains(block)) {
                    continue;
                }
                if (ElementalAbility.isTransparent(this.player, block)) {
                    final TempBlock tempBlock2 = GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 100);
                    this.blocks.add(tempBlock2);
                    torrentBlocks.add(block);
                    for (final Entity entity : indexList) {
                        if (!this.affectedEntities.contains(entity) && entity.getLocation().distanceSquared(location) <= 4.0) {
                            this.affectedEntities.add(entity);
                            this.affect(entity);
                        }
                    }
                    final Random random = new Random();
                    for (final Block sound : torrentBlocks) {
                        if (random.nextInt(50) == 0) {
                            WaterAbility.playWaterbendingSound(sound.getLocation());
                        }
                    }
                }
                else {
                    angles.remove(index);
                }
            }
            if (angles.isEmpty()) {
                this.heights.remove(id);
            }
        }
        if (this.heights.isEmpty()) {
            this.remove();
        }
    }
    
    private void affect(final Entity entity) {
        final Vector direction = GeneralMethods.getDirection(this.origin, entity.getLocation());
        direction.setY(0);
        direction.normalize();
        entity.setVelocity(entity.getVelocity().clone().add(direction.multiply(this.knockback)));
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final TempBlock block : this.blocks) {
            block.revertBlock();
        }
    }
    
    private void returnWater() {
        final Location location = new Location(this.origin.getWorld(), this.origin.getX() + this.radius, this.origin.getY(), this.origin.getZ());
        if (!location.getWorld().equals(this.player.getWorld())) {
            return;
        }
        final double radiusOffsetSquared = (this.maxRadius + 5.0) * (this.maxRadius + 5.0);
        if (location.distanceSquared(this.player.getLocation()) > radiusOffsetSquared) {
            return;
        }
        new WaterReturn(this.player, location.getBlock());
    }
    
    @Override
    public String getName() {
        return "Torrent";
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
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final TempBlock tblock : this.blocks) {
            locations.add(tblock.getLocation());
        }
        return locations;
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
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    public double getMaxRadius() {
        return this.maxRadius;
    }
    
    public void setMaxRadius(final double maxRadius) {
        this.maxRadius = maxRadius;
    }
    
    public double getKnockback() {
        return this.knockback;
    }
    
    public void setKnockback(final double knockback) {
        this.knockback = knockback;
    }
    
    public double getMaxHeight() {
        return this.maxHeight;
    }
    
    public void setMaxHeight(final double maxHeight) {
        this.maxHeight = maxHeight;
    }
    
    public double getGrowSpeed() {
        return this.growSpeed;
    }
    
    public void setGrowSpeed(final double growSpeed) {
        this.growSpeed = growSpeed;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public ArrayList<TempBlock> getBlocks() {
        return this.blocks;
    }
    
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public Map<Integer, ConcurrentHashMap<Integer, Double>> getHeights() {
        return this.heights;
    }
}
