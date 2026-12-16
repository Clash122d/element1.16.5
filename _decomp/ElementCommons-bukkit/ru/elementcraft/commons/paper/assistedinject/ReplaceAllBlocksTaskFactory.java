// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.assistedinject;

import ru.elementcraft.commons.paper.world.task.ReplaceAllBlocksTask;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import java.util.Collection;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006	\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/commons/paper/assistedinject/ReplaceAllBlocksTaskFactory;", "", "create", "Lru/elementcraft/commons/paper/world/task/ReplaceAllBlocksTask;", "blocks", "", "Lru/elementcraft/commons/paper/world/wrapper/BlockInformation;", "blocksPerTick", "", "paper" })
public interface ReplaceAllBlocksTaskFactory
{
    @NotNull
    ReplaceAllBlocksTask create(@NotNull final Collection<BlockInformation> blocks, final int blocksPerTick);
}
