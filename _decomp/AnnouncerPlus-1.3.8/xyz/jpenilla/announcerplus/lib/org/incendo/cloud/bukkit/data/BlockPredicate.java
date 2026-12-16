// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data;

import org.bukkit.block.Block;
import java.util.function.Predicate;

public interface BlockPredicate extends Predicate<Block>
{
    BlockPredicate loadChunks();
}
