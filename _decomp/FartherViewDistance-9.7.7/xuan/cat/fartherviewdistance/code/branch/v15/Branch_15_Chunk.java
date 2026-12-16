// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.branch.v15;

import net.minecraft.server.v1_15_R1.Fluid;
import net.minecraft.server.v1_15_R1.ChunkStatus;
import net.minecraft.server.v1_15_R1.HeightMap;
import net.minecraft.server.v1_15_R1.BiomeStorage;
import org.bukkit.craftbukkit.v1_15_R1.block.CraftBlock;
import org.bukkit.block.Biome;
import java.util.ArrayList;
import net.minecraft.server.v1_15_R1.Block;
import net.minecraft.server.v1_15_R1.DataPaletteBlock;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.Material;
import java.util.HashMap;
import org.bukkit.util.Vector;
import java.util.Map;
import org.bukkit.craftbukkit.v1_15_R1.block.data.CraftBlockData;
import org.bukkit.block.data.BlockData;
import net.minecraft.server.v1_15_R1.ChunkSection;
import net.minecraft.server.v1_15_R1.Blocks;
import net.minecraft.server.v1_15_R1.IBlockData;
import net.minecraft.server.v1_15_R1.World;
import net.minecraft.server.v1_15_R1.ProtoChunk;
import net.minecraft.server.v1_15_R1.ChunkEmpty;
import org.bukkit.Chunk;
import xuan.cat.fartherviewdistance.api.branch.BranchNBT;
import java.util.List;
import xuan.cat.fartherviewdistance.api.branch.BranchChunkLight;
import java.lang.reflect.Field;
import net.minecraft.server.v1_15_R1.WorldServer;
import net.minecraft.server.v1_15_R1.IChunkAccess;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;

public final class Branch_15_Chunk implements BranchChunk
{
    private final IChunkAccess chunkAccess;
    private final WorldServer worldServer;
    private static Field field_LevelChunkSection_nonEmptyBlockCount;
    
    public Branch_15_Chunk(final WorldServer worldServer, final IChunkAccess chunkAccess) {
        this.chunkAccess = chunkAccess;
        this.worldServer = worldServer;
    }
    
    @Override
    public BranchNBT toNBT(final BranchChunkLight light, final List<Runnable> asyncRunnable) {
        return new Branch_15_NBT(Branch_15_ChunkRegionLoader.saveChunkQuick(this.worldServer, this.chunkAccess, (Branch_15_ChunkLight)light, asyncRunnable));
    }
    
    @Override
    public Chunk getChunk() {
        final IChunkAccess chunk = this.chunkAccess;
        if (chunk instanceof ChunkEmpty) {
            return ((ChunkEmpty)chunk).bukkitChunk;
        }
        if (chunk instanceof net.minecraft.server.v1_15_R1.Chunk) {
            return ((net.minecraft.server.v1_15_R1.Chunk)chunk).bukkitChunk;
        }
        if (chunk instanceof ProtoChunk) {
            return new net.minecraft.server.v1_15_R1.Chunk((World)this.worldServer, (ProtoChunk)chunk).getBukkitChunk();
        }
        return null;
    }
    
    @Override
    public org.bukkit.World getWorld() {
        return (org.bukkit.World)this.worldServer.getWorld();
    }
    
    public IBlockData getIBlockData(final int x, final int y, final int z) {
        final int indexY = y >> 4;
        final ChunkSection[] chunkSections = this.chunkAccess.getSections();
        if (indexY >= 0 && indexY < chunkSections.length) {
            final ChunkSection chunkSection = chunkSections[indexY];
            if (chunkSection != null && !chunkSection.c()) {
                return chunkSection.getType(x & 0xF, y & 0xF, z & 0xF);
            }
        }
        return Blocks.AIR.getBlockData();
    }
    
