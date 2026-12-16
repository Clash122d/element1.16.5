// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;

public class FlowerPotCompatibilityHandler implements NBTCompatibilityHandler
{
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return block.getBlockType() == BlockTypes.FLOWER_POT;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        final Tag item = values.get("Item");
        if (item instanceof final StringTag stringTag) {
            final String id = stringTag.getValue();
            if (id.isEmpty()) {
                return BlockTypes.FLOWER_POT.getDefaultState();
            }
            int data = 0;
            final Tag dataTag = values.get("Data");
            if (dataTag instanceof final IntTag intTag) {
                data = intTag.getValue();
            }
            final BlockState newState = this.convertLegacyBlockType(id, data);
            if (newState != null) {
                values.clear();
                return newState;
            }
        }
        return block;
    }
    
    private BlockState convertLegacyBlockType(final String id, final int data) {
        int newId = 0;
        switch (id) {
            case "minecraft:red_flower": {
                newId = 38;
                break;
            }
            case "minecraft:yellow_flower": {
                newId = 37;
                break;
            }
            case "minecraft:sapling": {
                newId = 6;
                break;
            }
            case "minecraft:deadbush":
            case "minecraft:tallgrass": {
                newId = 31;
                break;
            }
        }
        String plantedName = null;
        if (newId == 0 && id.startsWith("minecraft:")) {
            plantedName = id.substring(10);
        }
        else {
            final BlockState plantedWithData = LegacyMapper.getInstance().getBlockFromLegacy(newId, data);
            if (plantedWithData != null) {
                plantedName = plantedWithData.getBlockType().getId().substring(10);
            }
        }
        if (plantedName != null) {
            final BlockType potAndPlanted = BlockTypes.get("minecraft:potted_" + plantedName);
            if (potAndPlanted != null) {
                return potAndPlanted.getDefaultState();
            }
        }
        return null;
    }
}
