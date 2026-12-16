// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.buffer;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Iterator;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.AbstractFlatRegion;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.google.common.base.Preconditions;
import java.util.LinkedHashMap;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.sk89q.worldedit.function.pattern.BiomePattern;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class ForgetfulExtentBuffer extends AbstractDelegateExtent implements Pattern, BiomePattern
{
    private final Map<BlockVector3, BaseBlock> buffer;
    private final Map<BlockVector3, BiomeType> biomeBuffer;
    private final Mask mask;
    private BlockVector3 min;
    private BlockVector3 max;
    
    public ForgetfulExtentBuffer(final Extent delegate) {
        this(delegate, Masks.alwaysTrue());
    }
    
    @Override
    public boolean isQueueEnabled() {
        return true;
    }
    
    public ForgetfulExtentBuffer(final Extent delegate, final Mask mask) {
        super(delegate);
        this.buffer = new LinkedHashMap<BlockVector3, BaseBlock>();
        this.biomeBuffer = new LinkedHashMap<BlockVector3, BiomeType>();
        this.min = null;
        this.max = null;
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        if (this.min == null) {
            this.min = location;
        }
        else {
            this.min = this.min.getMinimum(location);
        }
        if (this.max == null) {
            this.max = location;
        }
        else {
            this.max = this.max.getMaximum(location);
        }
        if (this.mask.test(location)) {
            this.buffer.put(location, block.toBaseBlock());
            return true;
        }
        return this.getExtent().setBlock(location, block);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        if (this.min == null) {
            this.min = position;
        }
        else {
            this.min = this.min.getMinimum(position);
        }
        if (this.max == null) {
            this.max = position;
        }
        else {
            this.max = this.max.getMaximum(position);
        }
        if (this.mask.test(position)) {
            this.biomeBuffer.put(position, biome);
            return true;
        }
        return this.getExtent().setBiome(position, biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        if (this.min == null) {
            this.min = BlockVector3.at(x, y, z);
        }
        else {
            this.min = this.min.getMinimum(BlockVector3.at(x, y, z));
        }
        if (this.max == null) {
            this.max = BlockVector3.at(x, y, z);
        }
        else {
            this.max = this.max.getMaximum(BlockVector3.at(x, y, z));
        }
        final BlockVector3 pos = BlockVector3.at(x, y, z);
        if (this.mask.test(pos)) {
            this.biomeBuffer.put(pos, biome);
            return true;
        }
        return this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 pos) {
        final BaseBlock block = this.buffer.get(pos);
        if (block != null) {
            return block;
        }
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    @Override
    public BiomeType applyBiome(final BlockVector3 pos) {
        final BiomeType biome = this.biomeBuffer.get(pos);
        if (biome != null) {
            return biome;
        }
        return BiomeTypes.OCEAN;
    }
    
    public Region asRegion() {
        return new AbstractFlatRegion(null) {
            @Override
            public BlockVector3 getMinimumPoint() {
                return (ForgetfulExtentBuffer.this.min != null) ? ForgetfulExtentBuffer.this.min : BlockVector3.ZERO;
            }
            
            @Override
            public BlockVector3 getMaximumPoint() {
                return (ForgetfulExtentBuffer.this.max != null) ? ForgetfulExtentBuffer.this.max : BlockVector3.ZERO;
            }
            
            @Override
            public void expand(final BlockVector3... changes) throws RegionOperationException {
                throw new UnsupportedOperationException("Cannot change the size of this region");
            }
            
            @Override
            public void contract(final BlockVector3... changes) throws RegionOperationException {
                throw new UnsupportedOperationException("Cannot change the size of this region");
            }
            
            @Override
            public boolean contains(final BlockVector3 position) {
                return ForgetfulExtentBuffer.this.buffer.containsKey(position);
            }
            
            @Override
            public Iterator<BlockVector3> iterator() {
                return ForgetfulExtentBuffer.this.buffer.keySet().iterator();
            }
            
            @Override
            public Iterable<BlockVector2> asFlatRegion() {
                return ForgetfulExtentBuffer.this.biomeBuffer.keySet().stream().map((Function<? super Object, ?>)BlockVector3::toBlockVector2).collect((Collector<? super Object, ?, Iterable<BlockVector2>>)Collectors.toSet());
            }
        };
    }
}