    public void setIBlockData(final int x, final int y, final int z, final IBlockData iBlockData) {
        final int indexY = y >> 4;
        final ChunkSection[] chunkSections = this.chunkAccess.getSections();
        if (indexY >= 0 && indexY < chunkSections.length) {
            ChunkSection chunkSection = chunkSections[indexY];
            if (chunkSection == null) {
                final ChunkSection[] array = chunkSections;
                final int n = indexY;
                final ChunkSection chunkSection2 = new ChunkSection(indexY);
                array[n] = chunkSection2;
                chunkSection = chunkSection2;
            }
            chunkSection.setType(x & 0xF, y & 0xF, z & 0xF, iBlockData, false);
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
        return (BlockData)((blockData != null) ? CraftBlockData.fromData(blockData) : CraftBlockData.fromData(Blocks.AIR.getBlockData()));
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
        final int maxHeight = 0;
        final int minHeight = 256;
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
        return this.chunkAccess.getPos().x;
    }
    
    @Override
    public int getZ() {
        return this.chunkAccess.getPos().z;
    }
    
    public static void recalculateBlockCounts(final ChunkSection section) {
        final AtomicInteger counts = new AtomicInteger();
        final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
        final DataPaletteBlock.a<IBlockData> forEachLocation = (DataPaletteBlock.a<IBlockData>)((state, location) -> {
            if (state == null) {
                return;
            }
            if (!state.isAir()) {
                counts.incrementAndGet();
            }
            final Fluid fluid = state.getFluid();
            if (!fluid.isEmpty()) {
                counts.incrementAndGet();
            }
        });
        try {
            blocks.forEachLocation((DataPaletteBlock.a)forEachLocation);
        }
        catch (final NoSuchMethodError noSuchMethodError) {
            blocks.a((DataPaletteBlock.a)forEachLocation);
        }
        try {
            Branch_15_Chunk.field_LevelChunkSection_nonEmptyBlockCount.set(section, counts.shortValue());
        }
        catch (final IllegalAccessException exception) {
            exception.printStackTrace();
        }
    }
    
    @Override
    public void replaceAllMaterial(final BlockData[] target, final BlockData to) {
        final Map<Block, IBlockData> targetMap = new HashMap<Block, IBlockData>();
        for (final BlockData targetData : target) {
            final IBlockData targetState = ((CraftBlockData)targetData).getState();
            targetMap.put(targetState.getBlock(), targetState);
        }
        final IBlockData toI = ((CraftBlockData)to).getState();
        for (final ChunkSection section : this.chunkAccess.getSections()) {
            if (section != null) {
                final AtomicInteger counts = new AtomicInteger();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
                final List<Integer> conversionLocationList = new ArrayList<Integer>();
                final DataPaletteBlock.a<IBlockData> forEachLocation = (DataPaletteBlock.a<IBlockData>)((state, location) -> {
                    if (state == null) {
                        return;
                    }
                    final IBlockData targetState = targetMap.get(state.getBlock());
                    if (targetState != null) {
                        conversionLocationList.add(location);
                        state = toI;
                    }
                    if (!state.isAir()) {
                        counts.incrementAndGet();
                    }
                    final Fluid fluid = state.getFluid();
                    if (!fluid.isEmpty()) {
                        counts.incrementAndGet();
                    }
                });
                try {
                    blocks.forEachLocation((DataPaletteBlock.a)forEachLocation);
                }
                catch (final NoSuchMethodError noSuchMethodError) {
                    blocks.a((DataPaletteBlock.a)forEachLocation);
                }
                conversionLocationList.forEach(location -> blocks.b(location & 0xF, location >> 8 & 0xF, location >> 4 & 0xF, (Object)toI));
                try {
                    Branch_15_Chunk.field_LevelChunkSection_nonEmptyBlockCount.set(section, counts.shortValue());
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
        final BiomeStorage biomeStorage = this.chunkAccess.getBiomeIndex();
        return (biomeStorage != null) ? CraftBlock.biomeBaseToBiome(biomeStorage.getBiome(x, y, z)) : null;
    }
    
    @Deprecated
    @Override
    public void setBiome(final int x, final int z, final Biome biome) {
        this.setBiome(x, 0, z, biome);
    }
    
    @Override
    public void setBiome(final int x, final int y, final int z, final Biome biome) {
        final BiomeStorage biomeStorage = this.chunkAccess.getBiomeIndex();
        if (biomeStorage != null) {
            biomeStorage.setBiome(x, y, z, CraftBlock.biomeToBiomeBase(biome));
        }
    }
    
    @Override
    public boolean hasFluid(final int x, final int y, final int z) {
        return !this.getIBlockData(x, y, z).getFluid().isEmpty();
    }
    
    @Override
    public boolean isAir(final int x, final int y, final int z) {
        return this.getIBlockData(x, y, z).isAir();
    }
    
    @Override
    public int getHighestY(final int x, final int z) {
        return this.chunkAccess.a(HeightMap.Type.MOTION_BLOCKING, x, z);
    }
    
    public static Status ofStatus(final ChunkStatus chunkStatus) {
        if (chunkStatus == ChunkStatus.EMPTY) {
            return Status.EMPTY;
        }
        if (chunkStatus == ChunkStatus.STRUCTURE_STARTS) {
            return Status.STRUCTURE_STARTS;
        }
        if (chunkStatus == ChunkStatus.STRUCTURE_REFERENCES) {
            return Status.STRUCTURE_REFERENCES;
        }
        if (chunkStatus == ChunkStatus.BIOMES) {
            return Status.BIOMES;
        }
        if (chunkStatus == ChunkStatus.NOISE) {
            return Status.NOISE;
        }
        if (chunkStatus == ChunkStatus.SURFACE) {
            return Status.SURFACE;
        }
        if (chunkStatus == ChunkStatus.CARVERS) {
            return Status.CARVERS;
        }
        if (chunkStatus == ChunkStatus.LIQUID_CARVERS) {
            return Status.LIQUID_CARVERS;
        }
        if (chunkStatus == ChunkStatus.FEATURES) {
            return Status.FEATURES;
        }
        if (chunkStatus == ChunkStatus.LIGHT) {
            return Status.LIGHT;
        }
        if (chunkStatus == ChunkStatus.SPAWN) {
            return Status.SPAWN;
        }
        if (chunkStatus == ChunkStatus.HEIGHTMAPS) {
            return Status.HEIGHTMAPS;
        }
        if (chunkStatus == ChunkStatus.FULL) {
            return Status.FULL;
        }
        return Status.EMPTY;
    }
    
    @Override
    public Status getStatus() {
        return ofStatus(this.chunkAccess.getChunkStatus());
    }
    
    static {
        try {
            (Branch_15_Chunk.field_LevelChunkSection_nonEmptyBlockCount = ChunkSection.class.getDeclaredField("nonEmptyBlockCount")).setAccessible(true);
        }
        catch (final NoSuchFieldException exception) {
            exception.printStackTrace();
        }
    }
}
