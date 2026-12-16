// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.fastasyncworldedit.core.queue.IChunkGet;

public interface FAWEPlatformAdapterImpl
{
    void sendChunk(final IChunkGet chunk, final int mask, final boolean lighting);
}
