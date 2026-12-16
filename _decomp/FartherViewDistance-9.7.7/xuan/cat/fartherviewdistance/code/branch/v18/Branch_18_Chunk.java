// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v18;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.HeightMap;
import org.bukkit.craftbukkit.v1_18_R2.block.CraftBlock;
import org.bukkit.block.Biome;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.level.block.Block;
import org.bukkit.Material;
import java.util.HashMap;
import org.bukkit.util.Vector;
import java.util.Map;
import org.bukkit.craftbukkit.v1_18_R2.block.data.CraftBlockData;
import org.bukkit.block.data.BlockData;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.chunk.ChunkSection;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.World;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.ChunkEmpty;
import org.bukkit.Chunk;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.lang.reflect.Field;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.chunk.IChunkAccess;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;

public final class Branch_18_Chunk implements BranchChunk
{
    private final IChunkAccess chunkAccess;
    private final WorldServer worldServer;
    private static Field field_LevelChunkSection_nonEmptyBlockCount;
    
    public Branch_18_Chunk(final WorldServer worldServer, final IChunkAccess chunkAccess) {
        this.chunkAccess = chunkAccess;
        this.worldServer = worldServer;
    }
    
    @Override
    public BranchNBT toNBT(final BranchChunkLight light, final List<Runnable> asyncRunnable) {
        return new Branch_18_NBT(Branch_18_ChunkRegionLoader.saveChunk(this.worldServer, this.chunkAccess, (Branch_18_ChunkLight)light, asyncRunnable));
    }
    
    @Override
    public Chunk getChunk() {
        final IChunkAccess chunk = this.chunkAccess;
        if (chunk instanceof ChunkEmpty) {
            return ((net.minecraft.world.level.chunk.Chunk)chunk).bukkitChunk;
        }
        if (chunk instanceof net.minecraft.world.level.chunk.Chunk) {
            return ((net.minecraft.world.level.chunk.Chunk)chunk).bukkitChunk;
        }
        if (chunk instanceof ProtoChunk) {
            return new net.minecraft.world.level.chunk.Chunk(this.worldServer, (ProtoChunk)chunk, v -> {}).getBukkitChunk();
        }
        return null;
    }
    
    @Override
    public World getWorld() {
        return (World)this.worldServer.getWorld();
    }
    
    public IBlockData getIBlockData(final int x, final int y, final int z) {
        final int indexY = (y >> 4) - this.chunkAccess.ai();
        final ChunkSection[] chunkSections = this.chunkAccess.d();
        if (indexY >= 0 && indexY < chunkSections.length) {
            final ChunkSection chunkSection = chunkSections[indexY];
            if (chunkSection != null && !chunkSection.c()) {
                return chunkSection.a(x & 0xF, y & 0xF, z & 0xF);
            }
        }
        return Blocks.a.n();
    }
    
    public void setIBlockData(final int x, final int y, final int z, final IBlockData iBlockData) {
        final int indexY = (y >> 4) - this.chunkAccess.ai();
        final ChunkSection[] chunkSections = this.chunkAccess.d();
        if (indexY >= 0 && indexY < chunkSections.length) {
            ChunkSection chunkSection = chunkSections[indexY];
            if (chunkSection == null) {
                final ChunkSection[] array = chunkSections;
                final int n = indexY;
                final ChunkSection chunkSection2 = new ChunkSection(indexY, this.worldServer.s().d(IRegistry.aP));
                array[n] = chunkSection2;
                chunkSection = chunkSection2;
            }
            chunkSection.a(x & 0xF, y & 0xF, z & 0xF, iBlockData, false);
        }
    }
    
    @Override
    public boolean equalsBlockData(final int x, final int y, final int z, final BlockData blockData) {
        return this.equalsBlockData(x, y, z, ((CraftBlockData)blockData).getState());
    }
    
    public boolean equalsBlockData(final int x, final int y, final int z, final IBlockData other) {
        final IBlockData state = this.getIBlockData(x, y, z);
        return state != null && state.equals(other);
    }
    
    @Override
    public BlockData getBlockData(final int x, final int y, final int z) {
        final IBlockData blockData = this.getIBlockData(x, y, z);
        return (BlockData)((blockData != null) ? CraftBlockData.fromData(blockData) : CraftBlockData.fromData(Blocks.a.n()));
    }
    
    @Override
    public void setBlockData(final int x, final int y, final int z, final BlockData blockData) {
        final IBlockData iBlockData = ((CraftBlockData)blockData).getState();
        if (iBlockData != null) {
            this.setIBlockData(x, y, z, iBlockData);
        }
    }
    
    @Override
    public Map<Vector, BlockData> getBlockDataMap() {
        final Map<Vector, BlockData> vectorBlockDataMap = new HashMap<Vector, BlockData>();
        final int maxHeight = this.worldServer.ag();
        final int minHeight = this.worldServer.u_();
        for (int x = 0; x < 16; ++x) {
            for (int y = minHeight; y < maxHeight; ++y) {
                for (int z = 0; z < 16; ++z) {
                    final BlockData blockData = this.getBlockData(x, y, z);
                    final Material material = blockData.getMaterial();
                    if (material != Material.AIR && material != Material.VOID_AIR && material != Material.CAVE_AIR) {
                        vectorBlockDataMap.put(new Vector(x, y, z), blockData);
                    }
                }
            }
        }
        return vectorBlockDataMap;
    }
    
