// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;

public class ScrollRange extends Scroll
{
    public ScrollRange(final BrushTool tool) {
        super(tool);
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        final int max = WorldEdit.getInstance().getConfiguration().maxBrushRadius;
        final int newSize = MathMan.wrap(this.getTool().getRange() + amount, (int)(this.getTool().getSize() + 1.0), max);
        this.getTool().setRange(newSize);
        return true;
    }
}
