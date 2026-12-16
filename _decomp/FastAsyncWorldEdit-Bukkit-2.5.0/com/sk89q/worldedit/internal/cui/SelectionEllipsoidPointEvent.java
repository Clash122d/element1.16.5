// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import com.sk89q.worldedit.math.BlockVector3;

public class SelectionEllipsoidPointEvent implements CUIEvent
{
    protected final int id;
    protected final BlockVector3 pos;
    
    public SelectionEllipsoidPointEvent(final int id, final BlockVector3 pos) {
        this.id = id;
        this.pos = pos;
    }
    
    @Override
    public String getTypeId() {
        return "e";
    }
    
    @Override
    public String[] getParameters() {
        return new String[] { String.valueOf(this.id), String.valueOf(this.pos.getBlockX()), String.valueOf(this.pos.getBlockY()), String.valueOf(this.pos.getBlockZ()) };
    }
}
