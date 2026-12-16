// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.command.tool.ResettableTool;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class LineBrush implements Brush, ResettableTool
{
    private final boolean shell;
    private final boolean select;
    private final boolean flat;
    private BlockVector3 pos1;
    
    public LineBrush(final boolean shell, final boolean select, final boolean flat) {
        this.shell = shell;
        this.select = select;
        this.flat = flat;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        if (this.pos1 == null) {
            this.pos1 = position;
            editSession.getActor().print(Caption.of("fawe.worldedit.brush.brush.line.primary", position));
            return;
        }
        editSession.drawLine(pattern, this.pos1, position, size, !this.shell, this.flat);
        editSession.getActor().print(Caption.of("fawe.worldedit.brush.brush.line.secondary", new Object[0]));
        if (!this.select) {
            this.pos1 = null;
        }
        else {
            this.pos1 = position;
        }
    }
    
    @Override
    public boolean reset() {
        this.pos1 = null;
        return true;
    }
}
