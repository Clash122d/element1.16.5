// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.block;

import javax.annotation.Nullable;
import com.sk89q.worldedit.world.block.BlockState;

public final class BlockStateIdAccess
{
    private static final int INVALID_ID = -1;
    
    public static int invalidId() {
        return -1;
    }
    
    public static boolean isValidInternalId(final int internalId) {
        return internalId != -1;
    }
    
    public static int getBlockStateId(final BlockState holder) {
        return holder.getInternalId();
    }
    
    @Nullable
    public static BlockState getBlockStateById(final int id) {
        return BlockState.getFromInternalId(id);
    }
    
    private BlockStateIdAccess() {
    }
}
