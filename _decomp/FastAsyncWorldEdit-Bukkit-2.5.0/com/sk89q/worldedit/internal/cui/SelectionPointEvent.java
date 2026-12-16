// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import com.sk89q.worldedit.math.BlockVector3;

public class SelectionPointEvent implements CUIEvent
{
    protected final int id;
    protected final BlockVector3 pos;
    protected final long area;
    
    @Deprecated
    public SelectionPointEvent(final int id, final BlockVector3 pos, final int area) {
        this.id = id;
        this.pos = pos;
        this.area = area;
    }
    
    public SelectionPointEvent(final int id, final BlockVector3 pos, final long area) {
        this.id = id;
        this.pos = pos;
        this.area = area;
    }
    
    @Override
    public String getTypeId() {
        return "p";
    }
    
    @Override
    public String[] getParameters() {
        return new String[] { String.valueOf(this.id), String.valueOf(this.pos.getBlockX()), String.valueOf(this.pos.getBlockY()), String.valueOf(this.pos.getBlockZ()), String.valueOf(this.area) };
    }
}