    @Override
    public int getX() {
        return this.chunkAccess.f().c;
    }
    
    @Override
    public int getZ() {
        return this.chunkAccess.f().d;
    }
    
    @Override
    public void replaceAllMaterial(final BlockData[] target, final BlockData to) {
        final Map<Block, IBlockData> targetMap = new HashMap<Block, IBlockData>();
        for (final BlockData targetData : target) {
            final IBlockData targetState = ((CraftBlockData)targetData).getState();
            targetMap.put(targetState.b(), targetState);
        }
        final IBlockData toI = ((CraftBlockData)to).getState();
        for (final ChunkSection section : this.chunkAccess.d()) {
            if (section != null) {
                final AtomicInteger counts = new AtomicInteger();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.i();
                final List<Integer> conversionLocationList = new ArrayList<Integer>();
                final DataPaletteBlock.b<IBlockData> forEachLocation = (DataPaletteBlock.b<IBlockData>)((state, location) -> {
                    if (state == null) {
                        return;
                    }
                    final IBlockData targetState = targetMap.get(state.b());
                    if (targetState != null) {
                        conversionLocationList.add(location);
                        state = toI;
                    }
                    if (!state.g()) {
                        counts.incrementAndGet();
                    }
                    final Fluid fluid = state.o();
                    if (!fluid.c()) {
                        counts.incrementAndGet();
                    }
                });
                try {
                    blocks.forEachLocation((DataPaletteBlock.b)forEachLocation);
                }
                catch (final NoSuchMethodError noSuchMethodError) {
                    blocks.a((DataPaletteBlock.b)forEachLocation);
                }
                conversionLocationList.forEach(location -> blocks.b(location & 0xF, location >> 8 & 0xF, location >> 4 & 0xF, (Object)toI));
                try {
                    Branch_18_Chunk.field_LevelChunkSection_nonEmptyBlockCount.set(section, counts.shortValue());
                }
                catch (final IllegalAccessException exception) {
                    exception.printStackTrace();
                }
            }
        }
    }
    
    @Override
    public Material getMaterial(final int x, final int y, final int z) {
        return this.getBlockData(x, y, z).getMaterial();
    }
    
    @Override
    public void setMaterial(final int x, final int y, final int z, final Material material) {
        this.setBlockData(x, y, z, material.createBlockData());
    }
    
    @Deprecated
    @Override
    public Biome getBiome(final int x, final int z) {
        return this.getBiome(x, 0, z);
    }
    
    @Override
    public Biome getBiome(final int x, final int y, final int z) {
        return CraftBlock.biomeBaseToBiome(this.chunkAccess.biomeRegistry, this.chunkAccess.getNoiseBiome(x, y, z));
    }
    
    @Deprecated
    @Override
    public void setBiome(final int x, final int z, final Biome biome) {
        this.setBiome(x, 0, z, biome);
    }
    
    @Override
    public void setBiome(final int x, final int y, final int z, final Biome biome) {
        this.chunkAccess.setBiome(x, y, z, CraftBlock.biomeToBiomeBase(this.chunkAccess.biomeRegistry, biome));
    }
    
    @Override
    public boolean hasFluid(final int x, final int y, final int z) {
        return !this.getIBlockData(x, y, z).o().c();
    }
    
    @Override
    public boolean isAir(final int x, final int y, final int z) {
        return this.getIBlockData(x, y, z).g();
    }
    
    @Override
    public int getHighestY(final int x, final int z) {
        return this.chunkAccess.a(HeightMap.Type.e, x, z);
    }
    
    public static Status ofStatus(final ChunkStatus chunkStatus) {
        if (chunkStatus == ChunkStatus.c) {
            return Status.EMPTY;
        }
        if (chunkStatus == ChunkStatus.d) {
            return Status.STRUCTURE_STARTS;
        }
        if (chunkStatus == ChunkStatus.e) {
            return Status.STRUCTURE_REFERENCES;
        }
        if (chunkStatus == ChunkStatus.f) {
            return Status.BIOMES;
        }
        if (chunkStatus == ChunkStatus.g) {
            return Status.NOISE;
        }
        if (chunkStatus == ChunkStatus.h) {
            return Status.SURFACE;
        }
        if (chunkStatus == ChunkStatus.i) {
            return Status.CARVERS;
        }
        if (chunkStatus == ChunkStatus.j) {
            return Status.LIQUID_CARVERS;
        }
        if (chunkStatus == ChunkStatus.k) {
            return Status.FEATURES;
        }
        if (chunkStatus == ChunkStatus.l) {
            return Status.LIGHT;
        }
        if (chunkStatus == ChunkStatus.m) {
            return Status.SPAWN;
        }
        if (chunkStatus == ChunkStatus.n) {
            return Status.HEIGHTMAPS;
        }
        if (chunkStatus == ChunkStatus.o) {
            return Status.FULL;
        }
        return Status.EMPTY;
    }
    
    @Override
    public Status getStatus() {
        return ofStatus(this.chunkAccess.j());
    }
    
    static {
        try {
            (Branch_18_Chunk.field_LevelChunkSection_nonEmptyBlockCount = ChunkSection.class.getDeclaredField("f")).setAccessible(true);
        }
        catch (final NoSuchFieldException exception) {
            exception.printStackTrace();
        }
    }
}
