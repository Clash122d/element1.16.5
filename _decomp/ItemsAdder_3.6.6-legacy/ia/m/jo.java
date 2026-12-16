// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.world.level.block.entity.TileEntitySkull;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.BlockNote;
import net.minecraft.world.level.block.state.properties.BlockPropertyInstrument;
import net.minecraft.sounds.SoundCategory;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.Particles;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.World;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Instrument;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.HeightMap$Type;
import org.bukkit.HeightMap;
import org.bukkit.Chunk;
import org.bukkit.block.BlockFace;
import org.bukkit.craftbukkit.v1_20_R3.block.CraftBlock;
import org.bukkit.craftbukkit.v1_20_R3.util.CraftMagicNumbers;
import net.minecraft.world.level.block.ITileEntity;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_20_R3.CraftWorld;
import org.bukkit.block.Block;
import net.minecraft.world.level.material.MaterialMapColor;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.List;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = ju.class, version = Version.v1_20_4)
public class jO implements ju
{
    private jr GV;
    List<Material> GW;
    
    public jO(final jr gv) {
        this.GW = Arrays.asList(Material.SHORT_GRASS, Material.FERN, Material.DEAD_BUSH, Material.VINE, Material.GLOW_LICHEN, Material.SUNFLOWER, Material.LILAC, Material.ROSE_BUSH, Material.PEONY, Material.TALL_GRASS, Material.LARGE_FERN, Material.HANGING_ROOTS, Material.PITCHER_PLANT, Material.SEAGRASS);
        this.GV = gv;
    }
    
    @Deprecated
    @Override
    public Class jU() {
        return MaterialMapColor.class;
    }
    
    @Deprecated
    @Override
    public boolean a(final Block block, final jt jt) {
        throw new RuntimeException("Not supported on 1.20");
    }
    
    @Override
    public boolean aR(final Block block) {
        return ((CraftWorld)block.getWorld()).getHandle().r(new BlockPosition(block.getX(), block.getY(), block.getZ()));
    }
    
    @Override
    public boolean v(final Material material) {
        return CraftMagicNumbers.getBlock(material) instanceof ITileEntity;
    }
    
    @Override
    public boolean aS(final Block block) {
        return ((CraftWorld)block.getWorld()).getHandle().d(block.getX() >> 4, block.getZ() >> 4).a_(new BlockPosition(block.getX(), block.getY(), block.getZ())).b() instanceof ITileEntity;
    }
    
    @Override
    public boolean aM(final Block block) {
        return ((CraftBlock)block).getNMS().r();
    }
    
    @Override
    public boolean aU(final Block block) {
        return ((CraftBlock)block).getNMS().k();
    }
    
    @Override
    public boolean aX(final Block block) {
        return ((CraftBlock)block.getRelative(BlockFace.DOWN)).getNMS().i();
    }
    
    @Override
    public int a(final Chunk chunk, final int n, final int n2, final HeightMap heightMap) {
        return pu.u(chunk).a(this.c(heightMap), n, n2);
    }
    
    public HeightMap$Type c(final HeightMap heightMap) {
        switch (jP.Hg[heightMap.ordinal()]) {
            case 1: {
                return HeightMap$Type.e;
            }
            case 2: {
                return HeightMap$Type.f;
            }
            case 3: {
                return HeightMap$Type.d;
            }
            case 4: {
                return HeightMap$Type.c;
            }
            case 5: {
                return HeightMap$Type.b;
            }
            case 6: {
                return HeightMap$Type.a;
            }
            default: {
                throw new EnumConstantNotPresentException((Class<? extends Enum>)HeightMap$Type.class, heightMap.name());
            }
        }
    }
    
    @Override
    public void a(final jr jr) {
    }
    
    @Override
    public int w(final Material material) {
        Integer value = jO.GP.get(material);
        if (value == null) {
            value = Item.a(CraftMagicNumbers.getItem(material));
            jO.GP.put(material, value);
        }
        return value;
    }
    
