// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.util.Vector;
import org.bukkit.block.Block;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import org.bukkit.TreeType;
import org.bukkit.block.Biome;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;

public class rR
{
    public static final BlockFace[] Ut;
    public static final BlockFace[] Uu;
    public static final BlockFace[] Uv;
    
    public static boolean a(final Location location, final ItemStack itemStack) {
        if (itemStack != null && itemStack.getType() != Material.AIR) {
            final int amount = itemStack.getAmount();
            if (amount > 0) {
                try {
                    final World world = location.getWorld();
                    final int maxStackSize = itemStack.getType().getMaxStackSize();
                    if (amount > maxStackSize) {
                        final float n = amount / (float)maxStackSize;
                        for (int n2 = 0; n2 < n - 1.0f; ++n2) {
                            world.dropItemNaturally(location, rm.o(itemStack, maxStackSize));
                        }
                        if (n % 1.0f != 0.0f) {
                            world.dropItemNaturally(location, rm.o(itemStack, amount - maxStackSize * (int)n));
                        }
                    }
                    else {
                        world.dropItemNaturally(location, itemStack);
                    }
                    return true;
                }
                catch (final IllegalArgumentException ex) {}
            }
        }
        return false;
    }
    
    public static void a(final Location location, final Collection<ItemStack> collection) {
        final Iterator<ItemStack> iterator = collection.iterator();
        while (iterator.hasNext()) {
            a(location, iterator.next());
        }
    }
    
    public static boolean el(final String s) {
        try {
            Biome.valueOf(s);
        }
        catch (final Exception ex) {
            return false;
        }
        return true;
    }
    
    public static boolean em(final String s) {
        try {
            TreeType.valueOf(s);
        }
        catch (final Exception ex) {
            return false;
        }
        return true;
    }
    
    public static Collection<Chunk> m(final Player player, final boolean b) {
        return a(player, b, -5, 0, 5);
    }
    
    public static Collection<Chunk> bP(final Player player) {
        return a(player, false, -5, 0, 5);
    }
    
    public static Collection<Chunk> a(final Player player, final boolean b, final int n, final int n2, final int n3) {
        return a(player.getLocation(), b, n, n2, n3);
    }
    
    public static List<Location> b(final Location location, final int n) {
        final World world = location.getWorld();
        final int blockX = location.getBlockX();
        final int blockZ = location.getBlockZ();
        final int blockY = location.getBlockY();
        final ArrayList list = new ArrayList();
        for (int i = -n; i <= n; ++i) {
            for (int j = -n; j <= n; ++j) {
                for (int k = -n; k <= n; ++k) {
                    list.add(new Location(world, (double)(blockX + i), (double)(blockY + k), (double)(blockZ + j)));
                }
            }
        }
        return list;
    }
    
    public static Collection<Chunk> c(final Location location, final int n) {
        return a(location, true, n, n, n);
    }
    
    public static Collection<Chunk> a(final Location location, final boolean b, final int n, final int n2, final int n3) {
        final int[] array = { n, n2, n3 };
        final World world = location.getWorld();
        final int x = location.getChunk().getX();
        final int z = location.getChunk().getZ();
        final HashSet set = new HashSet();
        for (final int n4 : array) {
            for (final int n5 : array) {
                if (world.isChunkLoaded(x + n4, z + n5)) {
                    set.add(world.getChunkAt(x + n4, z + n5));
                }
            }
        }
        return set;
    }
    
    public static List<Block> d(final Location location, final int n) {
        final World world = location.getWorld();
        final int n2 = (int)location.getX();
        final int n3 = (int)location.getZ();
        final int n4 = (int)location.getY();
        final ArrayList list = new ArrayList();
        for (int i = -n; i <= n; ++i) {
            for (int j = -n; j <= n; ++j) {
                for (int k = -n; k <= n; ++k) {
                    list.add(new Location(world, (double)(n2 + i), (double)(n4 + k), (double)(n3 + j)).getBlock());
                }
            }
        }
        return list;
    }
    
    public static List<Location> L(final Location location) {
        return a(location, 2, 0);
    }
    
    public static List<Location> a(final Location location, final int n, final int n2) {
        final ArrayList list = new ArrayList();
        for (int i = location.getBlockX() - n; i <= location.getBlockX() + n; ++i) {
            for (int j = location.getBlockY() - n2; j <= location.getBlockY() + n2; ++j) {
                for (int k = location.getBlockZ() - n; k <= location.getBlockZ() + n; ++k) {
                    list.add(new Location(location.getWorld(), (double)i, (double)j, (double)k));
                }
            }
        }
        return list;
    }
    
