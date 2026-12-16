// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.BlockVector3;

public class SelectionCylinderEvent implements CUIEvent
{
    protected final BlockVector3 pos;
    protected final Vector2 radius;
    
    public SelectionCylinderEvent(final BlockVector3 pos, final Vector2 radius) {
        this.pos = pos;
        this.radius = radius;
    }
    
    @Override
    public String getTypeId() {
        return "cyl";
    }
    
    @Override
    public String[] getParameters() {
        return new String[] { String.valueOf(this.pos.getBlockX()), String.valueOf(this.pos.getBlockY()), String.valueOf(this.pos.getBlockZ()), String.valueOf(this.radius.getX()), String.valueOf(this.radius.getZ()) };
    }
}
