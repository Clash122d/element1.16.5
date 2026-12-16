// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import org.bukkit.SoundCategory;
import org.bukkit.util.Vector;
import org.bukkit.Particle;
import org.bukkit.Location;
import java.util.ArrayList;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.Effect;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.block.Block;
import java.util.Collection;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import com.comphenix.protocol.wrappers.WrappedBlockData;

public final class jQ
{
    private final jR Hh;
    private static jQ Hi;
    private static final WrappedBlockData Hj;
    private static final BlockData Hk;
    public static final BlockFace[] Hl;
    
    jQ() {
        this.Hh = iR.l(jR.class);
    }
    
    public static jQ jV() {
        if (jQ.Hi == null) {
            jQ.Hi = new jQ();
        }
        return jQ.Hi;
    }
    
    public static jR jW() {
        return jV().Hh;
    }
    
    public static void a(final Collection<Block> collection, final Block block) {
        final List<Player> j = rs.J(block.getLocation());
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R3)) {
            final nk nk = new nk(j);
            final kZ ku = kY.ku();
            for (final Block block2 : collection) {
                nk.a(block2.getLocation().toVector(), jQ.Hj);
                ku.bp(block2);
            }
            nk.kQ();
        }
        else {
            for (final Block block3 : collection) {
                final Iterator<Player> iterator3 = j.iterator();
                while (iterator3.hasNext()) {
                    iterator3.next().sendBlockChange(block3.getLocation(), jQ.Hk);
                }
            }
        }
    }
    
    public static void bc(final Block block) {
        kY.ku().bp(block);
        final Iterator<Player> iterator = rs.J(block.getLocation()).iterator();
        while (iterator.hasNext()) {
            iterator.next().sendBlockChange(block.getLocation(), jQ.Hk);
        }
    }
    
    public static void bd(final Block block) {
        block.getWorld().playEffect(block.getLocation(), Effect.STEP_SOUND, (Object)block.getType());
        block.setType(Material.AIR, false);
    }
    
    @Deprecated
    public static int f(final World world) {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
            return world.getMinHeight();
        }
        return 0;
    }
    
    public static void b(final Collection<Block> collection, final Block block) {
        final List<Player> j = rs.J(block.getLocation());
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R3)) {
            final nk nk = new nk(j);
            final ArrayList list = new ArrayList();
            for (final Block block2 : collection) {
                final BlockFace[] hl = jQ.Hl;
                for (int length = hl.length, i = 0; i < length; ++i) {
                    final Block relative = block2.getRelative(hl[i]);
                    if (!list.contains(relative)) {
                        list.add(relative);
                        nk.a(relative.getLocation().toVector(), WrappedBlockData.createData((Object)relative.getBlockData()));
                    }
                }
            }
            nk.kQ();
        }
    }
    
    public static void be(final Block block) {
        a(block.getLocation(), block.getBlockData());
    }
    
    public static void a(final Location location, final BlockData blockData) {
        location.getWorld().spawnParticle(Particle.BLOCK_CRACK, location.clone().add(0.5, 0.5, 0.5), 40, 0.2333333333333333, 0.2333333333333333, 0.2333333333333333, 0.09, (Object)blockData);
    }
    
    public static void a(final BlockData blockData, final Location location) {
        if (blockData != null) {
            final Iterator<Player> iterator = rs.J(location).iterator();
            while (iterator.hasNext()) {
                iterator.next().sendBlockChange(location, blockData);
            }
        }
    }
    
    public static void c(final Collection<Block> collection, final Block block) {
        if (!iY.Gb) {
            return;
        }
        a(rs.J(block.getLocation()), collection);
    }
    
    public static void a(final List<Player> list, final Collection<Block> collection) {
        if (!iY.Gb) {
            return;
        }
        final nk nk = new nk(list);
        for (final Block block : collection) {
            nk.a(block.getLocation().toVector(), WrappedBlockData.createData((Object)block.getBlockData()));
        }
        nk.kQ();
    }
    
    public static void a(final List<Player> list, final World world, final Collection<Vector> collection) {
        if (!iY.Gb) {
            return;
        }
        final nk nk = new nk(list);
        for (final Vector vector : collection) {
            nk.a(vector, WrappedBlockData.createData((Object)vector.toBlockVector().toLocation(world).getBlock().getBlockData()));
        }
        nk.kQ();
    }
    
    public static void a(final Collection<Block> collection, final Block block, final BlockData blockData) {
        if (!iY.Gb) {
            return;
        }
        a(rs.J(block.getLocation()), collection, blockData);
    }
    
    public static void a(final List<Player> list, final Collection<Block> collection, final BlockData blockData) {
        if (!iY.Gb) {
            return;
        }
        final nk nk = new nk(list);
        final WrappedBlockData data = WrappedBlockData.createData((Object)blockData);
        final Iterator<Block> iterator = collection.iterator();
        while (iterator.hasNext()) {
            nk.a(iterator.next().getLocation().toVector(), data);
        }
        nk.kQ();
    }
    
    public static void b(final List<Player> list, final Collection<Vector> collection, final BlockData blockData) {
        if (!iY.Gb) {
            return;
        }
        final nk nk = new nk(list);
        final WrappedBlockData data = WrappedBlockData.createData((Object)blockData);
        final Iterator<Vector> iterator = collection.iterator();
        while (iterator.hasNext()) {
            nk.a(iterator.next(), data);
        }
        nk.kQ();
    }
    
    public static void m(final Block block) {
        rK.a(block.getLocation(), jW().z(block.getType()), SoundCategory.BLOCKS, 1.0f, 0.8f);
    }
    
    static {
        Hj = WrappedBlockData.createData(Material.AIR);
        Hk = Bukkit.createBlockData(Material.AIR);
        Hl = new BlockFace[] { BlockFace.DOWN, BlockFace.EAST, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.UP, BlockFace.WEST };
    }
}
