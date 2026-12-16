// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;

public class CylinderBrush implements Brush
{
    private final int height;
    
    public CylinderBrush(final int height) {
        this.height = height;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, Pattern pattern, final double size) throws MaxChangedBlocksException {
        if (pattern == null) {
            pattern = BlockTypes.COBBLESTONE.getDefaultState();
        }
        editSession.makeCylinder(position, pattern, size, size, this.height, true);
    }
}
