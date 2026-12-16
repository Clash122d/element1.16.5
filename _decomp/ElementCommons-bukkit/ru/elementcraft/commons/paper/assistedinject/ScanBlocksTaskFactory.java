// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.assistedinject;

import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.world.task.ScanAllBlocksTask;
import org.bukkit.block.Block;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.area.Area;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000b
                                                   \u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\f\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/commons/paper/assistedinject/ScanBlocksTaskFactory;", "", "create", "Lru/elementcraft/commons/paper/world/task/ScanAllBlocksTask;", "area", "Lru/elementcraft/commons/paper/area/Area;", "blocksPerTick", "", "filter", "Lkotlin/Function1;", "Lorg/bukkit/block/Block;", "", "paper" })
public interface ScanBlocksTaskFactory
{
    @NotNull
    ScanAllBlocksTask create(@NotNull final Area area, final int blocksPerTick, @NotNull final Function1<? super Block, Boolean> filter);
    
    default boolean create$lambda$0(final Block it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }
}
