// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.longs;

public abstract class AbstractLongIterator implements LongIterator
{
    protected AbstractLongIterator() {
    }
    
    @Override
    public final void forEachRemaining(final LongConsumer action) {
        this.forEachRemaining((java.util.function.LongConsumer)action);
    }
}
