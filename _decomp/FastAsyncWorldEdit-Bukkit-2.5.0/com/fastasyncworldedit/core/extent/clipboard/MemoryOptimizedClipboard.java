// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.Tag;
import java.util.Iterator;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Collection;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import java.io.IOException;
import com.fastasyncworldedit.core.jnbt.streamer.IntValueReader;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.math.IntTriple;
import java.util.HashMap;

public class MemoryOptimizedClipboard extends LinearClipboard
{
    private static final int BLOCK_SIZE = 2097152;
    private static final int BLOCK_MASK = 1048575;
    private static final int BLOCK_SHIFT = 20;
    private final byte[][] states;
    private final byte[] buffer;
    private byte[] biomes;
    private final HashMap<IntTriple, CompoundTag> nbtMap;
    private int lastOrdinalsI;
    private byte[] lastOrdinals;
    private boolean saveOrdinals;
    private final int compressionLevel;
    private int lastI;
    private int lastIMin;
    private int lastIMax;
    
    public MemoryOptimizedClipboard(final Region region) {
        this(region, Settings.settings().CLIPBOARD.COMPRESSION_LEVEL);
    }
    
    public MemoryOptimizedClipboard(final Region region, final int compressionLevel) {
        super(region.getDimensions(), region.getMinimumPoint());
        this.buffer = new byte[MainUtil.getMaxCompressedLength(2097152)];
        this.biomes = null;
        this.lastOrdinalsI = -1;
        this.saveOrdinals = false;
        this.states = new byte[1 + (this.getVolume() >> 20)][];
        this.nbtMap = new HashMap<IntTriple, CompoundTag>();
        this.compressionLevel = compressionLevel;
    }
    
