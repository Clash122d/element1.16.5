// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;

public interface LongValueReader extends ValueReader<Long>
{
    void applyLong(final int index, final long value) throws IOException;
    
    default void apply(final int index, final Long value) throws IOException {
        this.applyLong(index, value);
    }
}
