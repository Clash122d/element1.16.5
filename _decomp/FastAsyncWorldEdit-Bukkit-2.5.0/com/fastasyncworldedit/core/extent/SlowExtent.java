// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class SlowExtent extends AbstractDelegateExtent
{
    private final long THRESHOLD = 50000000L;
    private final long nanos;
    private long increment;
    
    public SlowExtent(final Extent extent, final long nanos) {
        super(extent);
        this.nanos = nanos;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        this.delay();
        return super.setBlock(x, y, z, block);
    }
    
    public void delay() {
        this.increment += this.nanos;
        if (this.increment >= 50000000L) {
            final long wait = this.increment / 1000000L;
            if (!Fawe.isMainThread()) {
                try {
                    Thread.sleep(wait);
                }
                catch (final InterruptedException e) {
                    e.printStackTrace();
                }
            }
            this.increment -= wait * 1000000L;
        }
    }
}
