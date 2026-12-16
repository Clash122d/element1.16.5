// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.chest;

import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.util.Location;

public interface ChestProtection
{
    boolean isProtected(final Location p0, final LocalPlayer p1);
    
    boolean isProtectedPlacement(final Location p0, final LocalPlayer p1);
    
    boolean isAdjacentChestProtected(final Location p0, final LocalPlayer p1);
    
    default boolean isChest(final BlockType blockType) {
        return blockType == BlockTypes.CHEST || blockType == BlockTypes.DISPENSER || blockType == BlockTypes.FURNACE || blockType == BlockTypes.TRAPPED_CHEST || blockType == BlockTypes.DROPPER;
    }
}
