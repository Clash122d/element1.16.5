// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.scroll;

import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.sk89q.worldedit.function.pattern.Pattern;

public class ScrollPattern extends Scroll
{
    private final Pattern[] patterns;
    private int index;
    
    public ScrollPattern(final BrushTool tool, final Pattern... patterns) {
        super(tool);
        this.patterns = patterns;
    }
    
    @Override
    public boolean increment(final Player player, final int amount) {
        if (this.patterns.length > 1) {
            final BrushTool tool = this.getTool();
            final Pattern[] patterns = this.patterns;
            final int n = this.index + amount;
            this.index = n;
            tool.setFill(patterns[MathMan.wrap(n, 0, this.patterns.length - 1)]);
            return true;
        }
        return false;
    }
}
