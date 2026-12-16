// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

@Deprecated
public class DisallowedItemException extends WorldEditException
{
    private final String type;
    
    public DisallowedItemException(final String type) {
        this.type = type;
    }
    
    public DisallowedItemException(final String type, final String message) {
        super(message);
        this.type = type;
    }
    
    public String getID() {
        return this.type;
    }
}
