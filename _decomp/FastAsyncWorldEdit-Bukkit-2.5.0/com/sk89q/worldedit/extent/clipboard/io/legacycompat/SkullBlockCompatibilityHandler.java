// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.jnbt.ByteTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.registry.state.Property;

public class SkullBlockCompatibilityHandler implements NBTCompatibilityHandler
{
    private static final Property<Direction> FacingProperty;
    
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return block.getBlockType() == BlockTypes.SKELETON_SKULL || block.getBlockType() == BlockTypes.SKELETON_WALL_SKULL;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        final boolean isWall = block.getBlockType() == BlockTypes.SKELETON_WALL_SKULL;
        final Tag typeTag = values.get("SkullType");
        if (typeTag instanceof final ByteTag byteTag) {
            final String skullType = this.convertSkullType(byteTag.getValue(), isWall);
            if (skullType != null) {
                final BlockType type = BlockTypes.get("minecraft:" + skullType);
                if (type != null) {
                    BlockState state = type.getDefaultState();
                    if (isWall) {
                        final Property<Direction> newProp = type.getProperty("facing");
                        state = state.with(newProp, (Direction)block.getState((Property<V>)SkullBlockCompatibilityHandler.FacingProperty));
                    }
                    else {
                        final Tag rotTag = values.get("Rot");
                        if (rotTag instanceof ByteTag) {
                            final Property<Integer> newProp2 = type.getProperty("rotation");
                            state = state.with(newProp2, Integer.valueOf((int)((ByteTag)rotTag).getValue()));
                        }
                    }
                    values.remove("SkullType");
                    values.remove("Rot");
                    return state;
                }
            }
        }
        return block;
    }
    
    private String convertSkullType(final Byte oldType, final boolean isWall) {
        switch (oldType) {
            case 0: {
                return isWall ? "skeleton_wall_skull" : "skeleton_skull";
            }
            case 1: {
                return isWall ? "wither_skeleton_wall_skull" : "wither_skeleton_skull";
            }
            case 2: {
                return isWall ? "zombie_wall_head" : "zombie_head";
            }
            case 3: {
                return isWall ? "player_wall_head" : "player_head";
            }
            case 4: {
                return isWall ? "creeper_wall_head" : "creeper_head";
            }
            case 5: {
                return isWall ? "dragon_wall_head" : "dragon_head";
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        Property<Direction> tempFacing;
        try {
            tempFacing = BlockTypes.SKELETON_WALL_SKULL.getProperty("facing");
        }
        catch (final NullPointerException | IllegalArgumentException | ClassCastException e) {
            tempFacing = null;
        }
        FacingProperty = tempFacing;
    }
}
