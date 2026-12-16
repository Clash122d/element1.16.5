// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

public class RaiseBrush extends ErodeBrush
{
    public RaiseBrush() {
        this(6, 0, 1, 1);
    }
    
    public RaiseBrush(final int erodeFaces, final int erodeRec, final int fillFaces, final int fillRec) {
        super(erodeFaces, erodeRec, fillFaces, fillRec);
    }
}
