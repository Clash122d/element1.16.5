// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.sk89q.worldedit.world.World;

@FunctionalInterface
public interface RelighterFactory
{
    @Nonnull
    Relighter createRelighter(final RelightMode relightMode, final World world, final IQueueExtent<IQueueChunk> queue);
}
