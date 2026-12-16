// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.World;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.Set;

public class BorderData
{
    private double x;
    private double z;
    private int radiusX;
    private int radiusZ;
    private Boolean shapeRound;
    private boolean wrapping;
    private double maxX;
    private double minX;
    private double maxZ;
    private double minZ;
    private double radiusXSquared;
    private double radiusZSquared;
    private double DefiniteRectangleX;
    private double DefiniteRectangleZ;
    private double radiusSquaredQuotient;
    public static final Set<Material> safeOpenBlocks;
    public static final Set<Material> painfulBlocks;
    private static final int limBot = 0;
    
    public BorderData(final double x, final double z, final int radiusX, final int radiusZ, final Boolean shapeRound, final boolean wrap) {
        this.x = 0.0;
        this.z = 0.0;
        this.radiusX = 0;
        this.radiusZ = 0;
        this.shapeRound = null;
        this.wrapping = false;
        this.setData(x, z, radiusX, radiusZ, shapeRound, wrap);
    }
    
    public BorderData(final double x, final double z, final int radiusX, final int radiusZ) {
        this.x = 0.0;
        this.z = 0.0;
        this.radiusX = 0;
        this.radiusZ = 0;
        this.shapeRound = null;
        this.wrapping = false;
        this.setData(x, z, radiusX, radiusZ, null);
    }
    
    public BorderData(final double x, final double z, final int radiusX, final int radiusZ, final Boolean shapeRound) {
        this.x = 0.0;
        this.z = 0.0;
        this.radiusX = 0;
        this.radiusZ = 0;
        this.shapeRound = null;
        this.wrapping = false;
        this.setData(x, z, radiusX, radiusZ, shapeRound);
    }
    
    public BorderData(final double x, final double z, final int radius) {
        this.x = 0.0;
        this.z = 0.0;
        this.radiusX = 0;
        this.radiusZ = 0;
        this.shapeRound = null;
        this.wrapping = false;
        this.setData(x, z, radius, null);
    }
    
    public BorderData(final double x, final double z, final int radius, final Boolean shapeRound) {
        this.x = 0.0;
        this.z = 0.0;
        this.radiusX = 0;
        this.radiusZ = 0;
        this.shapeRound = null;
        this.wrapping = false;
        this.setData(x, z, radius, shapeRound);
    }
    
    public final void setData(final double x, final double z, final int radiusX, final int radiusZ, final Boolean shapeRound, final boolean wrap) {
        this.x = x;
        this.z = z;
        this.shapeRound = shapeRound;
        this.wrapping = wrap;
        this.setRadiusX(radiusX);
        this.setRadiusZ(radiusZ);
    }
    
    public final void setData(final double x, final double z, final int radiusX, final int radiusZ, final Boolean shapeRound) {
        this.setData(x, z, radiusX, radiusZ, shapeRound, false);
    }
    
    public final void setData(final double x, final double z, final int radius, final Boolean shapeRound) {
        this.setData(x, z, radius, radius, shapeRound, false);
    }
    
    public BorderData copy() {
        return new BorderData(this.x, this.z, this.radiusX, this.radiusZ, this.shapeRound, this.wrapping);
    }
    
    public double getX() {
        return this.x;
    }
    
