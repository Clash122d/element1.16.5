// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.world.block.BlockTypes;

public class TargetMatcherParser
{
    public TargetMatcher fromInput(String input) throws TargetMatcherParseException {
        input = input.toLowerCase().trim();
        final BlockType blockType = BlockTypes.get(input);
        if (blockType != null) {
            if (blockType.hasItemType()) {
                return new ItemBlockMatcher(blockType);
            }
            return new BlockMatcher(blockType);
        }
        else {
            final ItemType itemType = ItemTypes.get(input);
            if (itemType == null) {
                throw new TargetMatcherParseException("Unknown block or item name: " + input);
            }
            return new ItemMatcher(itemType);
        }
    }
}
