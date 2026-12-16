// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.HeightMap$Type;
import org.bukkit.HeightMap;
import org.bukkit.Chunk;
import org.bukkit.block.BlockFace;
import org.bukkit.craftbukkit.v1_19_R2.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R2.util.CraftMagicNumbers;
import net.minecraft.world.level.block.ITileEntity;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_19_R2.CraftChunk;
import org.bukkit.block.Block;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.List;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = ju.class, version = Version.v1_19_R2)
public class jG implements ju
{
    private jr GV;
    List<Material> GW;
    
    public jG(final jr gv) {
        this.GW = Arrays.asList(Material.GRASS, Material.FERN, Material.DEAD_BUSH, Material.VINE, Material.GLOW_LICHEN, Material.SUNFLOWER, Material.LILAC, Material.ROSE_BUSH, Material.PEONY, Material.TALL_GRASS, Material.LARGE_FERN, Material.HANGING_ROOTS, Material.SEAGRASS);
        this.GV = gv;
    }
    
    @Override
    public Class jU() {
        return net.minecraft.world.level.material.Material.class;
    }
    
    @Override
    public boolean a(final Block block, final jt key) {
        return this.GV.GM.get(key).equals(((CraftChunk)block.getChunk()).getHandle().a_(new BlockPosition(block.getX(), block.getY(), block.getZ())).d());
    }
    
    @Override
    public boolean aR(final Block block) {
        return ((CraftWorld)block.getWorld()).getHandle().t(new BlockPosition(block.getX(), block.getY(), block.getZ()));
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
        return ((CraftBlock)block).getNMS().d().e();
    }
    
    @Override
    public boolean aU(final Block block) {
        return ((CraftBlock)block).getNMS().d().a();
    }
    
    @Override
    public boolean aX(final Block block) {
        return ((CraftBlock)block.getRelative(BlockFace.DOWN)).getNMS().d() == net.minecraft.world.level.material.Material.a;
    }
    
    @Override
    public int a(final Chunk chunk, final int n, final int n2, final HeightMap heightMap) {
        return ((CraftChunk)chunk).getHandle().a(this.c(heightMap), n, n2);
    }
    
    public HeightMap$Type c(final HeightMap heightMap) {
        switch (jH.Hc[heightMap.ordinal()]) {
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
        jr.GM.put(jt.AIR, net.minecraft.world.level.material.Material.a);
        jr.GM.put(jt.STRUCTURE_VOID, net.minecraft.world.level.material.Material.b);
        jr.GM.put(jt.PORTAL, net.minecraft.world.level.material.Material.c);
        jr.GM.put(jt.WOOL, net.minecraft.world.level.material.Material.d);
        jr.GM.put(jt.PLANT, net.minecraft.world.level.material.Material.e);
        jr.GM.put(jt.WATER_PLANT, net.minecraft.world.level.material.Material.f);
        jr.GM.put(jt.REPLACEABLE_PLANT, net.minecraft.world.level.material.Material.g);
        jr.GM.put(jt.REPLACEABLE_WATER_PLANT, net.minecraft.world.level.material.Material.i);
        jr.GM.put(jt.WATER, net.minecraft.world.level.material.Material.j);
        jr.GM.put(jt.BUBBLE_COLUMN, net.minecraft.world.level.material.Material.k);
        jr.GM.put(jt.LAVA, net.minecraft.world.level.material.Material.l);
        jr.GM.put(jt.PACKED_ICE, net.minecraft.world.level.material.Material.m);
        jr.GM.put(jt.FIRE, net.minecraft.world.level.material.Material.n);
        jr.GM.put(jt.ORIENTABLE, net.minecraft.world.level.material.Material.o);
        jr.GM.put(jt.WEB, net.minecraft.world.level.material.Material.p);
        jr.GM.put(jt.BUILDABLE_GLASS, net.minecraft.world.level.material.Material.r);
        jr.GM.put(jt.CLAY, net.minecraft.world.level.material.Material.s);
        jr.GM.put(jt.EARTH, net.minecraft.world.level.material.Material.t);
        jr.GM.put(jt.GRASS, net.minecraft.world.level.material.Material.u);
        jr.GM.put(jt.SNOW_LAYER, net.minecraft.world.level.material.Material.m);
        jr.GM.put(jt.SAND, net.minecraft.world.level.material.Material.w);
        jr.GM.put(jt.SPONGE, net.minecraft.world.level.material.Material.x);
        jr.GM.put(jt.SHULKER_SHELL, net.minecraft.world.level.material.Material.y);
        jr.GM.put(jt.WOOD, net.minecraft.world.level.material.Material.z);
        jr.GM.put(jt.NETHER_WOOD, net.minecraft.world.level.material.Material.A);
        jr.GM.put(jt.BAMBOO_SAPLING, net.minecraft.world.level.material.Material.B);
        jr.GM.put(jt.BAMBOO, net.minecraft.world.level.material.Material.C);
        jr.GM.put(jt.CLOTH, net.minecraft.world.level.material.Material.d);
        jr.GM.put(jt.TNT, net.minecraft.world.level.material.Material.E);
        jr.GM.put(jt.LEAVES, net.minecraft.world.level.material.Material.F);
        jr.GM.put(jt.SHATTERABLE, net.minecraft.world.level.material.Material.G);
        jr.GM.put(jt.ICE, net.minecraft.world.level.material.Material.H);
        jr.GM.put(jt.CACTUS, net.minecraft.world.level.material.Material.I);
        jr.GM.put(jt.STONE, net.minecraft.world.level.material.Material.J);
        jr.GM.put(jt.ORE, net.minecraft.world.level.material.Material.K);
        jr.GM.put(jt.SNOW_BLOCK, net.minecraft.world.level.material.Material.L);
        jr.GM.put(jt.HEAVY, net.minecraft.world.level.material.Material.M);
        jr.GM.put(jt.PISTON, net.minecraft.world.level.material.Material.O);
        jr.GM.put(jt.DRAGON_EGG, net.minecraft.world.level.material.Material.R);
        jr.GM.put(jt.CAKE, net.minecraft.world.level.material.Material.S);
    }
    
    @Override
    public int w(final Material material) {
        Integer value = jG.GP.get(material);
        if (value == null) {
            value = Item.a(CraftMagicNumbers.getItem(material));
            jG.GP.put(material, value);
        }
        return value;
    }
    
    @Override
    public boolean x(final Material material) {
        return this.GW.contains(material);
    }
}
