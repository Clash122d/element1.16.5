// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.block.data.BlockData;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.Material;
import org.bukkit.ChunkSnapshot;
import java.util.Map;
import org.bukkit.block.Block;
import org.bukkit.Chunk;
import java.util.UUID;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.lang.invoke.MethodHandle;
import org.bukkit.Location;

public class CMILocation extends Location
{
    private String worldName;
    private static MethodHandle getBlockTypeId;
    private static MethodHandle getBlockData;
    
    public CMILocation(final World world, final double x, final double y, final double z, final float yaw, final float pitch) {
        super(world, x, y, z, yaw, pitch);
        this.worldName = world.getName();
    }
    
    public CMILocation(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
        if (world != null) {
            this.worldName = world.getName();
        }
    }
    
    public CMILocation(final Location loc) {
        super(loc.getWorld(), loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
        if (loc.getWorld() != null) {
            this.worldName = loc.getWorld().getName();
        }
    }
    
    public CMILocation(final String world, final double x, final double y, final double z, final float yaw, final float pitch) {
        super(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        this.worldName = world;
    }
    
    public CMILocation(final String world, final double x, final double y, final double z) {
        super(Bukkit.getWorld(world), x, y, z);
        this.worldName = world;
    }
    
    public void recheck() {
        this.updateWorld();
    }
    
    private void updateWorld() {
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && super.getWorld() != null && !super.isWorldLoaded()) {
                return;
            }
        }
        catch (final Throwable t) {}
        try {
            if (super.getWorld() == null && this.worldName != null) {
                World w = null;
                if (this.worldName.length() == 36) {
                    w = Bukkit.getWorld(UUID.fromString(this.worldName));
                }
                else {
                    w = Bukkit.getWorld(this.worldName);
                }
                if (w != null) {
                    super.setWorld(w);
                    this.worldName = super.getWorld().getName();
                }
            }
        }
        catch (final Exception ex) {}
    }
    
    public String getWorldName() {
        return (this.worldName != null) ? this.worldName : ((this.getWorld() == null) ? null : this.getWorld().getName());
    }
    
    public Location getBukkitLoc() {
        this.updateWorld();
        return this;
    }
    
    public boolean isValid() {
        this.updateWorld();
        return this.getWorld() != null && this.getWorld().getName() != null && Bukkit.getWorld(this.getWorld().getUID()) != null;
    }
    
    public boolean isWorldNull() {
        this.updateWorld();
        return this.getWorld() != null && this.getWorld().getName() != null && Bukkit.getWorld(this.getWorld().getUID()) != null;
    }
    
