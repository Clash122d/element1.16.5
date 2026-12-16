// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

public abstract class AbstractIntSpliterator implements IntSpliterator
{
    protected AbstractIntSpliterator() {
    }
    
    @Override
    public final boolean tryAdvance(final IntConsumer action) {
        return this.tryAdvance((java.util.function.IntConsumer)action);
    }
    
    @Override
    public final void forEachRemaining(final IntConsumer action) {
        this.forEachRemaining((java.util.function.IntConsumer)action);
    }
}
