// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.change;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.history.UndoContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector2;

@Deprecated
public class BiomeChange implements Change
{
    private final BlockVector2 position;
    private final BiomeType previous;
    private final BiomeType current;
    
    public BiomeChange(final BlockVector2 position, final BiomeType previous, final BiomeType current) {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkNotNull((Object)previous);
        Preconditions.checkNotNull((Object)current);
        this.position = position;
        this.previous = previous;
        this.current = current;
    }
    
    public BlockVector2 getPosition() {
        return this.position;
    }
    
    public BiomeType getPrevious() {
        return this.previous;
    }
    
    public BiomeType getCurrent() {
        return this.current;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        ((Extent)Preconditions.checkNotNull((Object)context.getExtent())).setBiome(this.position.toBlockVector3(), this.previous);
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        ((Extent)Preconditions.checkNotNull((Object)context.getExtent())).setBiome(this.position.toBlockVector3(), this.current);
    }
}
