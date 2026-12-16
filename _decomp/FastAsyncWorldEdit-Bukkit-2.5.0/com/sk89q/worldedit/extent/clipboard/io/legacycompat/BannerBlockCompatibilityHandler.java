// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.List;
import com.sk89q.jnbt.CompoundTagBuilder;
import com.sk89q.jnbt.CompoundTag;
import java.util.ArrayList;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.registry.state.Property;

public class BannerBlockCompatibilityHandler implements NBTCompatibilityHandler
{
    private static final Property<Direction> FacingProperty;
    private static final Property<Integer> RotationProperty;
    
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return block.getBlockType() == BlockTypes.WHITE_BANNER || block.getBlockType() == BlockTypes.WHITE_WALL_BANNER;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        final Tag typeTag = values.get("Base");
        if (typeTag instanceof IntTag) {
            final boolean isWall = block.getBlockType() == BlockTypes.WHITE_WALL_BANNER;
            final String bannerType = convertBannerType(((IntTag)typeTag).getValue(), isWall);
            if (bannerType != null) {
                final BlockType type = BlockTypes.get("minecraft:" + bannerType);
                if (type != null) {
                    BlockState state = type.getDefaultState();
                    if (isWall) {
                        final Property<Direction> facingProp = type.getProperty("facing");
                        state = state.with(facingProp, (Direction)block.getState((Property<V>)BannerBlockCompatibilityHandler.FacingProperty));
                    }
                    else {
                        final Property<Integer> rotationProp = type.getProperty("rotation");
                        state = state.with(rotationProp, (Integer)block.getState((Property<V>)BannerBlockCompatibilityHandler.RotationProperty));
                    }
                    values.remove("Base");
                    final Tag patternsTag = values.get("Patterns");
                    if (patternsTag instanceof ListTag) {
                        final List<Tag> tempList = new ArrayList<Tag>();
                        for (final Tag pattern : ((ListTag)patternsTag).getValue()) {
                            if (pattern instanceof final CompoundTag compoundTag) {
                                final Map<String, Tag> patternMap = compoundTag.getValue();
                                final Tag colorTag = patternMap.get("Color");
                                final CompoundTagBuilder builder = CompoundTagBuilder.create();
                                builder.putAll(patternMap);
                                if (colorTag instanceof final IntTag intTag) {
                                    builder.putInt("Color", 15 - intTag.getValue());
                                }
                                tempList.add(builder.build());
                            }
                            else {
                                tempList.add(pattern);
                            }
                        }
                        values.put("Patterns", new ListTag(((ListTag)patternsTag).getType(), tempList));
                    }
                    return state;
                }
            }
        }
        return block;
    }
    
    private static String convertBannerType(final int oldType, final boolean isWall) {
        String color = null;
        switch (oldType) {
            case 0: {
                color = "black";
                break;
            }
            case 1: {
                color = "red";
                break;
            }
            case 2: {
                color = "green";
                break;
            }
            case 3: {
                color = "brown";
                break;
            }
            case 4: {
                color = "blue";
                break;
            }
            case 5: {
                color = "purple";
                break;
            }
            case 6: {
                color = "cyan";
                break;
            }
            case 7: {
                color = "light_gray";
                break;
            }
            case 8: {
                color = "gray";
                break;
            }
            case 9: {
                color = "pink";
                break;
            }
            case 10: {
                color = "lime";
                break;
            }
            case 11: {
                color = "yellow";
                break;
            }
            case 12: {
                color = "light_blue";
                break;
            }
            case 13: {
                color = "magenta";
                break;
            }
            case 14: {
                color = "orange";
                break;
            }
            case 15: {
                color = "white";
                break;
            }
            default: {
                return null;
            }
        }
        return color + (isWall ? "_wall_banner" : "_banner");
    }
    
    static {
        Property<Direction> tempFacing;
        Property<Integer> tempRotation;
        try {
            tempFacing = BlockTypes.WHITE_WALL_BANNER.getProperty("facing");
            tempRotation = BlockTypes.WHITE_BANNER.getProperty("rotation");
        }
        catch (final NullPointerException | IllegalArgumentException | ClassCastException e) {
            tempFacing = null;
            tempRotation = null;
        }
        FacingProperty = tempFacing;
        RotationProperty = tempRotation;
    }
}
