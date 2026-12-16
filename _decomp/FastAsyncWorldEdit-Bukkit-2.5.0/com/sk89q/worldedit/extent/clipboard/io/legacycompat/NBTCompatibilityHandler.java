// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockStateHolder;

public interface NBTCompatibilityHandler
{
     <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block);
    
     <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values);
}