    @Override
    public Instrument aY(final Block block) {
        return jr.a((byte)((CraftBlock)block).getNMS().A().ordinal());
    }
    
    @Nullable
    @Override
    public jv aZ(final Block block) {
        return this.a(((CraftBlock)block).getNMS(), ((CraftWorld)block.getWorld()).getHandle(), new BlockPosition(block.getX(), block.getY(), block.getZ()));
    }
    
    @Nullable
    @Override
    public jv c(final Block block, final byte b) {
        return this.a(b, ((CraftBlock)block).getNMS(), ((CraftWorld)block.getWorld()).getHandle(), new BlockPosition(block.getX(), block.getY(), block.getZ()));
    }
    
    @Override
    public jv ba(final Block block) {
        final IBlockData nms = ((CraftBlock)block).getNMS();
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        return this.a((byte)handle.a_(blockPosition.d()).A().ordinal(), nms, (World)handle, blockPosition);
    }
    
    @Override
    public Instrument bb(final Block block) {
        final IBlockData nms = ((CraftBlock)block).getNMS();
        final WorldServer handle = ((CraftWorld)block.getWorld()).getHandle();
        final BlockPosition blockPosition = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final jv a = this.a((byte)handle.a_(blockPosition.d()).A().ordinal(), nms, (World)handle, blockPosition);
        if (a == null) {
            return Instrument.PIANO;
        }
        return a.GQ;
    }
    
    @Override
    public boolean x(final Material material) {
        return this.GW.contains(material);
    }
    
    @Nullable
    public jv a(final IBlockData blockData, final WorldServer worldServer, final BlockPosition blockPosition) {
        return this.a((byte)worldServer.a_(blockPosition.d()).A().ordinal(), blockData, worldServer, blockPosition);
    }
    
    public jv a(final byte b, final IBlockData blockData, final WorldServer worldServer, final BlockPosition blockPosition) {
        final jv a = this.a(b, blockData, (World)worldServer, blockPosition);
        if (a.GU) {
            worldServer.a((ParticleParam)Particles.X, blockPosition.u() + 0.5, blockPosition.v() + 1.2, blockPosition.w() + 0.5, 1, 0.0, 0.0, 0.0, a.GR / 24.0);
        }
        worldServer.a((EntityHuman)null, blockPosition.u() + 0.5, blockPosition.v() + 0.5, blockPosition.w() + 0.5, (Holder)a.GT, SoundCategory.c, 3.0f, a.iT, worldServer.z.g());
        return a;
    }
    
    public jv a(final byte b, final IBlockData blockData, final World world, final BlockPosition blockPosition) {
        final BlockPropertyInstrument a = world.a_(blockPosition.c()).A();
        final BlockPropertyInstrument blockPropertyInstrument = BlockPropertyInstrument.values()[b];
        final int intValue = (int)blockData.c((IBlockState)BlockNote.d);
        float b2;
        if (blockPropertyInstrument.b()) {
            b2 = BlockNote.b(intValue);
        }
        else {
            b2 = 1.0f;
        }
        final jv jv = new jv();
        jv.GR = (byte)intValue;
        jv.iT = b2;
        Holder gt;
        if (a.e()) {
            if (a.d()) {
                final MinecraftKey a2 = a(world, blockPosition);
                if (a2 == null) {
                    return null;
                }
                gt = Holder.a((Object)SoundEffect.a(a2));
                jv.GS = a2.toString();
            }
            else {
                gt = a.a();
            }
            jv.GQ = jr.a((byte)a.ordinal());
        }
        else {
            gt = blockPropertyInstrument.a();
            jv.GQ = jr.a((byte)blockPropertyInstrument.ordinal());
            jv.GU = true;
        }
        jv.GT = gt;
        return jv;
    }
    
    @Nullable
    private static MinecraftKey a(final World world, final BlockPosition blockPosition) {
        final TileEntity c_ = world.c_(blockPosition.c());
        return (c_ instanceof TileEntitySkull) ? ((TileEntitySkull)c_).f() : null;
    }
}
