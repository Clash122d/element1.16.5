// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Collection;
import java.util.Arrays;
import java.util.Objects;
import java.util.Iterator;
import net.minecraft.world.level.chunk.ChunkSection;
import org.bukkit.Location;
import net.minecraft.world.level.levelgen.HeightMap$Type;
import java.util.ArrayList;
import org.bukkit.craftbukkit.v1_19_R2.CraftChunk;
import java.util.List;
import org.bukkit.Chunk;
import net.minecraft.server.level.WorldServer;
import io.papermc.paper.configuration.WorldConfiguration;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import dev.lone.itemsadder.Main;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R2.block.data.CraftBlockData;
import org.bukkit.Material;
import java.lang.reflect.Method;
import java.util.HashSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.IBlockData;
import java.util.function.Predicate;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = po.class, version = Version.v1_19_R2)
public class pA implements po
{
    static Predicate<IBlockData> Ot;
    static Block Ou;
    static Predicate<IBlockData> Ov;
    static Block Ow;
    static Predicate<IBlockData> Ox;
    static Block Oy;
    static Predicate<IBlockData> Oz;
    static Block OA;
    private static final HashSet<Predicate<IBlockData>> OI;
    private static final HashSet<Block> OJ;
    static Method OH;
    
    private static Predicate<IBlockData> F(final Material material) {
        return blockData -> {
            G(material2);
            return block.equals(blockData.b());
        };
    }
    
    private static Block G(final Material material) {
        return ((CraftBlockData)Bukkit.createBlockData(material)).getState().b();
    }
    
