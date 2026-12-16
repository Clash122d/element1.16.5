// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface PersistentAttributeInterceptable extends PrimeAmongSecondarySupertypes
{
    PersistentAttributeInterceptor $$_hibernate_getInterceptor();
    
    void $$_hibernate_setInterceptor(final PersistentAttributeInterceptor p0);
    
    default PersistentAttributeInterceptable asPersistentAttributeInterceptable() {
        return this;
    }
}
