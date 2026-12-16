// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.Tag;
import java.util.Collection;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Iterator;
import java.util.Map;
import java.io.IOException;
import com.fastasyncworldedit.core.jnbt.streamer.IntValueReader;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.math.IntTriple;
import java.util.HashMap;
import com.sk89q.worldedit.world.biome.BiomeType;

public class CPUOptimizedClipboard extends LinearClipboard
{
    private BiomeType[] biomes;
    private final char[] states;
    private final HashMap<IntTriple, CompoundTag> nbtMapLoc;
    private final HashMap<Integer, CompoundTag> nbtMapIndex;
    
    public CPUOptimizedClipboard(final Region region) {
        super(region.getDimensions(), region.getMinimumPoint());
        this.biomes = null;
        this.states = new char[this.getVolume()];
        this.nbtMapLoc = new HashMap<IntTriple, CompoundTag>();
        this.nbtMapIndex = new HashMap<Integer, CompoundTag>();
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
            this.biomes = new BiomeType[((this.getHeight() >> 2) + 1) * ((this.getLength() >> 2) + 1) * ((this.getWidth() >> 2) + 1)];
        }
        this.biomes[index] = biome;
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
                        task.applyInt(this.getIndex(x, y, z), this.biomes[this.getBiomeIndex(x, y, z)].getInternalId());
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
        return this.biomes[index];
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.getBiome(this.getBiomeIndex(x, y, z));
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getBiome(this.getBiomeIndex(position.getX(), position.getY(), position.getZ()));
    }
    
    public void convertTilesToIndex() {
        if (this.nbtMapLoc.isEmpty()) {
            return;
        }
        for (final Map.Entry<IntTriple, CompoundTag> entry : this.nbtMapLoc.entrySet()) {
            final IntTriple key = entry.getKey();
            this.setTile(this.getIndex(key.x(), key.y(), key.z()), entry.getValue());
        }
        this.nbtMapLoc.clear();
    }
    
    private CompoundTag getTag(final int index) {
        this.convertTilesToIndex();
        return this.nbtMapIndex.get(index);
    }
    
    public int getBiomeIndex(final int x, final int y, final int z) {
        return (x >> 2) + (y >> 2) * (this.getWidth() >> 2) * (this.getLength() >> 2) + (z >> 2) * (this.getWidth() >> 2);
    }
    
    public int getIndex(final int x, final int y, final int z) {
        return x + y * this.getArea() + z * this.getWidth();
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        final int index = this.getIndex(x, y, z);
        return this.getFullBlock(index);
    }
    
    @Override
    public BaseBlock getFullBlock(final int index) {
        final BlockState block = this.getBlock(index);
        if (block.getMaterial().hasContainer()) {
            final CompoundTag nbt = this.getTag(index);
            if (nbt != null) {
                return block.toBaseBlock(nbt);
            }
        }
        return block.toBaseBlock();
    }
    
    @Override
    public BlockState getBlock(final int index) {
        final char ordinal = this.states[index];
        return BlockState.getFromOrdinal(ordinal);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.getBlock(this.getIndex(x, y, z));
    }
    
    @Override
    public Collection<CompoundTag> getTileEntities() {
        this.convertTilesToIndex();
        this.nbtMapIndex.replaceAll((index, tag) -> {
            final HashMap values = new HashMap<String, Tag>(tag.getValue());
            if (!values.containsKey("x")) {
                final int y = index / this.getArea();
                index -= y * this.getArea();
                final int z = index / this.getWidth();
                final int x = index - z * this.getWidth();
                values.put("x", new IntTag(x));
                values.put("y", new IntTag(y));
                values.put("z", new IntTag(z));
                return new CompoundTag(values);
            }
            else {
                return tag;
            }
        });
        return this.nbtMapIndex.values();
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        this.nbtMapLoc.put(new IntTriple(x, y, z), new CompoundTag(tag.getValue()));
        return true;
    }
    
    private boolean setTile(final int index, final CompoundTag tag) {
        final Map<String, Tag> values = new HashMap<String, Tag>(tag.getValue());
        values.remove("x");
        values.remove("y");
        values.remove("z");
        this.nbtMapIndex.put(index, new CompoundTag(values));
        return true;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        return this.setBlock(this.getIndex(x, y, z), block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int index, final B block) {
        char ordinal = block.getOrdinalChar();
        if (ordinal == '\0') {
            ordinal = '\u0001';
        }
        this.states[index] = ordinal;
        final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
        if (hasNbt) {
            this.setTile(index, block.getNbtData());
        }
        return true;
    }
}
