// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.history.UndoContext;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.history.change.Change;

public class MutableBiomeChange implements Change
{
    private final MutableBlockVector3 mutable;
    private int from;
    private int to;
    
    public MutableBiomeChange() {
        this.mutable = new MutableBlockVector3();
        this.from = 0;
        this.to = 0;
    }
    
    public void setBiome(final int x, final int y, final int z, final int from, final int to) {
        this.mutable.setComponents(x, y, z);
        this.from = from;
        this.to = to;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        context.getExtent().setBiome(this.mutable, BiomeTypes.get(this.from));
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        context.getExtent().setBiome(this.mutable, BiomeTypes.get(this.to));
    }
}
