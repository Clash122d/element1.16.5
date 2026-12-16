// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.block;

import com.sk89q.worldedit.WorldEditException;
import java.util.Map;
import java.util.Locale;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.registry.state.EnumProperty;
import com.sk89q.worldedit.registry.state.BooleanProperty;
import com.sk89q.worldedit.function.LayerFunction;

public class SnowSimulator implements LayerFunction
{
    public static final BooleanProperty snowy;
    private static final EnumProperty slab;
    private static final EnumProperty stair;
    private static final EnumProperty trapdoor;
    private static final BooleanProperty trapdoorOpen;
    private final BlockState ice;
    private final BlockState snow;
    private final BlockState snowBlock;
    private final Property<Integer> snowLayersProperty;
    private final Property<Integer> waterLevelProperty;
    private final Extent extent;
    private final boolean stack;
    private int affected;
    
    public SnowSimulator(final Extent extent, final boolean stack) {
        this.ice = BlockTypes.ICE.getDefaultState();
        this.snow = BlockTypes.SNOW.getDefaultState();
        this.snowBlock = BlockTypes.SNOW_BLOCK.getDefaultState();
        this.snowLayersProperty = BlockTypes.SNOW.getProperty("layers");
        this.waterLevelProperty = BlockTypes.WATER.getProperty("level");
        this.extent = extent;
        this.stack = stack;
        this.affected = 0;
    }
    
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public boolean isGround(final BlockVector3 position) {
        final BlockState block = this.extent.getBlock(position);
        return !block.getBlockType().getMaterial().isAir() && (!this.stack || block.getBlockType() != BlockTypes.SNOW) && (block.getBlockType() == BlockTypes.WATER || block.getBlockType().getMaterial().isMovementBlocker());
    }
    
    @Override
    public boolean apply(final BlockVector3 position, final int depth) throws WorldEditException {
        if (depth > 0) {
            return false;
        }
        final BlockState block = this.extent.getBlock(position);
        if (block.getBlockType() == BlockTypes.WATER) {
            if (block.getState(this.waterLevelProperty) == 0 && this.extent.setBlock(position, this.ice)) {
                ++this.affected;
            }
            return false;
        }
        if (position.getBlockY() == this.extent.getMaximumPoint().getBlockY()) {
            return false;
        }
        final BlockVector3 abovePosition = position.add(0, 1, 0);
        final BlockState above = this.extent.getBlock(abovePosition);
        if (!above.getBlockType().getMaterial().isAir() && (!this.stack || above.getBlockType() != BlockTypes.SNOW)) {
            return false;
        }
        if (!block.getBlockType().getId().toLowerCase(Locale.ROOT).contains("ice") && this.extent.getEmittedLight(abovePosition) > 10) {
            return false;
        }
        if (!block.getBlockType().getMaterial().isFullCube()) {
            final Map<Property<?>, Object> states = block.getStates();
            return (!states.containsKey(SnowSimulator.slab) || !block.getState((Property<String>)SnowSimulator.slab).equalsIgnoreCase("bottom")) && (!states.containsKey(SnowSimulator.trapdoorOpen) || !states.containsKey(SnowSimulator.trapdoor) || (!block.getState((Property<Boolean>)SnowSimulator.trapdoorOpen) && !block.getState((Property<String>)SnowSimulator.trapdoor).equalsIgnoreCase("bottom"))) && (states.containsKey(SnowSimulator.stair) && block.getState((Property<String>)SnowSimulator.stair).equalsIgnoreCase("bottom")) && false;
        }
        if (!block.getBlockType().getId().toLowerCase(Locale.ROOT).contains("ice") && block.getBlockType().getMaterial().isTranslucent()) {
            return false;
        }
        if (this.stack && above.getBlockType() == BlockTypes.SNOW) {
            final int currentHeight = above.getState(this.snowLayersProperty);
            if (!this.snowLayersProperty.getValues().contains(currentHeight + 2)) {
                if (this.extent.setBlock(abovePosition, this.snowBlock)) {
                    if (block.getStates().containsKey(SnowSimulator.snowy)) {
                        this.extent.setBlock(position, block.with((Property<Boolean>)SnowSimulator.snowy, Boolean.valueOf(true)));
                    }
                    ++this.affected;
                }
            }
            else if (this.extent.setBlock(abovePosition, above.with(this.snowLayersProperty, Integer.valueOf(currentHeight + 1)))) {
                if (block.getStates().containsKey(SnowSimulator.snowy)) {
                    this.extent.setBlock(position, block.with((Property<Boolean>)SnowSimulator.snowy, Boolean.valueOf(true)));
                }
                ++this.affected;
            }
            return false;
        }
        if (this.extent.setBlock(abovePosition, this.snow)) {
            if (block.getStates().containsKey(SnowSimulator.snowy)) {
                this.extent.setBlock(position, block.with((Property<Boolean>)SnowSimulator.snowy, Boolean.valueOf(true)));
            }
            ++this.affected;
        }
        return false;
    }
    
    static {
        snowy = (BooleanProperty)BlockTypes.GRASS_BLOCK.getProperty("snowy");
        slab = (EnumProperty)BlockTypes.SANDSTONE_SLAB.getProperty("type");
        stair = (EnumProperty)BlockTypes.SANDSTONE_STAIRS.getProperty("half");
        trapdoor = (EnumProperty)BlockTypes.ACACIA_TRAPDOOR.getProperty("half");
        trapdoorOpen = (BooleanProperty)BlockTypes.ACACIA_TRAPDOOR.getProperty("open");
    }
}
