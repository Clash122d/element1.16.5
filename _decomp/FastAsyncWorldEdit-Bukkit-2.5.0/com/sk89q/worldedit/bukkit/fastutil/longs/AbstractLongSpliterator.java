// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.longs;

public abstract class AbstractLongSpliterator implements LongSpliterator
{
    protected AbstractLongSpliterator() {
    }
    
    @Override
    public final boolean tryAdvance(final LongConsumer action) {
        return this.tryAdvance((java.util.function.LongConsumer)action);
    }
    
    @Override
    public final void forEachRemaining(final LongConsumer action) {
        this.forEachRemaining((java.util.function.LongConsumer)action);
    }
}
