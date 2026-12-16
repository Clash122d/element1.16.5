// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.reorder;

import com.sk89q.worldedit.world.block.BlockCategory;
import com.sk89q.worldedit.world.block.BlockCategories;
import java.util.List;
import java.util.Collection;
import com.sk89q.worldedit.function.operation.OperationQueue;
import com.sk89q.worldedit.function.operation.RunContext;
import com.sk89q.worldedit.function.operation.SetBlockMap;
import java.util.ArrayList;
import com.sk89q.worldedit.function.operation.Operation;
import java.util.Iterator;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.HashMap;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;
import com.sk89q.worldedit.extent.AbstractBufferingExtent;

public class MultiStageReorder extends AbstractBufferingExtent implements ReorderingExtent
{
    private static final Map<BlockType, PlacementPriority> priorityMap;
    private final Map<PlacementPriority, BlockMap<BaseBlock>> stages;
    private boolean enabled;
    
    public MultiStageReorder(final Extent extent) {
        this(extent, true);
    }
    
    public MultiStageReorder(final Extent extent, final boolean enabled) {
        super(extent);
        this.stages = new HashMap<PlacementPriority, BlockMap<BaseBlock>>();
        this.enabled = enabled;
        for (final PlacementPriority priority : PlacementPriority.values()) {
            this.stages.put(priority, BlockMap.createForBaseBlock());
        }
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean commitRequired() {
        return this.enabled;
    }
    
    private <B extends BlockStateHolder<B>> PlacementPriority getPlacementPriority(final B block) {
        return MultiStageReorder.priorityMap.getOrDefault(block.getBlockType(), PlacementPriority.FIRST);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        if (!this.enabled) {
            return this.setDelegateBlock(location, block);
        }
        final BlockState existing = this.getExtent().getBlock(location);
        final PlacementPriority priority = this.getPlacementPriority(block);
        final PlacementPriority srcPriority = this.getPlacementPriority(existing);
        if (srcPriority != PlacementPriority.FIRST) {
            final BaseBlock replacement = ((BlockStateHolder)(block.getBlockType().getMaterial().isAir() ? block : BlockTypes.AIR.getDefaultState())).toBaseBlock();
            switch (srcPriority) {
                case FINAL: {
                    this.stages.get(PlacementPriority.CLEAR_FINAL).put(location, replacement);
                    break;
                }
                case LATE: {
                    this.stages.get(PlacementPriority.CLEAR_LATE).put(location, replacement);
                    break;
                }
                case LAST: {
                    this.stages.get(PlacementPriority.CLEAR_LAST).put(location, replacement);
                    break;
                }
            }
            if (block.getBlockType().getMaterial().isAir()) {
                return !existing.equalsFuzzy(block);
            }
        }
        this.stages.get(priority).put(location, block.toBaseBlock());
        return !existing.equalsFuzzy(block);
    }
    
    @Override
    protected BaseBlock getBufferedFullBlock(final BlockVector3 position) {
        for (final BlockMap<BaseBlock> blocks : this.stages.values()) {
            final BaseBlock baseBlock = blocks.get(position);
            if (baseBlock != null) {
                return baseBlock;
            }
        }
        return null;
    }
    
    public Operation commitBefore() {
        if (!this.commitRequired()) {
            return null;
        }
        final List<Operation> operations = new ArrayList<Operation>();
        for (final PlacementPriority priority : PlacementPriority.values()) {
            final BlockMap<BaseBlock> blocks = this.stages.get(priority);
            operations.add(new SetBlockMap(this.getExtent(), blocks) {
                @Override
                public Operation resume(final RunContext run) throws WorldEditException {
                    final Operation operation = super.resume(run);
                    if (operation == null) {
                        blocks.clear();
                    }
                    return operation;
                }
            });
        }
        return new OperationQueue(operations);
    }
    
    static {
        (priorityMap = new HashMap<BlockType, PlacementPriority>()).put(BlockTypes.WATER, PlacementPriority.LATE);
        MultiStageReorder.priorityMap.put(BlockTypes.LAVA, PlacementPriority.LATE);
        MultiStageReorder.priorityMap.put(BlockTypes.SAND, PlacementPriority.LATE);
        MultiStageReorder.priorityMap.put(BlockTypes.GRAVEL, PlacementPriority.LATE);
        BlockCategories.SAPLINGS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.FLOWER_POTS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.BUTTONS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.ANVIL.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.WOODEN_PRESSURE_PLATES.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        final BlockCategory carpets = BlockCategories.CARPETS;
        carpets.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.WOOL_CARPETS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.RAILS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.BEDS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        BlockCategories.SMALL_FLOWERS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.LAST));
        MultiStageReorder.priorityMap.put(BlockTypes.BLACK_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.BLUE_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.BROWN_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.CYAN_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.GRAY_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.GREEN_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LIGHT_BLUE_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LIGHT_GRAY_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LIME_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.MAGENTA_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.ORANGE_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.PINK_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.PURPLE_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.RED_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.WHITE_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.YELLOW_BED, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.GRASS, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.TALL_GRASS, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.ROSE_BUSH, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.DANDELION, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.BROWN_MUSHROOM, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.RED_MUSHROOM, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.FERN, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LARGE_FERN, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.OXEYE_DAISY, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.AZURE_BLUET, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.TORCH, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.WALL_TORCH, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.FIRE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.REDSTONE_WIRE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.CARROTS, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.POTATOES, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.WHEAT, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.BEETROOTS, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.COCOA, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LADDER, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LEVER, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.REDSTONE_TORCH, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.REDSTONE_WALL_TORCH, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.SNOW, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.NETHER_PORTAL, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.END_PORTAL, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.REPEATER, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.VINE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LILY_PAD, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.NETHER_WART, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.PISTON, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.STICKY_PISTON, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.TRIPWIRE_HOOK, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.TRIPWIRE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.STONE_PRESSURE_PLATE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.HEAVY_WEIGHTED_PRESSURE_PLATE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.LIGHT_WEIGHTED_PRESSURE_PLATE, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.COMPARATOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.IRON_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.ACACIA_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.BIRCH_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.DARK_OAK_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.JUNGLE_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.OAK_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.SPRUCE_TRAPDOOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.DAYLIGHT_DETECTOR, PlacementPriority.LAST);
        MultiStageReorder.priorityMap.put(BlockTypes.CAKE, PlacementPriority.LAST);
        BlockCategories.DOORS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.FINAL));
        BlockCategories.BANNERS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.FINAL));
        BlockCategories.SIGNS.getAll().forEach(type -> MultiStageReorder.priorityMap.put(type, PlacementPriority.FINAL));
        final BlockType sign = BlockTypes.SIGN;
        MultiStageReorder.priorityMap.put(sign, PlacementPriority.FINAL);
        final BlockType wallSign = BlockTypes.WALL_SIGN;
        MultiStageReorder.priorityMap.put(wallSign, PlacementPriority.FINAL);
        MultiStageReorder.priorityMap.put(BlockTypes.CACTUS, PlacementPriority.FINAL);
        MultiStageReorder.priorityMap.put(BlockTypes.SUGAR_CANE, PlacementPriority.FINAL);
        MultiStageReorder.priorityMap.put(BlockTypes.PISTON_HEAD, PlacementPriority.FINAL);
        MultiStageReorder.priorityMap.put(BlockTypes.MOVING_PISTON, PlacementPriority.FINAL);
    }
    
    public enum PlacementPriority
    {
        CLEAR_FINAL, 
        CLEAR_LAST, 
        CLEAR_LATE, 
        FIRST, 
        LATE, 
        LAST, 
        FINAL;
    }
}