    @Override
    public boolean j(final World world) {
        if (Main.An) {
            return true;
        }
        if (iY.FW) {
            if (pA.OH == null) {
                return false;
            }
            final WorldServer handle = ((CraftWorld)world).getHandle();
            try {
                return ((WorldConfiguration)pA.OH.invoke(handle, new Object[0])).anticheat.antiXray.enabled;
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        return false;
    }
    
    @Override
    public List<org.bukkit.block.Block> a(final Chunk chunk, final int n, final int n2) {
        final World world = chunk.getWorld();
        final net.minecraft.world.level.chunk.Chunk handle = ((CraftChunk)chunk).getHandle();
        final ChunkSection[] d = handle.d();
        final int n3 = chunk.getX() << 4;
        final int n4 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (final ChunkSection chunkSection : d) {
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    if (chunkSection.g() >= n) {
                        if (chunkSection.g() <= n2) {
                            if (chunkSection.g() + 16 <= n2) {
                                final int g = chunkSection.g();
                                if (chunkSection.a((Predicate)pA.Ot) || chunkSection.a((Predicate)pA.Ov) || chunkSection.a((Predicate)pA.Ox)) {
                                    for (int j = g; j < g + 16; ++j) {
                                        for (int k = n3; k < n3 + 16; ++k) {
                                            for (int l = n4; l < n4 + 16; ++l) {
                                                if (g > handle.a(HeightMap$Type.b, n3, n4)) {
                                                    return list;
                                                }
                                                final Block b = chunkSection.a(k & 0xF, j & 0xF, l & 0xF).b();
                                                if (b == pA.Ou || b == pA.Ow || b == pA.Oy) {
                                                    list.add(new Location(world, (double)k, (double)j, (double)l).getBlock());
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return list;
    }
    
    @Override
    public List<org.bukkit.block.Block> s(final Chunk chunk) {
        final World world = chunk.getWorld();
        final net.minecraft.world.level.chunk.Chunk handle = ((CraftChunk)chunk).getHandle();
        final ChunkSection[] d = handle.d();
        final int n = chunk.getX() << 4;
        final int n2 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (final ChunkSection chunkSection : d) {
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int g = chunkSection.g();
                    if (chunkSection.a((Predicate)pA.Ot) || chunkSection.a((Predicate)pA.Ov) || chunkSection.a((Predicate)pA.Ox)) {
                        for (int j = g; j < g + 16; ++j) {
                            for (int k = n; k < n + 16; ++k) {
                                for (int l = n2; l < n2 + 16; ++l) {
                                    if (g > handle.a(HeightMap$Type.b, n, n2)) {
                                        return list;
                                    }
                                    final Block b = chunkSection.a(k & 0xF, j & 0xF, l & 0xF).b();
                                    if (b == pA.Ou || b == pA.Ow || b == pA.Oy) {
                                        list.add(new Location(world, (double)k, (double)j, (double)l).getBlock());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return list;
    }
    
    @Override
    public List<Location> t(final Chunk chunk) {
        final World world = chunk.getWorld();
        final ChunkSection[] d = ((CraftChunk)chunk).getHandle().d();
        final int n = chunk.getX() << 4;
        final int n2 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (final ChunkSection chunkSection : d) {
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int g = chunkSection.g();
                    boolean b = false;
                    final Iterator<Predicate<IBlockData>> iterator = pA.OI.iterator();
                    while (iterator.hasNext()) {
                        if (chunkSection.a((Predicate)iterator.next())) {
                            b = true;
                            break;
                        }
                    }
                    if (b) {
                        for (int j = n; j < n + 16; ++j) {
                            for (int k = n2; k < n2 + 16; ++k) {
                                for (int l = g; l < g + 16; ++l) {
                                    if (pA.OJ.contains(chunkSection.a(j & 0xF, l & 0xF, k & 0xF).b())) {
                                        list.add(new Location(world, (double)j, (double)l, (double)k));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return list;
    }
    
    @Override
    public List<Location> I(final Location location) {
        final Chunk chunk = location.getChunk();
        final World world = chunk.getWorld();
        final ChunkSection[] d = ((CraftChunk)chunk).getHandle().d();
        final int blockX = location.getBlockX();
        final int blockZ = location.getBlockZ();
        final ArrayList list = new ArrayList();
        for (final ChunkSection chunkSection : d) {
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int g = chunkSection.g();
                    if (chunkSection.a((Predicate)pA.Oz)) {
                        for (int j = g; j < g + 16; ++j) {
                            if (chunkSection.a(blockX & 0xF, j & 0xF, blockZ & 0xF).b() == pA.OA) {
                                list.add(new Location(world, (double)blockX, (double)j, (double)blockZ));
                            }
                        }
                    }
                }
            }
        }
        return list;
    }
    
    static {
        if (iY.FW) {
            try {
                pA.OH = WorldServer.class.getMethod("paperConfig", (Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException ex) {
                ru.a("Failed to get ServerLevel#paperConfig() method.", ex);
            }
        }
        pA.Ou = ((CraftBlockData)Bukkit.createBlockData(Material.CAVE_AIR)).getState().b();
        pA.Ot = (a -> Objects.equals(a, b));
        pA.Ow = ((CraftBlockData)Bukkit.createBlockData(Material.AIR)).getState().b();
        pA.Ov = (a2 -> Objects.equals(a2, b2));
        pA.Oy = ((CraftBlockData)Bukkit.createBlockData(Material.VOID_AIR)).getState().b();
        pA.Ox = (a3 -> Objects.equals(a3, b3));
        pA.OA = ((CraftBlockData)Bukkit.createBlockData(Material.NOTE_BLOCK)).getState().b();
        pA.Oz = (blockData -> pA.OA.equals(blockData.b()));
        (OI = new HashSet<Predicate<IBlockData>>()).addAll(Arrays.asList(F(Material.NOTE_BLOCK), F(Material.CHORUS_PLANT), F(Material.BROWN_MUSHROOM_BLOCK), F(Material.RED_MUSHROOM_BLOCK), F(Material.MUSHROOM_STEM), F(Material.TRIPWIRE)));
        (OJ = new HashSet<Block>()).addAll(Arrays.asList(G(Material.NOTE_BLOCK), G(Material.CHORUS_PLANT), G(Material.BROWN_MUSHROOM_BLOCK), G(Material.RED_MUSHROOM_BLOCK), G(Material.MUSHROOM_STEM), G(Material.TRIPWIRE)));
    }
}
