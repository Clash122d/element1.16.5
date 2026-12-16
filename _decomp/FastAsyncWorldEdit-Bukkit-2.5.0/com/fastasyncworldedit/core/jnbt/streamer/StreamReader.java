// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;

public interface StreamReader<T>
{
    void apply(final int i, final T value) throws IOException;
}