    public World getWorld() {
        this.updateWorld();
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && !super.isWorldLoaded()) {
                return null;
            }
        }
        catch (final Throwable t) {}
        return super.getWorld();
    }
    
    public Chunk getChunk() {
        this.updateWorld();
        return super.getChunk();
    }
    
    public Block getBlock() {
        this.updateWorld();
        if (super.getWorld() == null) {
            return null;
        }
        return super.getBlock();
    }
    
    public Location add(final Location vec) {
        this.updateWorld();
        return super.add(vec);
    }
    
    public Location subtract(final Location vec) {
        this.updateWorld();
        return super.subtract(vec);
    }
    
    public double distanceSquared(final Location o) {
        if (o == null) {
            return 2.147483647E9;
        }
        if (!this.isValid()) {
            return 2.147483647E9;
        }
        return super.distanceSquared(o);
    }
    
    public double distance(final Location o) {
        if (o == null) {
            return 2.147483647E9;
        }
        if (!this.isValid()) {
            return 2.147483647E9;
        }
        return super.distance(o);
    }
    
    public boolean equals(final Object obj) {
        this.updateWorld();
        return super.equals(obj);
    }
    
    public int hashCode() {
        this.updateWorld();
        return super.hashCode();
    }
    
    public String toString() {
        this.updateWorld();
        return super.toString();
    }
    
    public CMILocation clone() {
        this.updateWorld();
        return new CMILocation(super.clone());
    }
    
    public Map<String, Object> serialize() {
        this.updateWorld();
        return super.serialize();
    }
    
    public int getHighestBlockYAt() {
        if (this.getWorld() == null) {
            return 63;
        }
        final ChunkSnapshot chunk = this.getWorld().getEmptyChunkSnapshot(this.getBlockX() >> 4, this.getBlockZ() >> 4, true, true);
        int x = this.getBlockX() % 16;
        x = ((x < 0) ? (16 + x) : x);
        int z = this.getBlockZ() % 16;
        z = ((z < 0) ? (16 + z) : z);
        return chunk.getHighestBlockYAt(x, z);
    }
    
    public Material getBlockType() {
        final Location loc = this.getBukkitLoc();
        if (loc == null) {
            return Material.AIR;
        }
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && !super.isWorldLoaded()) {
                return Material.AIR;
            }
        }
        catch (final Throwable t) {}
        return this.getBlock().getType();
    }
    
    public CMIMaterial getBlockCMIType() {
        final Location loc = this.getBukkitLoc();
        if (loc == null) {
            return CMIMaterial.AIR;
        }
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1) && !super.isWorldLoaded()) {
                return CMIMaterial.AIR;
            }
        }
        catch (final Throwable t) {}
        final CMIMaterial mat = CMIMaterial.get(this.getBlock());
        return (mat == CMIMaterial.NONE) ? CMIMaterial.AIR : mat;
    }
    
    public static Material getBlockTypeSafe(final Location loc) {
        if (loc == null) {
            return Material.AIR;
        }
        final int x = loc.getBlockX();
        final int z = loc.getBlockZ();
        final int y = loc.getBlockY();
        final int cx = Math.abs(loc.getBlockX() % 16);
        final int cz = Math.abs(loc.getBlockZ() % 16);
        final World world = loc.getWorld();
        ChunkSnapshot chunkSnapshot = null;
        if (!world.getBlockAt(x, 0, z).getChunk().isLoaded()) {
            world.getBlockAt(x, 0, z).getChunk().load();
            chunkSnapshot = world.getBlockAt(x, 0, z).getChunk().getChunkSnapshot(false, false, false);
            world.getBlockAt(x, 0, z).getChunk().unload();
        }
        else {
            chunkSnapshot = world.getBlockAt(x, 0, z).getChunk().getChunkSnapshot();
        }
        if (chunkSnapshot == null) {
            return Material.AIR;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final BlockData type = chunkSnapshot.getBlockData(cx, y, cz);
            return type.getMaterial();
        }
        if (CMILocation.getBlockTypeId == null) {
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            try {
                CMILocation.getBlockTypeId = lookup.findVirtual(ChunkSnapshot.class, "getBlockTypeId", MethodType.methodType(Integer.TYPE, Integer.TYPE, Integer.TYPE)).asType(MethodType.methodType(Integer.TYPE, ChunkSnapshot.class));
                CMILocation.getBlockData = lookup.findVirtual(ChunkSnapshot.class, "getBlockData", MethodType.methodType(Integer.TYPE, Integer.TYPE, Integer.TYPE)).asType(MethodType.methodType(Integer.TYPE, ChunkSnapshot.class));
            }
            catch (final NoSuchMethodException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        if (CMILocation.getBlockTypeId == null || CMILocation.getBlockData == null) {
            return Material.AIR;
        }
        try {
            final int type2 = CMILocation.getBlockTypeId.invokeExact(chunkSnapshot);
            if (type2 == 0) {
                return Material.AIR;
            }
            final int data = CMILocation.getBlockData.invokeExact(chunkSnapshot);
            return CMIMaterial.get(type2, data).getMaterial();
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
            return Material.AIR;
        }
    }
    
    public static CMILocation fromString(final String map) {
        return fromString(map, map.contains(";") ? ";" : ":");
    }
    
    public static CMILocation fromString(final String map, final String separator) {
        CMILocation loc = null;
        if (map == null) {
            return null;
        }
        if (!map.contains(separator)) {
            return null;
        }
        final String[] split = map.replace(",", ".").split(separator);
        Double x = null;
        Double y = null;
        Double z = null;
        Float yaw = null;
        Float pitch = null;
        World world = null;
        String worldName = null;
        for (final String one : split) {
            Label_0190: {
                try {
                    if (x == null) {
                        x = Double.parseDouble(one);
                        break Label_0190;
                    }
                    if (y == null) {
                        y = Double.parseDouble(one);
                        break Label_0190;
                    }
                    if (z == null) {
                        z = Double.parseDouble(one);
                        break Label_0190;
                    }
                    if (yaw == null) {
                        yaw = Float.parseFloat(one);
                        break Label_0190;
                    }
                    if (pitch == null) {
                        pitch = Float.parseFloat(one);
                        break Label_0190;
                    }
                }
                catch (final Exception ex) {}
                worldName = one;
                if (world == null) {
                    world = CMIWorld.getWorld(one);
                }
            }
        }
        worldName = ((world == null) ? worldName : world.getName());
        if (worldName == null) {
            return null;
        }
        loc = new CMILocation(worldName, (x == null) ? 0.0 : x, (y == null) ? 0.0 : y, (z == null) ? 0.0 : z);
        loc.setYaw((yaw == null) ? 0.0f : ((float)yaw));
        loc.setPitch((pitch == null) ? 0.0f : ((float)pitch));
        return loc;
    }
    
    public static List<CMILocation> fromString(final List<String> map) {
        return fromString(map, ";");
    }
    
    public static List<CMILocation> fromString(final List<String> maps, final String separator) {
        final List<CMILocation> ls = new ArrayList<CMILocation>();
        for (final String map : maps) {
            ls.add(fromString(map, separator));
        }
        return ls;
    }
    
    public static String toString(final Location loc) {
        return toString(loc, ";", false, false);
    }
    
    public static String toString(final Location loc, final boolean simplified) {
        return toString(loc, ";", simplified, false);
    }
    
    public static String toString(final Location loc, final String separator) {
        return toString(loc, separator, false, false);
    }
    
    public static String toString(final Location loc, final String separator, final boolean simplified) {
        return toString(loc, separator, simplified, false);
    }
    
    public static String toString(final Location loc, final String separator, final boolean simplified, final boolean integers) {
        final StringBuilder map = new StringBuilder();
        try {
            if (loc != null && loc.getWorld() != null) {
                map.append(loc.getWorld().getName());
                if (integers) {
                    map.append(separator + loc.getBlockX());
                    map.append(separator + loc.getBlockY());
                    map.append(separator + loc.getBlockZ());
                }
                else {
                    map.append(separator + fNumber(loc.getX()));
                    map.append(separator + (long)(loc.getY() * 100.0) / 100.0);
                    map.append(separator + fNumber(loc.getZ()));
                }
                if (!simplified) {
                    if (integers) {
                        map.append(separator + (long)loc.getYaw());
                        map.append(separator + (long)loc.getPitch());
                    }
                    else {
                        map.append(separator + (long)(loc.getYaw() * 100.0f) / 100.0);
                        map.append(separator + (long)(loc.getPitch() * 100.0f) / 100.0);
                    }
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return map.toString().replace(",", ".");
    }
    
    public static List<String> toString(final List<CMILocation> loc) {
        return toString(loc, ";");
    }
    
    public static List<String> toString(final List<CMILocation> locations, final String separator) {
        final List<String> ls = new ArrayList<String>();
        for (final Location loc : locations) {
            ls.add(toString(loc, separator));
        }
        return ls;
    }
    
    private static Double fNumber(final Double amount) {
        return (long)(amount * 100.0) / 100.0;
    }
    
    private static World getWorld(String name) {
        final World w = Bukkit.getWorld(name);
        if (w != null) {
            return w;
        }
        name = name.replace("_", "").replace(".", "").replace("-", "");
        for (final World one : Bukkit.getWorlds()) {
            final String n = one.getName().replace("_", "").replace(".", "").replace("-", "");
            if (!n.equalsIgnoreCase(name)) {
                continue;
            }
            return one;
        }
        return null;
    }
    
    public static int getMinHeight(final World world) {
        if (Version.isCurrentEqualOrLower(Version.v1_16_R3)) {
            return 0;
        }
        return world.getMinHeight();
    }
    
    public static double getDistance(final Location loc1, final Location loc2) {
        if (loc1 == null || loc2 == null || loc1.getWorld() != loc2.getWorld()) {
            return 2.147483647E9;
        }
        try {
            return loc1.distance(loc2);
        }
        catch (final Throwable e) {
            return 2.147483647E9;
        }
    }
    
    static {
        CMILocation.getBlockTypeId = null;
        CMILocation.getBlockData = null;
    }
}
