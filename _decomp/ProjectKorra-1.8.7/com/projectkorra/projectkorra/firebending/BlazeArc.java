// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.util.Vector;
import org.bukkit.material.MaterialData;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Map;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.FireAbility;

public class BlazeArc extends FireAbility
{
    private static final long DISSIPATE_REMOVE_TIME = 400L;
    private static final Set<Material> MATERIALS;
    private static final Map<Block, Player> IGNITED_BLOCKS;
    private static final Map<Block, Long> IGNITED_TIMES;
    private static final Map<Location, MaterialData> REPLACED_BLOCKS;
    private long time;
    private long interval;
    private double range;
    private double speed;
    private Location origin;
    private Location location;
    private Vector direction;
    
    public BlazeArc(final Player player, final Location location, final Vector direction, final double range) {
        super(player);
        this.range = this.getDayFactor(range);
        this.speed = (double)CoreAbility.getConfig().getLong("Abilities.Fire.Blaze.Speed");
        this.interval = (long)(1000.0 / this.speed);
        this.origin = location.clone();
        this.location = this.origin.clone();
        (this.direction = direction.clone()).setY(0);
        this.direction = this.direction.clone().normalize();
        this.location = this.location.clone().add(this.direction);
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public static void dissipateAll() {
        for (final Block block : BlazeArc.IGNITED_TIMES.keySet()) {
            if (block.getType() != Material.FIRE) {
                removeBlock(block);
            }
            else {
                final long time = BlazeArc.IGNITED_TIMES.get(block);
                if (System.currentTimeMillis() <= time + 400L) {
                    continue;
                }
                block.setType(Material.AIR);
                removeBlock(block);
            }
        }
    }
    
    public static void handleDissipation() {
        for (final Block block : BlazeArc.IGNITED_BLOCKS.keySet()) {
            if (block.getType() != Material.FIRE) {
                BlazeArc.IGNITED_BLOCKS.remove(block);
            }
        }
    }
    
    public static boolean isIgnitable(final Player player, final Block block) {
        if (block.getType() == Material.FIRE) {
            return true;
        }
        if (BlazeArc.MATERIALS.contains(block.getType())) {
            return true;
        }
        if (!block.getType().isAir()) {
            return false;
        }
        final Block belowBlock = block.getRelative(BlockFace.DOWN);
        return FireAbility.isIgnitable(belowBlock);
    }
    
    public static void removeAllCleanup() {
        for (final Block block : BlazeArc.IGNITED_BLOCKS.keySet()) {
            removeBlock(block);
        }
    }
    
    public static void removeAroundPoint(final Location location, final double radius) {
        for (final BlazeArc stream : CoreAbility.getAbilities(BlazeArc.class)) {
            if (stream.location.getWorld().equals(location.getWorld()) && stream.location.distanceSquared(location) <= radius * radius) {
                stream.remove();
            }
        }
    }
    
    public static void removeBlock(final Block block) {
        BlazeArc.IGNITED_BLOCKS.remove(block);
        BlazeArc.IGNITED_TIMES.remove(block);
        if (BlazeArc.REPLACED_BLOCKS.containsKey(block.getLocation())) {
            block.setType(BlazeArc.REPLACED_BLOCKS.get(block.getLocation()).getItemType());
            BlazeArc.REPLACED_BLOCKS.remove(block.getLocation());
        }
    }
    
    public static long getDissipateRemoveTime() {
        return 400L;
    }
    
    public static Set<Material> getOverwritableMaterials() {
        return BlazeArc.MATERIALS;
    }
    
    public static Map<Block, Player> getIgnitedBlocks() {
        return BlazeArc.IGNITED_BLOCKS;
    }
    
    public static Map<Block, Long> getIgnitedTimes() {
        return BlazeArc.IGNITED_TIMES;
    }
    
    public static Map<Location, MaterialData> getReplacedBlocks() {
        return BlazeArc.REPLACED_BLOCKS;
    }
    
    private void ignite(final Block block) {
        if (block.getType() != Material.FIRE && block.getType() != Material.AIR) {
            if (canFireGrief()) {
                if (ElementalAbility.isPlant(block) || ElementalAbility.isSnow(block)) {
                    new PlantRegrowth(this.player, block);
                }
            }
            else if (block.getType() != Material.FIRE) {
                BlazeArc.REPLACED_BLOCKS.put(block.getLocation(), block.getState().getData());
            }
        }
        if (!GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation())) {
            block.setType(Material.FIRE);
        }
        BlazeArc.IGNITED_BLOCKS.put(block, this.player);
        BlazeArc.IGNITED_TIMES.put(block, System.currentTimeMillis());
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time >= this.interval) {
            this.location = this.location.clone().add(this.direction);
            this.time = System.currentTimeMillis();
            final Block block = this.location.getBlock();
            if (block.getType() == Material.FIRE) {
                return;
            }
            if (this.location.distanceSquared(this.origin) > this.range * this.range) {
                this.remove();
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
                return;
            }
            if (isIgnitable(this.player, block)) {
                this.ignite(block);
            }
            else if (isIgnitable(this.player, block.getRelative(BlockFace.DOWN))) {
                this.ignite(block.getRelative(BlockFace.DOWN));
                this.location = block.getRelative(BlockFace.DOWN).getLocation();
            }
            else {
                if (!isIgnitable(this.player, block.getRelative(BlockFace.UP))) {
                    this.remove();
                    return;
                }
                this.ignite(block.getRelative(BlockFace.UP));
                this.location = block.getRelative(BlockFace.UP).getLocation();
            }
        }
    }
    
    @Override
    public String getName() {
        return "Blaze";
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        return this.origin;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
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
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public Vector getDirection() {
        return this.direction;
    }
    
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    static {
        MATERIALS = new HashSet<Material>(Arrays.asList(Material.OAK_SAPLING, Material.SPRUCE_SAPLING, Material.BIRCH_SAPLING, Material.JUNGLE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING, Material.GRASS, Material.DEAD_BUSH, Material.SUNFLOWER, Material.POPPY, Material.BROWN_MUSHROOM, Material.RED_MUSHROOM, Material.FIRE, Material.SNOW, Material.TORCH));
        IGNITED_BLOCKS = new ConcurrentHashMap<Block, Player>();
        IGNITED_TIMES = new ConcurrentHashMap<Block, Long>();
        REPLACED_BLOCKS = new ConcurrentHashMap<Location, MaterialData>();
    }
}
