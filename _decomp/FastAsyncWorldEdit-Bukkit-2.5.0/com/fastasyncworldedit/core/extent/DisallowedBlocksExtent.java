// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.Objects;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Iterator;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.extension.factory.parser.DefaultBlockParser;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.HashSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.FuzzyBlockState;
import com.fastasyncworldedit.core.limit.PropertyRemap;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class DisallowedBlocksExtent extends AbstractDelegateExtent implements IBatchProcessor
{
    private static final BlockState RESERVED;
    private final Set<PropertyRemap<?>> remaps;
    private Set<FuzzyBlockState> blockedStates;
    private Set<String> blockedBlocks;
    
    public DisallowedBlocksExtent(final Extent extent, Set<String> blockedBlocks, final Set<PropertyRemap<?>> remaps) {
        super(extent);
        this.blockedStates = null;
        this.blockedBlocks = null;
        this.remaps = remaps;
        if (blockedBlocks != null && !blockedBlocks.isEmpty()) {
            blockedBlocks = blockedBlocks.stream().map(s -> s.contains(":") ? s.toLowerCase(Locale.ROOT) : ("minecraft:" + s).toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
            this.blockedBlocks = new HashSet<String>();
            for (final String block : blockedBlocks) {
                if (block.indexOf(91) == -1 || block.indexOf(93) == -1) {
                    this.blockedBlocks.add(block);
                }
                else {
                    final String[] properties = block.substring(block.indexOf(91) + 1, block.indexOf(93)).split(",");
                    if (properties.length == 0) {
                        continue;
                    }
                    final BlockType type = BlockTypes.get(block.substring(0, block.indexOf(91)));
                    final Map<Property<?>, Object> values = DefaultBlockParser.parseProperties(type, properties, null, true);
                    if (values == null) {
                        continue;
                    }
                    if (values.isEmpty()) {
                        continue;
                    }
                    if (this.blockedStates == null) {
                        this.blockedStates = new HashSet<FuzzyBlockState>();
                    }
                    this.blockedStates.add(new FuzzyBlockState(type.getDefaultState(), values));
                }
            }
        }
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        if (block instanceof BaseBlock || block instanceof BlockState) {
            final B newBlock = this.checkBlock(block);
            return newBlock.getBlockType() != BlockTypes.__RESERVED__ && super.setBlock(location, newBlock);
        }
        return super.setBlock(location, block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        if (block instanceof BaseBlock || block instanceof BlockState) {
            final B newBlock = this.checkBlock(block);
            return newBlock.getBlockType() != BlockTypes.__RESERVED__ && super.setBlock(x, y, z, newBlock);
        }
        return super.setBlock(x, y, z, block);
    }
    
    private <B extends BlockStateHolder<B>> B checkBlock(B block) {
        if (this.blockedBlocks != null && this.blockedBlocks.contains(block.getBlockType().getId())) {
            return (B)((block instanceof BlockState) ? DisallowedBlocksExtent.RESERVED : DisallowedBlocksExtent.RESERVED.toBaseBlock());
        }
        if (this.blockedStates == null) {
            return block;
        }
        for (final FuzzyBlockState state : this.blockedStates) {
            if (state.equalsFuzzy(block)) {
                return (B)((block instanceof BlockState) ? DisallowedBlocksExtent.RESERVED : DisallowedBlocksExtent.RESERVED.toBaseBlock());
            }
        }
        if (this.remaps == null || this.remaps.isEmpty()) {
            return block;
        }
        for (final PropertyRemap<?> remap : this.remaps) {
            block = remap.apply(block);
        }
        return block;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        if (this.blockedStates == null && this.blockedBlocks == null) {
            return set;
        }
        for (int layer = set.getMinSectionPosition(); layer <= set.getMaxSectionPosition(); ++layer) {
            if (set.hasSection(layer)) {
                final char[] blocks = Objects.requireNonNull(set.loadIfPresent(layer));
            Label_0287:
                for (int i = 0; i < blocks.length; ++i) {
                    final char block = blocks[i];
                    if (block != '\0') {
                        BlockState state = BlockTypesCache.states[block];
                        if (this.blockedBlocks != null && this.blockedBlocks.contains(state.getBlockType().getId())) {
                            blocks[i] = '\0';
                        }
                        else if (this.blockedStates != null) {
                            for (final FuzzyBlockState fuzzy : this.blockedStates) {
                                if (fuzzy.equalsFuzzy(state)) {
                                    blocks[i] = '\0';
                                    continue Label_0287;
                                }
                            }
                            if (this.remaps == null || this.remaps.isEmpty()) {
                                blocks[i] = block;
                            }
                            else {
                                for (final PropertyRemap<?> remap : this.remaps) {
                                    state = remap.apply(state);
                                }
                                blocks[i] = state.getOrdinalChar();
                            }
                        }
                    }
                }
            }
        }
        return set;
    }
    
    @Nullable
    @Override
    public Extent construct(final Extent child) {
        if (this.getExtent() != child) {
            new ExtentTraverser<Extent>(this).setNext(child);
        }
        return this;
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.CHANGING_BLOCKS;
    }
    
    static {
        RESERVED = BlockTypes.__RESERVED__.getDefaultState();
    }
}
