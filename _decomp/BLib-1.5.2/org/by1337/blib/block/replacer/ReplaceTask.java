// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer;

import java.util.function.Consumer;
import org.bukkit.block.Block;
import java.util.function.Predicate;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.util.Pair;

public interface ReplaceTask
{
    @Nullable
    Pair<Vec3i, ReplaceBlock> next();
    
    boolean isEnd();
    
    int getFlag();
    
    int getUpdateLimit();
    
    @Nullable
    Predicate<Block> getFilter();
    
    @Nullable
    Consumer<Block> getBlockPreReplaceCallBack();
    
    @Nullable
    default Consumer<Block> getBlockBreakCallBack() {
        return this.getBlockPreReplaceCallBack();
    }
    
    void setBlockPreReplaceCallBack(final Consumer<Block> p0);
    
    @Nullable
    Consumer<Block> getBlockPostReplaceCallBack();
    
    void setBlockPostReplaceCallBack(final Consumer<Block> p0);
    
    int getMaxReplacesInTick();
    
    @Nullable
    default BlockReplacer getCustomBlockReplacer() {
        return null;
    }
}
