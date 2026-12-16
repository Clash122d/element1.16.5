// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface EntityEntryExtraState
{
    void addExtraState(final EntityEntryExtraState p0);
    
     <T extends EntityEntryExtraState> T getExtraState(final Class<T> p0);
}
