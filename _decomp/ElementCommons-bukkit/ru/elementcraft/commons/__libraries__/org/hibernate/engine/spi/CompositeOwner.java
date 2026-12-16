// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface CompositeOwner extends PrimeAmongSecondarySupertypes
{
    void $$_hibernate_trackChange(final String p0);
    
    default CompositeOwner asCompositeOwner() {
        return this;
    }
}