    public static List<Block> b(final Location location, final int n, final int n2) {
        final World world = location.getWorld();
        final ArrayList list = new ArrayList();
        for (int i = location.getBlockX() - n; i <= location.getBlockX() + n; ++i) {
            for (int j = location.getBlockY() - n2; j <= location.getBlockY() + n2; ++j) {
                for (int k = location.getBlockZ() - n; k <= location.getBlockZ() + n; ++k) {
                    if (i != location.getBlockX() || j != location.getBlockY() || k != location.getBlockZ()) {
                        list.add(new Location(world, (double)i, (double)j, (double)k).getBlock());
                    }
                }
            }
        }
        return list;
    }
    
    public static List<Vector> c(final Location location, final int n, final int n2) {
        final ArrayList list = new ArrayList();
        for (int i = location.getBlockX() - n; i <= location.getBlockX() + n; ++i) {
            for (int j = location.getBlockY() - n2; j <= location.getBlockY() + n2; ++j) {
                for (int k = location.getBlockZ() - n; k <= location.getBlockZ() + n; ++k) {
                    if (i != location.getBlockX() || j != location.getBlockY() || k != location.getBlockZ()) {
                        list.add(new Vector(i, j, k));
                    }
                }
            }
        }
        return list;
    }
    
    public static List<Block> a(final Location location, final int n, final int n2, final List<Material> list) {
        final ArrayList list2 = new ArrayList();
        for (int i = location.getBlockX() - n; i <= location.getBlockX() + n; ++i) {
            for (int j = location.getBlockY() - n2; j <= location.getBlockY() + n2; ++j) {
                for (int k = location.getBlockZ() - n; k <= location.getBlockZ() + n; ++k) {
                    if (i != location.getBlockX() || j != location.getBlockY() || k != location.getBlockZ()) {
                        final Block block = new Location(location.getWorld(), (double)i, (double)j, (double)k).getBlock();
                        if (list.contains(block.getType())) {
                            list2.add(block);
                        }
                    }
                }
            }
        }
        return list2;
    }
    
    public static List<Block> d(final Location location, final int n, final int n2) {
        final ArrayList list = new ArrayList();
        for (int i = location.getBlockX() - n; i <= location.getBlockX() + n; ++i) {
            for (int j = location.getBlockY() - n2; j <= location.getBlockY() + n2; ++j) {
                for (int k = location.getBlockZ() - n; k <= location.getBlockZ() + n; ++k) {
                    if (i != location.getBlockX() || j != location.getBlockY() || k != location.getBlockZ()) {
                        final Block block = new Location(location.getWorld(), (double)i, (double)j, (double)k).getBlock();
                        if (rm.aj(block.getType()) || rm.ai(block.getType())) {
                            list.add(block);
                        }
                    }
                }
            }
        }
        return list;
    }
    
    public static List<Block> bB(final Block block) {
        return b(block, false, false);
    }
    
    public static List<Block> b(final Block block, final boolean b, final boolean b2) {
        final ArrayList list = new ArrayList();
        final BlockFace[] array = b2 ? rR.Uv : rR.Uu;
        for (int length = array.length, i = 0; i < length; ++i) {
            list.add(block.getRelative(array[i]));
        }
        if (b) {
            list.add(block.getRelative(BlockFace.SELF));
        }
        return list;
    }
    
    public static List<Location> e(final Block block, final int n) {
        final ArrayList list = new ArrayList();
        final Location clone = block.getLocation().clone();
        for (int i = -n / 2; i < n / 2; ++i) {
            list.add(clone.clone().add(0.0, (double)i, 0.0));
        }
        return list;
    }
    
    public static String M(final Location location) {
        return location.getBlockX() + ", " + location.getBlockY() + ", " + location.getBlockZ();
    }
    
    public int h(final double n, final double n2, final double n3) {
        return 19 * (19 * (19 * 3 + (int)(Double.doubleToLongBits(n) ^ Double.doubleToLongBits(n) >>> 32)) + (int)(Double.doubleToLongBits(n2) ^ Double.doubleToLongBits(n2) >>> 32)) + (int)(Double.doubleToLongBits(n3) ^ Double.doubleToLongBits(n3) >>> 32);
    }
    
    static {
        Ut = new BlockFace[] { BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST };
        Uu = new BlockFace[] { BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST, BlockFace.NORTH_EAST, BlockFace.NORTH_WEST, BlockFace.SOUTH_EAST, BlockFace.SOUTH_WEST };
        Uv = new BlockFace[] { BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST, BlockFace.NORTH_EAST, BlockFace.NORTH_WEST, BlockFace.SOUTH_EAST, BlockFace.SOUTH_WEST, BlockFace.UP, BlockFace.DOWN };
    }
}
