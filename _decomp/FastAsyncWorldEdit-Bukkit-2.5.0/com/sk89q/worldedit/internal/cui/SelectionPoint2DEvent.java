// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.BlockVector2;

public class SelectionPoint2DEvent implements CUIEvent
{
    protected final int id;
    protected final int blockX;
    protected final int blockZ;
    protected final long area;
    
    @Deprecated
    public SelectionPoint2DEvent(final int id, final BlockVector2 pos, final int area) {
        this.id = id;
        this.blockX = pos.getX();
        this.blockZ = pos.getZ();
        this.area = area;
    }
    
    @Deprecated
    public SelectionPoint2DEvent(final int id, final BlockVector3 pos, final int area) {
        this.id = id;
        this.blockX = pos.getX();
        this.blockZ = pos.getZ();
        this.area = area;
    }
    
    public SelectionPoint2DEvent(final int id, final BlockVector2 pos, final long area) {
        this.id = id;
        this.blockX = pos.getX();
        this.blockZ = pos.getZ();
        this.area = area;
    }
    
    public SelectionPoint2DEvent(final int id, final BlockVector3 pos, final long area) {
        this.id = id;
        this.blockX = pos.getX();
        this.blockZ = pos.getZ();
        this.area = area;
    }
    
    @Override
    public String getTypeId() {
        return "p2";
    }
    
    @Override
    public String[] getParameters() {
        return new String[] { String.valueOf(this.id), String.valueOf(this.blockX), String.valueOf(this.blockZ), String.valueOf(this.area) };
    }
}
