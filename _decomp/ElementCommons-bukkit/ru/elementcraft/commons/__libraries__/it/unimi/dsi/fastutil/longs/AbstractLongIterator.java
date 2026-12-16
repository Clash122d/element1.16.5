// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

public abstract class AbstractLongIterator implements LongIterator
{
    protected AbstractLongIterator() {
    }
    
    @Override
    public final void forEachRemaining(final LongConsumer action) {
        this.forEachRemaining((java.util.function.LongConsumer)action);
    }
}
