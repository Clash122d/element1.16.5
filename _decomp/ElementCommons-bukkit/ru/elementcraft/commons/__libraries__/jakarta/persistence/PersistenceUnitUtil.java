// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface PersistenceUnitUtil extends PersistenceUtil
{
    boolean isLoaded(final Object p0, final String p1);
    
    boolean isLoaded(final Object p0);
    
    Object getIdentifier(final Object p0);
}
