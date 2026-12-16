// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.regions.Region;

public class FaweMask implements IDelegateRegion
{
    private final Region region;
    
    public FaweMask(final Region region) {
        this.region = region;
    }
    
    @Override
    public Region getRegion() {
        return this.region;
    }
    
    public boolean isValid(final Player player, final FaweMaskManager.MaskType type) {
        return false;
    }
    
    @Override
    public Region clone() {
        throw new UnsupportedOperationException("Clone not supported");
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.REMOVING_BLOCKS;
    }
}
