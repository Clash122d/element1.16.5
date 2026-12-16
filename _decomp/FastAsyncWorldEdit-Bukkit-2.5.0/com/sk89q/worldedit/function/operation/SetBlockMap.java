// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import java.util.List;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.sk89q.worldedit.extent.Extent;

public class SetBlockMap implements Operation
{
    private final Extent extent;
    private final BlockMap<BaseBlock> blocks;
    
    public SetBlockMap(final Extent extent, final BlockMap<BaseBlock> blocks) {
        this.extent = (Extent)Preconditions.checkNotNull((Object)extent);
        this.blocks = (BlockMap)Preconditions.checkNotNull((Object)blocks);
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        for (final Map.Entry<BlockVector3, BaseBlock> entry : this.blocks.entrySet()) {
            this.extent.setBlock(entry.getKey(), entry.getValue());
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public void addStatusMessages(final List<String> messages) {
    }
}
