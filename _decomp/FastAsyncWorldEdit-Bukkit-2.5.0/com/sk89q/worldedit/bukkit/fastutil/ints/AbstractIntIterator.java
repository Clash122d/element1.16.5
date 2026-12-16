// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.ints;

public abstract class AbstractIntIterator implements IntIterator
{
    protected AbstractIntIterator() {
    }
    
    @Override
    public final void forEachRemaining(final IntConsumer action) {
        this.forEachRemaining((java.util.function.IntConsumer)action);
    }
}
