// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Collection;
import java.util.Arrays;
import java.util.Objects;
import java.util.Iterator;
import org.bukkit.Location;
import net.minecraft.world.level.levelgen.HeightMap$Type;
import net.minecraft.world.level.chunk.ChunkSection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Chunk;
import net.minecraft.server.level.WorldServer;
import io.papermc.paper.configuration.WorldConfiguration;
import org.bukkit.craftbukkit.v1_20_R1.CraftWorld;
import dev.lone.itemsadder.Main;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_20_R1.block.data.CraftBlockData;
import org.bukkit.Material;
import java.lang.reflect.Method;
import java.util.HashSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.IBlockData;
import java.util.function.Predicate;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = po.class, version = Version.v1_20_R1)
public class pC implements po
{
    static Predicate<IBlockData> Ot;
    static Block Ou;
    static Predicate<IBlockData> Ov;
    static Block Ow;
    static Predicate<IBlockData> Ox;
    static Block Oy;
    static Predicate<IBlockData> Oz;
    static Block OA;
    private static final HashSet<Predicate<IBlockData>> OM;
    private static final HashSet<Block> ON;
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
            if (pC.OH == null) {
                return false;
            }
            final WorldServer handle = ((CraftWorld)world).getHandle();
            try {
                return ((WorldConfiguration)pC.OH.invoke(handle, new Object[0])).anticheat.antiXray.enabled;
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
        final net.minecraft.world.level.chunk.Chunk u = ps.u(chunk);
        final ChunkSection[] d = u.d();
        final int n3 = chunk.getX() << 4;
        final int n4 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (int i = 0; i < d.length; ++i) {
            final ChunkSection chunkSection = d[i];
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int n5 = u.r.g(i) << 4;
                    if (n5 >= n) {
                        if (n5 <= n2) {
                            if (n5 + 16 <= n2) {
                                if (chunkSection.a((Predicate)pC.Ot) || chunkSection.a((Predicate)pC.Ov) || chunkSection.a((Predicate)pC.Ox)) {
                                    if (this.a(world, u, n3, n4, list, chunkSection, n5)) {
                                        return list;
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
        final net.minecraft.world.level.chunk.Chunk u = ps.u(chunk);
        final ChunkSection[] d = u.d();
        final int n = chunk.getX() << 4;
        final int n2 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (int i = 0; i < d.length; ++i) {
            final ChunkSection chunkSection = d[i];
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int n3 = u.r.g(i) << 4;
                    if (chunkSection.a((Predicate)pC.Ot) || chunkSection.a((Predicate)pC.Ov) || chunkSection.a((Predicate)pC.Ox)) {
                        if (this.a(world, u, n, n2, list, chunkSection, n3)) {
                            return list;
                        }
                    }
                }
            }
        }
        return list;
    }
    
    private boolean a(final World world, final net.minecraft.world.level.chunk.Chunk chunk, final int n, final int n2, final List<org.bukkit.block.Block> list, final ChunkSection chunkSection, final int n3) {
        for (int i = n; i < n + 16; ++i) {
            for (int j = n2; j < n2 + 16; ++j) {
                for (int k = n3; k < n3 + 16; ++k) {
                    final int a = chunk.a(HeightMap$Type.b, n, n2);
                    if (n3 > a) {
                        return true;
                    }
                    if (k <= a) {
                        final Block b = chunkSection.a(i & 0xF, k & 0xF, j & 0xF).b();
                        if (b == pC.Ou || b == pC.Ow || b == pC.Oy) {
                            list.add(new Location(world, (double)i, (double)k, (double)j).getBlock());
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public List<Location> t(final Chunk chunk) {
        final World world = chunk.getWorld();
        final net.minecraft.world.level.chunk.Chunk u = ps.u(chunk);
        final ChunkSection[] d = u.d();
        final int n = chunk.getX() << 4;
        final int n2 = chunk.getZ() << 4;
        final ArrayList list = new ArrayList();
        for (int i = 0; i < d.length; ++i) {
            final ChunkSection chunkSection = d[i];
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int n3 = u.r.g(i) << 4;
                    boolean b = false;
                    final Iterator<Predicate<IBlockData>> iterator = pC.OM.iterator();
                    while (iterator.hasNext()) {
                        if (chunkSection.a((Predicate)iterator.next())) {
                            b = true;
                            break;
                        }
                    }
                    if (b) {
                        for (int j = n; j < n + 16; ++j) {
                            for (int k = n2; k < n2 + 16; ++k) {
                                for (int l = n3; l < n3 + 16; ++l) {
                                    if (pC.ON.contains(chunkSection.a(j & 0xF, l & 0xF, k & 0xF).b())) {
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
        final net.minecraft.world.level.chunk.Chunk u = ps.u(chunk);
        final ChunkSection[] d = u.d();
        final int blockX = location.getBlockX();
        final int blockZ = location.getBlockZ();
        final ArrayList list = new ArrayList();
        for (int i = 0; i < d.length; ++i) {
            final ChunkSection chunkSection = d[i];
            if (chunkSection != null) {
                if (!chunkSection.c()) {
                    final int n = u.r.g(i) << 4;
                    if (chunkSection.a((Predicate)pC.Oz)) {
                        for (int j = n; j < n + 16; ++j) {
                            if (chunkSection.a(blockX & 0xF, j & 0xF, blockZ & 0xF).b() == pC.OA) {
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
                pC.OH = WorldServer.class.getMethod("paperConfig", (Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException ex) {
                ru.a("Failed to get ServerLevel#paperConfig() method.", ex);
            }
        }
        pC.Ou = ((CraftBlockData)Bukkit.createBlockData(Material.CAVE_AIR)).getState().b();
        pC.Ot = (a -> Objects.equals(a, b));
        pC.Ow = ((CraftBlockData)Bukkit.createBlockData(Material.AIR)).getState().b();
        pC.Ov = (a2 -> Objects.equals(a2, b2));
        pC.Oy = ((CraftBlockData)Bukkit.createBlockData(Material.VOID_AIR)).getState().b();
        pC.Ox = (a3 -> Objects.equals(a3, b3));
        pC.OA = ((CraftBlockData)Bukkit.createBlockData(Material.NOTE_BLOCK)).getState().b();
        pC.Oz = (blockData -> pC.OA.equals(blockData.b()));
        (OM = new HashSet<Predicate<IBlockData>>()).addAll(Arrays.asList(F(Material.NOTE_BLOCK), F(Material.CHORUS_PLANT), F(Material.BROWN_MUSHROOM_BLOCK), F(Material.RED_MUSHROOM_BLOCK), F(Material.MUSHROOM_STEM), F(Material.TRIPWIRE)));
        (ON = new HashSet<Block>()).addAll(Arrays.asList(G(Material.NOTE_BLOCK), G(Material.CHORUS_PLANT), G(Material.BROWN_MUSHROOM_BLOCK), G(Material.RED_MUSHROOM_BLOCK), G(Material.MUSHROOM_STEM), G(Material.TRIPWIRE)));
    }
}
