// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;

public interface ValueReader<T> extends StreamReader<T>
{
    void apply(final int index, final T value) throws IOException;
    
    default void applyInt(final int index, final int value) throws IOException {
        this.apply(index, value);
    }
    
    default void applyLong(final int index, final long value) throws IOException {
        this.apply(index, value);
    }
    
    default void applyFloat(final int index, final float value) throws IOException {
        this.apply(index, value);
    }
    
    default void applyDouble(final int index, final double value) throws IOException {
        this.apply(index, value);
    }
}