    public void setX(final double x) {
        this.x = x;
        this.maxX = x + this.radiusX;
        this.minX = x - this.radiusX;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public void setZ(final double z) {
        this.z = z;
        this.maxZ = z + this.radiusZ;
        this.minZ = z - this.radiusZ;
    }
    
    public int getRadiusX() {
        return this.radiusX;
    }
    
    public int getRadiusZ() {
        return this.radiusZ;
    }
    
    public void setRadiusX(final int radiusX) {
        this.radiusX = radiusX;
        this.maxX = this.x + radiusX;
        this.minX = this.x - radiusX;
        this.radiusXSquared = radiusX * (double)radiusX;
        this.radiusSquaredQuotient = this.radiusXSquared / this.radiusZSquared;
        this.DefiniteRectangleX = Math.sqrt(0.5 * this.radiusXSquared);
    }
    
    public void setRadiusZ(final int radiusZ) {
        this.radiusZ = radiusZ;
        this.maxZ = this.z + radiusZ;
        this.minZ = this.z - radiusZ;
        this.radiusZSquared = radiusZ * (double)radiusZ;
        this.radiusSquaredQuotient = this.radiusXSquared / this.radiusZSquared;
        this.DefiniteRectangleZ = Math.sqrt(0.5 * this.radiusZSquared);
    }
    
    @Deprecated
    public int getRadius() {
        return (this.radiusX + this.radiusZ) / 2;
    }
    
    public void setRadius(final int radius) {
        this.setRadiusX(radius);
        this.setRadiusZ(radius);
    }
    
    public Boolean getShape() {
        return this.shapeRound;
    }
    
    public void setShape(final Boolean shapeRound) {
        this.shapeRound = shapeRound;
    }
    
    public boolean getWrapping() {
        return this.wrapping;
    }
    
    public void setWrapping(final boolean wrap) {
        this.wrapping = wrap;
    }
    
    @Override
    public String toString() {
        return "radius " + String.valueOf((this.radiusX == this.radiusZ) ? Integer.valueOf(this.radiusX) : (this.radiusX + "x" + this.radiusZ)) + " at X: " + Config.coord.format(this.x) + " Z: " + Config.coord.format(this.z) + ((this.shapeRound != null) ? /* invokedynamic(!) */ProcyonInvokeDynamicHelper_3.invoke(Config.ShapeName((boolean)this.shapeRound)) : "") + (this.wrapping ? " (wrapping)" : "");
    }
    
    public boolean insideBorder(final double xLoc, final double zLoc, boolean round) {
        if (this.shapeRound != null) {
            round = this.shapeRound;
        }
        if (!round) {
            return xLoc >= this.minX && xLoc <= this.maxX && zLoc >= this.minZ && zLoc <= this.maxZ;
        }
        final double X = Math.abs(this.x - xLoc);
        final double Z = Math.abs(this.z - zLoc);
        return (X < this.DefiniteRectangleX && Z < this.DefiniteRectangleZ) || (X < this.radiusX && Z < this.radiusZ && X * X + Z * Z * this.radiusSquaredQuotient < this.radiusXSquared);
    }
    
    public boolean insideBorder(final double xLoc, final double zLoc) {
        return this.insideBorder(xLoc, zLoc, Config.ShapeRound());
    }
    
    public boolean insideBorder(final Location loc) {
        return this.insideBorder(loc.getX(), loc.getZ(), Config.ShapeRound());
    }
    
    public boolean insideBorder(final CoordXZ coord, final boolean round) {
        return this.insideBorder(coord.x, coord.z, round);
    }
    
    public boolean insideBorder(final CoordXZ coord) {
        return this.insideBorder(coord.x, coord.z, Config.ShapeRound());
    }
    
    public Location correctedPosition(final Location loc, boolean round, final boolean flying) {
        if (this.shapeRound != null) {
            round = this.shapeRound;
        }
        double xLoc = loc.getX();
        double zLoc = loc.getZ();
        double yLoc = loc.getY();
        if (!round) {
            if (this.wrapping) {
                if (xLoc <= this.minX) {
                    xLoc = this.maxX - Config.KnockBack();
                }
                else if (xLoc >= this.maxX) {
                    xLoc = this.minX + Config.KnockBack();
                }
                if (zLoc <= this.minZ) {
                    zLoc = this.maxZ - Config.KnockBack();
                }
                else if (zLoc >= this.maxZ) {
                    zLoc = this.minZ + Config.KnockBack();
                }
            }
            else {
                if (xLoc <= this.minX) {
                    xLoc = this.minX + Config.KnockBack();
                }
                else if (xLoc >= this.maxX) {
                    xLoc = this.maxX - Config.KnockBack();
                }
                if (zLoc <= this.minZ) {
                    zLoc = this.minZ + Config.KnockBack();
                }
                else if (zLoc >= this.maxZ) {
                    zLoc = this.maxZ - Config.KnockBack();
                }
            }
        }
        else {
            final double dX = xLoc - this.x;
            final double dZ = zLoc - this.z;
            final double dU = Math.sqrt(dX * dX + dZ * dZ);
            final double dT = Math.sqrt(dX * dX / this.radiusXSquared + dZ * dZ / this.radiusZSquared);
            final double f = 1.0 / dT - Config.KnockBack() / dU;
            if (this.wrapping) {
                xLoc = this.x - dX * f;
                zLoc = this.z - dZ * f;
            }
            else {
                xLoc = this.x + dX * f;
                zLoc = this.z + dZ * f;
            }
        }
        final int ixLoc = Location.locToBlock(xLoc);
        final int izLoc = Location.locToBlock(zLoc);
        final Chunk tChunk = loc.getWorld().getChunkAt(CoordXZ.blockToChunk(ixLoc), CoordXZ.blockToChunk(izLoc));
        if (!tChunk.isLoaded()) {
            tChunk.load();
        }
        yLoc = this.getSafeY(loc.getWorld(), ixLoc, Location.locToBlock(yLoc), izLoc, flying);
        if (yLoc == -1.0) {
            return null;
        }
        return new Location(loc.getWorld(), Math.floor(xLoc) + 0.5, yLoc, Math.floor(zLoc) + 0.5, loc.getYaw(), loc.getPitch());
    }
    
    public Location correctedPosition(final Location loc, final boolean round) {
        return this.correctedPosition(loc, round, false);
    }
    
    public Location correctedPosition(final Location loc) {
        return this.correctedPosition(loc, Config.ShapeRound(), false);
    }
    
    private boolean isSafeSpot(final World world, final int X, final int Y, final int Z, final boolean flying) {
        final boolean safe = Y == world.getMaxHeight() || (BorderData.safeOpenBlocks.contains(world.getBlockAt(X, Y, Z).getType()) && (Y + 1 == world.getMaxHeight() || BorderData.safeOpenBlocks.contains(world.getBlockAt(X, Y + 1, Z).getType())));
        if (!safe || flying) {
            return safe;
        }
        final Material below = world.getBlockAt(X, Y - 1, Z).getType();
        return safe && (!BorderData.safeOpenBlocks.contains(below) || below == Material.WATER || below == Material.LAVA) && !BorderData.painfulBlocks.contains(below);
    }
    
    private double getSafeY(final World world, final int X, int Y, final int Z, final boolean flying) {
        final boolean isNether = world.getEnvironment() == World.Environment.NETHER;
        int limTop = isNether ? 125 : world.getMaxHeight();
        final int highestBlockBoundary = Math.min(world.getHighestBlockYAt(X, Z) + 1, limTop);
        if (flying && Y > limTop && !isNether) {
            return Y;
        }
        if (Y > limTop) {
            if (isNether) {
                Y = limTop;
            }
            else if (flying) {
                Y = limTop;
            }
            else {
                Y = highestBlockBoundary;
            }
        }
        if (Y < 0) {
            Y = 0;
        }
        if (!isNether && !flying) {
            limTop = highestBlockBoundary;
        }
        for (int y1 = Y, y2 = Y; y1 > 0 || y2 <= limTop; --y1, ++y2) {
            if (y1 > 0 && this.isSafeSpot(world, X, y1, Z, flying)) {
                return y1;
            }
            if (y2 <= limTop && y2 != y1 && this.isSafeSpot(world, X, y2, Z, flying)) {
                return y2;
            }
        }
        return -1.0;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != this.getClass()) {
            return false;
        }
        final BorderData test = (BorderData)obj;
        return test.x == this.x && test.z == this.z && test.radiusX == this.radiusX && test.radiusZ == this.radiusZ;
    }
    
