// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

import com.google.common.collect.Maps;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;

public final class SpongeUtil
{
    private static Map<BlockType, Property<Object>> waterloggable;
    
    private SpongeUtil() {
    }
    
    private static boolean isReplacable(final BlockType blockType) {
        return blockType == BlockTypes.WATER || blockType == BlockTypes.SEAGRASS || blockType == BlockTypes.TALL_SEAGRASS || blockType == BlockTypes.KELP_PLANT || blockType == BlockTypes.KELP;
    }
    
    public static void clearSpongeWater(final World world, final int ox, final int oy, final int oz) {
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
        for (int cx = -wcfg.spongeRadius; cx <= wcfg.spongeRadius; ++cx) {
            for (int cy = -wcfg.spongeRadius; cy <= wcfg.spongeRadius; ++cy) {
                for (int cz = -wcfg.spongeRadius; cz <= wcfg.spongeRadius; ++cz) {
                    final BlockVector3 vector = BlockVector3.at(ox + cx, oy + cy, oz + cz);
                    final BaseBlock block = world.getFullBlock(vector);
                    final BlockType blockType = block.getBlockType();
                    if (isReplacable(blockType)) {
                        try {
                            world.setBlock(vector, (BlockStateHolder)BlockTypes.AIR.getDefaultState());
                        }
                        catch (final WorldEditException e) {
                            e.printStackTrace();
                        }
                    }
                    else {
                        final Property<Object> waterloggedProp = SpongeUtil.waterloggable.computeIfAbsent(blockType, bt -> bt.getPropertyMap().get("waterlogged"));
                        if (waterloggedProp != null) {
                            try {
                                world.setBlock(vector, (BlockStateHolder)block.with((Property)waterloggedProp, (Object)false));
                            }
                            catch (final WorldEditException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }
    
    private static void setBlockToWater(final World world, final int ox, final int oy, final int oz) throws WorldEditException {
        final BlockVector3 vector = BlockVector3.at(ox, oy, oz);
        if (world.getBlock(vector).getBlockType().getMaterial().isAir()) {
            world.setBlock(vector, (BlockStateHolder)BlockTypes.WATER.getDefaultState());
        }
    }
    
    public static void addSpongeWater(final World world, final int ox, final int oy, final int oz) {
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
        int cx = ox - wcfg.spongeRadius - 1;
        for (int cy = oy - wcfg.spongeRadius - 1; cy <= oy + wcfg.spongeRadius + 1; ++cy) {
            for (int cz = oz - wcfg.spongeRadius - 1; cz <= oz + wcfg.spongeRadius + 1; ++cz) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx + 1, cy, cz);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        cx = ox + wcfg.spongeRadius + 1;
        for (int cy = oy - wcfg.spongeRadius - 1; cy <= oy + wcfg.spongeRadius + 1; ++cy) {
            for (int cz = oz - wcfg.spongeRadius - 1; cz <= oz + wcfg.spongeRadius + 1; ++cz) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx - 1, cy, cz);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        int cy = oy - wcfg.spongeRadius - 1;
        for (cx = ox - wcfg.spongeRadius - 1; cx <= ox + wcfg.spongeRadius + 1; ++cx) {
            for (int cz = oz - wcfg.spongeRadius - 1; cz <= oz + wcfg.spongeRadius + 1; ++cz) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx, cy + 1, cz);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        cy = oy + wcfg.spongeRadius + 1;
        for (cx = ox - wcfg.spongeRadius - 1; cx <= ox + wcfg.spongeRadius + 1; ++cx) {
            for (int cz = oz - wcfg.spongeRadius - 1; cz <= oz + wcfg.spongeRadius + 1; ++cz) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx, cy - 1, cz);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        int cz = oz - wcfg.spongeRadius - 1;
        for (cx = ox - wcfg.spongeRadius - 1; cx <= ox + wcfg.spongeRadius + 1; ++cx) {
            for (cy = oy - wcfg.spongeRadius - 1; cy <= oy + wcfg.spongeRadius + 1; ++cy) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx, cy, cz + 1);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        cz = oz + wcfg.spongeRadius + 1;
        for (cx = ox - wcfg.spongeRadius - 1; cx <= ox + wcfg.spongeRadius + 1; ++cx) {
            for (cy = oy - wcfg.spongeRadius - 1; cy <= oy + wcfg.spongeRadius + 1; ++cy) {
                final BlockVector3 vector = BlockVector3.at(cx, cy, cz);
                if (isReplacable(world.getBlock(vector).getBlockType())) {
                    try {
                        setBlockToWater(world, cx, cy, cz - 1);
                    }
                    catch (final WorldEditException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    static {
        SpongeUtil.waterloggable = Maps.newHashMap();
    }
}
