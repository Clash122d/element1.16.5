// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import com.earth2me.essentials.Essentials;
import java.util.EnumSet;
import net.ess3.api.TranslatableException;
import org.bukkit.GameMode;
import net.ess3.api.IUser;
import net.ess3.provider.WorldInfoProvider;
import org.bukkit.World;
import com.earth2me.essentials.IEssentials;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import java.util.Collection;
import org.bukkit.Material;
import java.util.Set;

public final class LocationUtil
{
    public static final int RADIUS = 3;
    public static final Vector3D[] VOLUME;
    private static final Set<Material> WATER_TYPES;
    private static final Set<Material> DAMAGING_TYPES;
    private static final Set<Material> LAVA_TYPES;
    private static final Material PORTAL;
    private static final Material LIGHT;
    private static final Material PATH;
    private static final Material FARMLAND;
    private static final Set<Material> HOLLOW_MATERIALS;
    private static final Set<Material> TRANSPARENT_MATERIALS;
    
    private LocationUtil() {
    }
    
    public static void setIsWaterSafe(final boolean isWaterSafe) {
        if (isWaterSafe) {
            LocationUtil.HOLLOW_MATERIALS.addAll(LocationUtil.WATER_TYPES);
        }
        else {
            LocationUtil.HOLLOW_MATERIALS.removeAll(LocationUtil.WATER_TYPES);
        }
    }
    
    public static ItemStack convertBlockToItem(final Block block) {
        return new ItemStack(block.getType(), 1);
    }
    
    public static Location getTarget(final LivingEntity entity) throws Exception {
        return getTarget(entity, 300);
    }
    
    public static Location getTarget(final LivingEntity entity, final int maxDistance) throws Exception {
        Block block = null;
        try {
            block = entity.getTargetBlock((Set)LocationUtil.TRANSPARENT_MATERIALS, maxDistance);
        }
        catch (final NoSuchMethodError noSuchMethodError) {}
        if (block == null) {
            throw new Exception("Not targeting a block");
        }
        return block.getLocation();
    }
    
    public static boolean isBlockAboveAir(final IEssentials ess, final World world, final int x, final int y, final int z) {
        return y > ess.provider(WorldInfoProvider.class).getMaxHeight(world) || LocationUtil.HOLLOW_MATERIALS.contains(world.getBlockAt(x, y - 1, z).getType());
    }
    
    public static boolean isBlockOutsideWorldBorder(final World world, final int x, final int z) {
        final Location center = world.getWorldBorder().getCenter();
        final int radius = (int)world.getWorldBorder().getSize() / 2;
        final int x2 = center.getBlockX() - radius;
        final int x3 = center.getBlockX() + radius;
        final int z2 = center.getBlockZ() - radius;
        final int z3 = center.getBlockZ() + radius;
        return x < x2 || x > x3 || z < z2 || z > z3;
    }
    
    public static int getXInsideWorldBorder(final World world, final int x) {
        final Location center = world.getWorldBorder().getCenter();
        final int radius = (int)world.getWorldBorder().getSize() / 2;
        final int x2 = center.getBlockX() - radius;
        final int x3 = center.getBlockX() + radius;
        if (x < x2) {
            return x2;
        }
        if (x > x3) {
            return x3;
        }
        return x;
    }
    
    public static int getZInsideWorldBorder(final World world, final int z) {
        final Location center = world.getWorldBorder().getCenter();
        final int radius = (int)world.getWorldBorder().getSize() / 2;
        final int z2 = center.getBlockZ() - radius;
        final int z3 = center.getBlockZ() + radius;
        if (z < z2) {
            return z2;
        }
        if (z > z3) {
            return z3;
        }
        return z;
    }
    
    public static boolean isBlockUnsafeForUser(final IEssentials ess, final IUser user, final World world, final int x, final int y, final int z) {
        return (!user.getBase().isOnline() || !world.equals((Object)user.getBase().getWorld()) || (user.getBase().getGameMode() != GameMode.CREATIVE && user.getBase().getGameMode() != GameMode.SPECTATOR && !user.isGodModeEnabled()) || !user.getBase().getAllowFlight()) && (isBlockDamaging(world, x, y, z) || isBlockAboveAir(ess, world, x, y, z) || isBlockOutsideWorldBorder(world, x, z));
    }
    
