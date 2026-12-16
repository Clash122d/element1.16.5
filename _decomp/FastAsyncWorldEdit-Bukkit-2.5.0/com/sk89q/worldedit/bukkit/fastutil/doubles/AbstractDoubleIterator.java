// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.doubles;

public abstract class AbstractDoubleIterator implements DoubleIterator
{
    protected AbstractDoubleIterator() {
    }
    
    @Override
    public final void forEachRemaining(final DoubleConsumer action) {
        this.forEachRemaining((java.util.function.DoubleConsumer)action);
    }
}
