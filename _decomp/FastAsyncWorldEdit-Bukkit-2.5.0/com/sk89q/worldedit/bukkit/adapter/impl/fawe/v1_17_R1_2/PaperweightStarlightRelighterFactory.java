// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2;

import javax.annotation.Nonnull;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import com.fastasyncworldedit.core.extent.processor.lighting.NullRelighter;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;

public class PaperweightStarlightRelighterFactory implements RelighterFactory
{
    @Nonnull
    @Override
    public Relighter createRelighter(final RelightMode relightMode, final World world, final IQueueExtent<IQueueChunk> queue) {
        final org.bukkit.World w = Bukkit.getWorld(world.getName());
        if (w == null) {
            return NullRelighter.INSTANCE;
        }
        return new PaperweightStarlightRelighter(((CraftWorld)w).getHandle(), queue);
    }
}
