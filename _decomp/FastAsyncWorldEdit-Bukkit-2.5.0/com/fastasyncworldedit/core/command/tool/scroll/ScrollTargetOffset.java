// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;

public class ScrollTargetOffset extends Scroll
{
    public ScrollTargetOffset(final BrushTool tool) {
        super(tool);
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        final BrushTool tool = this.getTool();
        tool.setTargetOffset(tool.getTargetOffset() + amount);
        return true;
    }
}
