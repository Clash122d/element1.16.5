// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;

public class ScrollSize extends Scroll
{
    public ScrollSize(final BrushTool tool) {
        super(tool);
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        final int max = WorldEdit.getInstance().getConfiguration().maxRadius;
        final double newSize = Math.max(0.0, Math.min((max == -1) ? 4095.0 : ((double)max), this.getTool().getSize() + amount));
        this.getTool().setSize(newSize);
        return true;
    }
}
