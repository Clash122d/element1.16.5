// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

public abstract class AbstractDoubleSpliterator implements DoubleSpliterator
{
    protected AbstractDoubleSpliterator() {
    }
    
    @Override
    public final boolean tryAdvance(final DoubleConsumer action) {
        return this.tryAdvance((java.util.function.DoubleConsumer)action);
    }
    
    @Override
    public final void forEachRemaining(final DoubleConsumer action) {
        this.forEachRemaining((java.util.function.DoubleConsumer)action);
    }
}