    public static boolean isBlockUnsafe(final IEssentials ess, final World world, final int x, final int y, final int z) {
        return isBlockDamaging(world, x, y, z) || isBlockAboveAir(ess, world, x, y, z);
    }
    
    public static boolean isBlockDamaging(final World world, final int x, final int y, final int z) {
        final Material block = world.getBlockAt(x, y, z).getType();
        final Material below = world.getBlockAt(x, y - 1, z).getType();
        final Material above = world.getBlockAt(x, y + 1, z).getType();
        return LocationUtil.DAMAGING_TYPES.contains(below) || LocationUtil.LAVA_TYPES.contains(below) || MaterialUtil.isBed(below) || block == LocationUtil.PORTAL || !LocationUtil.HOLLOW_MATERIALS.contains(block) || !LocationUtil.HOLLOW_MATERIALS.contains(above);
    }
    
    public static Location getRoundedDestination(final Location loc) {
        final World world = loc.getWorld();
        final int x = loc.getBlockX();
        final int y = (int)Math.round(loc.getY());
        final int z = loc.getBlockZ();
        return new Location(world, x + 0.5, (double)y, z + 0.5, loc.getYaw(), loc.getPitch());
    }
    
    @Deprecated
    public static Location getSafeDestination(final IUser user, final Location loc) throws Exception {
        return getSafeDestination(null, user, loc);
    }
    
    public static Location getSafeDestination(final IEssentials ess, final IUser user, final Location loc) throws Exception {
        if (!user.getBase().isOnline() || (ess != null && ess.getSettings().isAlwaysTeleportSafety()) || (user.getBase().getGameMode() != GameMode.CREATIVE && user.getBase().getGameMode() != GameMode.SPECTATOR && !user.isGodModeEnabled())) {
            return getSafeDestination(ess, loc);
        }
        if (shouldFly(ess, loc) && user.getBase().getAllowFlight()) {
            user.getBase().setFlying(true);
        }
        if (ess == null || ess.getSettings().isTeleportToCenterLocation()) {
            return getRoundedDestination(loc);
        }
        return loc;
    }
    
    public static Location getSafeDestination(final IEssentials ess, final Location loc) throws Exception {
        if (loc == null || loc.getWorld() == null) {
            throw new TranslatableException("destinationNotSet", new Object[0]);
        }
        final WorldInfoProvider worldInfoProvider = ess.provider(WorldInfoProvider.class);
        final World world = loc.getWorld();
        final int worldMinY = worldInfoProvider.getMinHeight(world);
        final int worldLogicalY = worldInfoProvider.getLogicalHeight(world);
        final int worldMaxY = (loc.getBlockY() < worldLogicalY) ? worldLogicalY : worldInfoProvider.getMaxHeight(world);
        int x = loc.getBlockX();
        int y = (int)Math.round(loc.getY());
        int z = loc.getBlockZ();
        if (isBlockOutsideWorldBorder(world, x, z)) {
            x = getXInsideWorldBorder(world, x);
            z = getZInsideWorldBorder(world, z);
        }
        final int origX = x;
        final int origY = y;
        final int origZ = z;
        while (isBlockAboveAir(ess, world, x, y, z)) {
            if (--y < 0) {
                y = origY;
                break;
            }
        }
        if (isBlockUnsafe(ess, world, x, y, z)) {
            x = ((Math.round(loc.getX()) == origX) ? (x - 1) : (x + 1));
            z = ((Math.round(loc.getZ()) == origZ) ? (z - 1) : (z + 1));
        }
        for (int i = 0; isBlockUnsafe(ess, world, x, y, z); x = origX + LocationUtil.VOLUME[i].x, y = NumberUtil.constrainToRange(origY + LocationUtil.VOLUME[i].y, worldMinY, worldMaxY), z = origZ + LocationUtil.VOLUME[i].z) {
            if (++i >= LocationUtil.VOLUME.length) {
                x = origX;
                y = NumberUtil.constrainToRange(origY + 3, worldMinY, worldMaxY);
                z = origZ;
                break;
            }
        }
        while (isBlockUnsafe(ess, world, x, y, z)) {
            if (++y >= worldMaxY) {
                ++x;
                break;
            }
        }
        while (isBlockUnsafe(ess, world, x, y, z)) {
            if (--y <= worldMinY + 1) {
                ++x;
                y = Math.min(world.getHighestBlockYAt(x, z) + 1, worldMaxY);
                if (x - 48 > loc.getBlockX()) {
                    throw new TranslatableException("holeInFloor", new Object[0]);
                }
                continue;
            }
        }
        return new Location(world, x + 0.5, (double)y, z + 0.5, loc.getYaw(), loc.getPitch());
    }
    
