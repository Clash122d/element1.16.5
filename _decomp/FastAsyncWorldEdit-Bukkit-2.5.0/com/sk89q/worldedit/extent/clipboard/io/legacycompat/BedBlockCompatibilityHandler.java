// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.registry.state.Property;

public class BedBlockCompatibilityHandler implements NBTCompatibilityHandler
{
    private static final Property<Direction> FACING_PROPERTY;
    private static final Property<String> PART_PROPERTY;
    
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return block.getBlockType() == BlockTypes.RED_BED;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        final Tag typeTag = values.get("color");
        if (typeTag instanceof final IntTag intTag) {
            final String bedType = this.convertBedType(intTag.getValue());
            if (bedType != null) {
                final BlockType type = BlockTypes.get("minecraft:" + bedType);
                if (type != null) {
                    BlockState state = type.getDefaultState();
                    final Property<Direction> facingProp = type.getProperty("facing");
                    state = state.with(facingProp, (Direction)block.getState((Property<V>)BedBlockCompatibilityHandler.FACING_PROPERTY));
                    final Property<Boolean> occupiedProp = type.getProperty("occupied");
                    state = state.with(occupiedProp, Boolean.valueOf(false));
                    final Property<String> partProp = type.getProperty("part");
                    state = state.with(partProp, (String)block.getState((Property<V>)BedBlockCompatibilityHandler.PART_PROPERTY));
                    values.remove("color");
                    return state;
                }
            }
        }
        return block;
    }
    
    private String convertBedType(final int oldType) {
        String color = null;
        switch (oldType) {
            case 0: {
                color = "white";
                break;
            }
            case 1: {
                color = "orange";
                break;
            }
            case 2: {
                color = "magenta";
                break;
            }
            case 3: {
                color = "light_blue";
                break;
            }
            case 4: {
                color = "yellow";
                break;
            }
            case 5: {
                color = "lime";
                break;
            }
            case 6: {
                color = "pink";
                break;
            }
            case 7: {
                color = "gray";
                break;
            }
            case 8: {
                color = "light_gray";
                break;
            }
            case 9: {
                color = "cyan";
                break;
            }
            case 10: {
                color = "purple";
                break;
            }
            case 11: {
                color = "blue";
                break;
            }
            case 12: {
                color = "brown";
                break;
            }
            case 13: {
                color = "green";
                break;
            }
            case 14: {
                color = "red";
                break;
            }
            case 15: {
                color = "black";
                break;
            }
            default: {
                return null;
            }
        }
        return color + "_bed";
    }
    
    static {
        Property<Direction> tempFacing;
        Property<String> tempPart;
        try {
            tempFacing = BlockTypes.RED_BED.getProperty("facing");
            tempPart = BlockTypes.RED_BED.getProperty("part");
        }
        catch (final NullPointerException | IllegalArgumentException | ClassCastException e) {
            tempFacing = null;
            tempPart = null;
        }
        FACING_PROPERTY = tempFacing;
        PART_PROPERTY = tempPart;
    }
}
