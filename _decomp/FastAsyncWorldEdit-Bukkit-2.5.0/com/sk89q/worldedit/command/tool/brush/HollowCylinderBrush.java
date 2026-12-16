// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;

public class HollowCylinderBrush implements Brush
{
    private final int height;
    private final double thickness;
    
    public HollowCylinderBrush(final int height, final double thickness) {
        this.height = height;
        this.thickness = thickness;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, Pattern pattern, final double size) throws MaxChangedBlocksException {
        if (pattern == null) {
            pattern = BlockTypes.COBBLESTONE.getDefaultState();
        }
        editSession.makeCylinder(position, pattern, size, size, this.height, this.thickness, false);
    }
}
