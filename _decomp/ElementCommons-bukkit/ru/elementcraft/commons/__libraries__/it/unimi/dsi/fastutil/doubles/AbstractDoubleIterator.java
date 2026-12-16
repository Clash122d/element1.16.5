// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

public abstract class AbstractDoubleIterator implements DoubleIterator
{
    protected AbstractDoubleIterator() {
    }
    
    @Override
    public final void forEachRemaining(final DoubleConsumer action) {
        this.forEachRemaining((java.util.function.DoubleConsumer)action);
    }
}
