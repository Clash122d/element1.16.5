// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import java.util.HashMap;
import java.util.Map;

public enum RelightMode
{
    NONE(0), 
    OPTIMAL(1), 
    ALL(2);
    
    private static final Map<Integer, RelightMode> map;
    private final int mode;
    
    private RelightMode(final int mode) {
        this.mode = mode;
    }
    
    public static RelightMode valueOf(final int mode) {
        return RelightMode.map.get(mode);
    }
    
    public int getMode() {
        return this.mode;
    }
    
    static {
        map = new HashMap<Integer, RelightMode>();
        for (final RelightMode mode : values()) {
            RelightMode.map.put(mode.mode, mode);
        }
    }
}
