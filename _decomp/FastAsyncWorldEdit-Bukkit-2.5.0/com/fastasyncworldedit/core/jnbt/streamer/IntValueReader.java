// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;

public interface IntValueReader extends ValueReader<Integer>
{
    void applyInt(final int index, final int value) throws IOException;
    
    default void apply(final int index, final Integer value) throws IOException {
        this.applyInt(index, value);
    }
}
