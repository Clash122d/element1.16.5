// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi;

public interface DuplicationStrategy
{
    boolean areMatch(final Object p0, final Object p1);
    
    Action getAction();
    
    public enum Action
    {
        ERROR, 
        KEEP_ORIGINAL, 
        REPLACE_ORIGINAL;
    }
}
