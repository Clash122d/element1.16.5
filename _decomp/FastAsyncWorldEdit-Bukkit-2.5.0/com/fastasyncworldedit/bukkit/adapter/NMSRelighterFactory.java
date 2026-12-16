// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.extent.processor.lighting.NMSRelighter;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;

public class NMSRelighterFactory implements RelighterFactory
{
    @Nonnull
    @Override
    public Relighter createRelighter(final RelightMode relightMode, final World world, final IQueueExtent<IQueueChunk> queue) {
        return new NMSRelighter(queue, (relightMode != null) ? relightMode : RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
    }
}
