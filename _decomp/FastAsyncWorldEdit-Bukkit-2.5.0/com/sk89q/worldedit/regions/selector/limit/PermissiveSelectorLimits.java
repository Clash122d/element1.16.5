// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.selector.limit;

import java.util.Optional;

public class PermissiveSelectorLimits implements SelectorLimits
{
    private static final PermissiveSelectorLimits INSTANCE;
    
    private PermissiveSelectorLimits() {
    }
    
    @Override
    public Optional<Integer> getPolygonVertexLimit() {
        return Optional.empty();
    }
    
    @Override
    public Optional<Integer> getPolyhedronVertexLimit() {
        return Optional.empty();
    }
    
    public static PermissiveSelectorLimits getInstance() {
        return PermissiveSelectorLimits.INSTANCE;
    }
    
    static {
        INSTANCE = new PermissiveSelectorLimits();
    }
}
