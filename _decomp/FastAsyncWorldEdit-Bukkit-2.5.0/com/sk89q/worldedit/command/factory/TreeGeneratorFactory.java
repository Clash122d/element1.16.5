// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.factory;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.EditContext;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.function.generator.ForestGenerator;
import com.sk89q.worldedit.function.Contextual;

public final class TreeGeneratorFactory implements Contextual<ForestGenerator>
{
    private final TreeGenerator.TreeType type;
    
    public TreeGeneratorFactory(final TreeGenerator.TreeType type) {
        this.type = type;
    }
    
    @Override
    public ForestGenerator createFromContext(final EditContext input) {
        return new ForestGenerator((EditSession)input.getDestination(), this.type);
    }
    
    @Override
    public String toString() {
        return "tree of type " + this.type;
    }
}
