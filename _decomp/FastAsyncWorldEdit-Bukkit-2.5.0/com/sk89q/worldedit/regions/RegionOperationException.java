// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class RegionOperationException extends WorldEditException
{
    @Deprecated
    public RegionOperationException(final String msg) {
        super(msg);
    }
    
    public RegionOperationException(final Component msg) {
        super(msg);
    }
}