    @Override
    public boolean hasBiomes() {
        return this.biomes != null;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.setBiome(position.getX(), position.getY(), position.getZ(), biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        this.setBiome(this.getBiomeIndex(x, y, z), biome);
        return true;
    }
    
    @Override
    public void setBiome(final int index, final BiomeType biome) {
        if (this.biomes == null) {
            this.biomes = new byte[((this.getHeight() >> 2) + 1) * ((this.getLength() >> 2) + 1) * ((this.getWidth() >> 2) + 1)];
        }
        this.biomes[index] = (byte)biome.getInternalId();
    }
    
    @Override
    public void streamBiomes(final IntValueReader task) {
        if (!this.hasBiomes()) {
            return;
        }
        try {
            for (int y = 0; y < this.getHeight(); ++y) {
                for (int z = 0; z < this.getLength(); ++z) {
                    for (int x = 0; x < this.getWidth(); ++x) {
                        task.applyInt(this.getIndex(x, y, z), this.biomes[this.getBiomeIndex(x, y, z)] & 0xFF);
                    }
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public BiomeType getBiome(final int index) {
        if (!this.hasBiomes()) {
            return null;
        }
        return BiomeTypes.get(this.biomes[index]);
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.getBiome(this.getBiomeIndex(x, y, z));
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getBiome(this.getBiomeIndex(position.getX(), position.getY(), position.getZ()));
    }
    
    private int getOrdinal(final int index) {
        final int i = index >> 20;
        final int li = (index & 0xFFFFF) << 1;
        if (i != this.lastOrdinalsI) {
            this.saveOrdinals();
            final byte[][] states = this.states;
            final int lastOrdinalsI = i;
            this.lastOrdinalsI = lastOrdinalsI;
            final byte[] compressed = states[lastOrdinalsI];
            if (compressed == null) {
                this.lastOrdinals = null;
                return 0;
            }
            this.lastOrdinals = MainUtil.decompress(compressed, this.lastOrdinals, 2097152, this.compressionLevel);
        }
        if (this.lastOrdinals == null) {
            return 0;
        }
        return ((this.lastOrdinals[li] & 0xFF) << 8) + (this.lastOrdinals[li + 1] & 0xFF);
    }
    
    private void saveOrdinals() {
        if (this.saveOrdinals && this.lastOrdinals != null) {
            this.states[this.lastOrdinalsI] = MainUtil.compress(this.lastOrdinals, this.buffer, this.compressionLevel);
        }
        this.saveOrdinals = false;
    }
    
    private int getLocalIndex(final int index) {
        if (index < this.lastIMin || index > this.lastIMax) {
            this.lastI = index >> 20;
            this.lastIMin = this.lastI << 20;
            this.lastIMax = this.lastIMin + 1048575;
        }
        return this.lastI;
    }
    
    private void setOrdinal(final int index, final int v) {
        final int i = this.getLocalIndex(index);
        if (i != this.lastOrdinalsI) {
            this.saveOrdinals();
            final byte[][] states = this.states;
            final int lastOrdinalsI = i;
            this.lastOrdinalsI = lastOrdinalsI;
            final byte[] compressed = states[lastOrdinalsI];
            if (compressed != null) {
                this.lastOrdinals = MainUtil.decompress(compressed, this.lastOrdinals, 2097152, this.compressionLevel);
            }
            else {
                this.lastOrdinals = null;
            }
        }
        if (this.lastOrdinals == null) {
            final BlockType bt = BlockTypes.getFromStateOrdinal(v);
            if (bt.getMaterial().isAir()) {
                return;
            }
            this.lastOrdinals = new byte[2097152];
        }
        final int li = (index & 0xFFFFF) << 1;
        this.lastOrdinals[li] = (byte)(v >>> 8 & 0xFF);
        this.lastOrdinals[li + 1] = (byte)(v & 0xFF);
        this.saveOrdinals = true;
    }
    
    @Override
    public Collection<CompoundTag> getTileEntities() {
        return this.nbtMap.values();
    }
    
    public int getIndex(final int x, final int y, final int z) {
        return x + y * this.getArea() + z * this.getWidth();
    }
    
    public int getBiomeIndex(final int x, final int y, final int z) {
        return (x >> 2) + (y >> 2) * (this.getWidth() >> 2) * (this.getLength() >> 2) + (z >> 2) * (this.getWidth() >> 2);
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        final int index = this.getIndex(x, y, z);
        return this.getFullBlock(index);
    }
    
    private BaseBlock toBaseBlock(final BlockState state, final int i) {
        if (state.getMaterial().hasContainer() && !this.nbtMap.isEmpty()) {
            CompoundTag nbt;
            if (this.nbtMap.size() < 4) {
                nbt = null;
                for (final Map.Entry<IntTriple, CompoundTag> entry : this.nbtMap.entrySet()) {
                    final IntTriple trio = entry.getKey();
                    final int index = this.getIndex(trio.x(), trio.y(), trio.z());
                    if (index == i) {
                        nbt = entry.getValue();
                        break;
                    }
                }
            }
            else {
                final int y = i / this.getArea();
                final int newI = i - y * this.getArea();
                final int z = newI / this.getWidth();
                final int x = newI - z * this.getWidth();
                nbt = this.nbtMap.get(new IntTriple(x, y, z));
            }
            return state.toBaseBlock(nbt);
        }
        return state.toBaseBlock();
    }
    
    @Override
    public BaseBlock getFullBlock(final int index) {
        return this.toBaseBlock(this.getBlock(index), index);
    }
    
    @Override
    public BlockState getBlock(final int index) {
        final int combinedID = this.getOrdinal(index);
        return BlockState.getFromOrdinal(combinedID);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.getBlock(this.getIndex(x, y, z));
    }
    
    public int size() {
        this.saveOrdinals();
        int total = 0;
        for (final byte[] array : this.states) {
            if (array != null) {
                total += array.length;
            }
        }
        return total;
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        final Map<String, Tag> values = new HashMap<String, Tag>(tag.getValue());
        values.put("x", new IntTag(x));
        values.put("y", new IntTag(y));
        values.put("z", new IntTag(z));
        this.nbtMap.put(new IntTriple(x, y, z), new CompoundTag(values));
        return true;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        return this.setBlock(this.getIndex(x, y, z), block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int index, final B block) {
        int ordinal = block.getOrdinal();
        if (ordinal == 0) {
            ordinal = 1;
        }
        this.setOrdinal(index, ordinal);
        final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
        if (hasNbt) {
            final int y = index / this.getArea();
            final int newI = index - y * this.getArea();
            final int z = newI / this.getWidth();
            final int x = newI - z * this.getWidth();
            this.setTile(x, y, z, block.getNbtData());
        }
        return true;
    }
}
