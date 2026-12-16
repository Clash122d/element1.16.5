// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;

public interface InfoReader extends StreamReader<Integer>
{
    void apply(final int length, final int type) throws IOException;
    
    default void apply(final int i, final Integer value) throws IOException {
        this.apply(i, (int)value);
    }
}
