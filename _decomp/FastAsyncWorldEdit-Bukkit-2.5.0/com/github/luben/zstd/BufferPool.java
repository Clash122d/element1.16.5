// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import java.nio.ByteBuffer;

public interface BufferPool
{
    ByteBuffer get(final int p0);
    
    void release(final ByteBuffer p0);
}
