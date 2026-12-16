// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.source;

public interface Source
{
    Type getType();
    
    public enum Type
    {
        ENTITY, 
        UNKNOWN;
    }
}
