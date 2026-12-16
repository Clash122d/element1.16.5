// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.heightmap;

import com.sk89q.worldedit.registry.state.Property;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import com.sk89q.worldedit.world.block.BlockCategories;
import com.sk89q.worldedit.world.block.BlockState;

public enum HeightMapType permits HeightMapType$1, HeightMapType$2, HeightMapType$3, HeightMapType$4
{
    MOTION_BLOCKING {
        @Override
        public boolean includes(final BlockState state) {
            return state.getMaterial().isSolid() || HeightMapType.hasFluid(state);
        }
    }, 
    MOTION_BLOCKING_NO_LEAVES {
        @Override
        public boolean includes(final BlockState state) {
            return (state.getMaterial().isSolid() || HeightMapType.hasFluid(state)) && !HeightMapType.isLeaf(state);
        }
    }, 
    OCEAN_FLOOR {
        @Override
        public boolean includes(final BlockState state) {
            return state.getMaterial().isSolid();
        }
    }, 
    WORLD_SURFACE {
        @Override
        public boolean includes(final BlockState state) {
            return !state.isAir();
        }
    };
    
    private static boolean isLeaf(final BlockState state) {
        return BlockCategories.LEAVES.contains(state);
    }
    
    private static boolean hasFluid(final BlockState state) {
        if (state.getMaterial().isLiquid()) {
            return true;
        }
        if (!state.getBlockType().hasProperty(PropertyKey.WATERLOGGED)) {
            return false;
        }
        final Property<Boolean> waterlogged = state.getBlockType().getProperty(PropertyKey.WATERLOGGED);
        return waterlogged != null && state.getState(waterlogged);
    }
    
    public abstract boolean includes(final BlockState state);
    
    static {
        BlockCategories.LEAVES.getAll();
    }
}
