// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

@Deprecated
public class UnknownItemException extends WorldEditException
{
    private final String type;
    
    public UnknownItemException(final String type) {
        this.type = type;
    }
    
    public String getID() {
        return this.type;
    }
}
