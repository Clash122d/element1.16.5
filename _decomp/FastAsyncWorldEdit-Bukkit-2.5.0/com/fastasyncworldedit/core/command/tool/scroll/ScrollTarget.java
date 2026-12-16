// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.command.tool.TargetMode;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;

public class ScrollTarget extends Scroll
{
    public ScrollTarget(final BrushTool tool) {
        super(tool);
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        final TargetMode mode = this.getTool().getTargetMode();
        final int index = mode.ordinal() + amount;
        final TargetMode[] modes = TargetMode.values();
        final TargetMode newMode = modes[MathMan.wrap(index, 0, modes.length - 1)];
        this.getTool().setTargetMode(newMode);
        return true;
    }
}
