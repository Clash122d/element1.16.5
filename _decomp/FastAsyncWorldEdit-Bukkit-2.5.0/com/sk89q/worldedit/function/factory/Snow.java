// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.factory;

import com.sk89q.worldedit.function.block.SnowSimulator;
import com.sk89q.worldedit.function.EditContext;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.function.Contextual;

public class Snow implements Contextual<LayerFunction>
{
    private final boolean stack;
    
    public Snow(final boolean stack) {
        this.stack = stack;
    }
    
    @Override
    public LayerFunction createFromContext(final EditContext context) {
        return new SnowSimulator(context.getDestination(), this.stack);
    }
    
    @Override
    public String toString() {
        return "snow" + (this.stack ? " stacker" : "");
    }
}
