// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history;

import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;

public class UndoContext
{
    private Extent extent;
    
    @Nullable
    public Extent getExtent() {
        return this.extent;
    }
    
    public void setExtent(@Nullable final Extent extent) {
        this.extent = extent;
    }
}
