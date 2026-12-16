// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class SplatterBrushMask extends AbstractExtentMask
{
    private final BlockVector3 position;
    private final int size2;
    private final Mask surface;
    private final LocalBlockVectorSet placed;
    
    public SplatterBrushMask(final EditSession editSession, final BlockVector3 position, final int size2, final Mask surface, final LocalBlockVectorSet placed) {
        super(editSession);
        this.position = position;
        this.size2 = size2;
        this.surface = surface;
        this.placed = placed;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(vector);
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final double dist = vector.distanceSq(this.position);
        synchronized (this.placed) {
            if (dist < this.size2 && !this.placed.contains(vector) && ThreadLocalRandom.current().nextInt(5) < 2 && this.surface.test(vector)) {
                this.placed.add(vector);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Mask copy() {
        return this;
    }
}
