// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.change;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;

public interface Change
{
    void undo(final UndoContext context) throws WorldEditException;
    
    void redo(final UndoContext context) throws WorldEditException;
}