    @Override
    public int hashCode() {
        return ((int)(this.x * 10.0) << 4) + (int)this.z + (this.radiusX << 2) + (this.radiusZ << 3);
    }
    
    static {
        safeOpenBlocks = new HashSet<Material>(Arrays.asList(Material.AIR, Material.OAK_SAPLING, Material.SPRUCE_SAPLING, Material.BIRCH_SAPLING, Material.JUNGLE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING, Material.WATER, Material.LAVA, Material.POWERED_RAIL, Material.DETECTOR_RAIL, Material.COBWEB, Material.GRASS, Material.FERN, Material.DEAD_BUSH, Material.DANDELION, Material.POPPY, Material.BROWN_MUSHROOM, Material.RED_MUSHROOM, Material.TORCH, Material.REDSTONE_WIRE, Material.WHEAT, Material.OAK_WALL_SIGN, Material.SPRUCE_WALL_SIGN, Material.BIRCH_WALL_SIGN, Material.JUNGLE_WALL_SIGN, Material.ACACIA_WALL_SIGN, Material.DARK_OAK_WALL_SIGN, Material.OAK_DOOR, Material.SPRUCE_DOOR, Material.BIRCH_DOOR, Material.JUNGLE_DOOR, Material.ACACIA_DOOR, Material.DARK_OAK_DOOR, Material.LADDER, Material.RAIL, Material.COBBLESTONE_STAIRS, Material.LEVER, Material.STONE_PRESSURE_PLATE, Material.IRON_DOOR, Material.REDSTONE_TORCH, Material.SNOW, Material.SUGAR_CANE, Material.JUKEBOX, Material.OAK_FENCE, Material.PUMPKIN_STEM, Material.MELON_STEM, Material.VINE, Material.OAK_FENCE_GATE, Material.BREWING_STAND, Material.OAK_TRAPDOOR, Material.SPRUCE_TRAPDOOR, Material.BIRCH_TRAPDOOR, Material.JUNGLE_TRAPDOOR, Material.ACACIA_TRAPDOOR, Material.DARK_OAK_TRAPDOOR, Material.TRIPWIRE_HOOK, Material.TRIPWIRE, Material.FLOWER_POT, Material.CARROTS, Material.POTATOES));
        painfulBlocks = new HashSet<Material>(Arrays.asList(Material.BEDROCK, Material.LAVA, Material.FIRE, Material.CACTUS, Material.END_PORTAL));
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_3
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_3.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_3.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_3.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), " (shape override: \u0001)")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_3.fence = 1;
                ProcyonInvokeDynamicHelper_3.handle = handle;
                ProcyonInvokeDynamicHelper_3.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_3.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