    public static boolean shouldFly(final IEssentials ess, final Location loc) {
        final WorldInfoProvider worldInfoProvider = ess.provider(WorldInfoProvider.class);
        final World world = loc.getWorld();
        final int x = loc.getBlockX();
        int y = (int)Math.round(loc.getY());
        final int z = loc.getBlockZ();
        int count = 0;
        while (isBlockUnsafe(ess, world, x, y, z) && y >= worldInfoProvider.getMinHeight(world)) {
            --y;
            if (++count > 2) {
                return true;
            }
        }
        return y < worldInfoProvider.getMinHeight(world);
    }
    
    static {
        WATER_TYPES = EnumUtil.getAllMatching(Material.class, "FLOWING_WATER", "WATER");
        DAMAGING_TYPES = EnumUtil.getAllMatching(Material.class, "CACTUS", "CAMPFIRE", "FIRE", "MAGMA_BLOCK", "SOUL_CAMPFIRE", "SOUL_FIRE", "SWEET_BERRY_BUSH", "WITHER_ROSE");
        LAVA_TYPES = EnumUtil.getAllMatching(Material.class, "FLOWING_LAVA", "LAVA", "STATIONARY_LAVA");
        PORTAL = EnumUtil.getMaterial("NETHER_PORTAL", "PORTAL");
        LIGHT = EnumUtil.getMaterial("LIGHT");
        PATH = EnumUtil.getMaterial("GRASS_PATH");
        FARMLAND = EnumUtil.getMaterial("FARMLAND");
        HOLLOW_MATERIALS = EnumSet.noneOf(Material.class);
        TRANSPARENT_MATERIALS = EnumSet.noneOf(Material.class);
        if (!Essentials.TESTING) {
            for (final Material mat : Material.values()) {
                if (mat.isTransparent()) {
                    LocationUtil.HOLLOW_MATERIALS.add(mat);
                }
            }
        }
        LocationUtil.TRANSPARENT_MATERIALS.addAll(LocationUtil.HOLLOW_MATERIALS);
        LocationUtil.TRANSPARENT_MATERIALS.addAll(LocationUtil.WATER_TYPES);
        LocationUtil.HOLLOW_MATERIALS.remove(Material.BARRIER);
        LocationUtil.HOLLOW_MATERIALS.remove(LocationUtil.PATH);
        LocationUtil.HOLLOW_MATERIALS.remove(LocationUtil.FARMLAND);
        if (LocationUtil.LIGHT != null) {
            LocationUtil.HOLLOW_MATERIALS.add(LocationUtil.LIGHT);
        }
        final List<Vector3D> pos = new ArrayList<Vector3D>();
        for (int x = -3; x <= 3; ++x) {
            for (int y = -3; y <= 3; ++y) {
                for (int z = -3; z <= 3; ++z) {
                    pos.add(new Vector3D(x, y, z));
                }
            }
        }
        pos.sort(Comparator.comparingInt(a -> a.x * a.x + a.y * a.y + a.z * a.z));
        VOLUME = pos.toArray(new Vector3D[0]);
    }
    
    public static class Vector3D
    {
        public final int x;
        public final int y;
        public final int z;
        
        Vector3D(final int x, final int y, final int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }
}
