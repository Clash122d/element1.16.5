// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.sk89q.worldedit.function.mask.Mask;

public class ScrollMask extends Scroll
{
    private final Mask[] masks;
    private int index;
    
    public ScrollMask(final BrushTool tool, final Mask... masks) {
        super(tool);
        this.masks = masks;
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        if (this.masks.length > 1) {
            final BrushTool tool = this.getTool();
            final Mask[] masks = this.masks;
            final int n = this.index + amount;
            this.index = n;
            tool.setMask(masks[MathMan.wrap(n, 0, this.masks.length - 1)]);
            return true;
        }
        return false;
    }
}
