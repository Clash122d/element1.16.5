// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface CompositeTracker extends PrimeAmongSecondarySupertypes
{
    void $$_hibernate_setOwner(final String p0, final CompositeOwner p1);
    
    void $$_hibernate_clearOwner(final String p0);
    
    default CompositeTracker asCompositeTracker() {
        return this;
    }
}
