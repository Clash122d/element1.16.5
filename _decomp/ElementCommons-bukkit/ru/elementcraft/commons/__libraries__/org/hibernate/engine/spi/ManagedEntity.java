// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface ManagedEntity extends Managed
{
    Object $$_hibernate_getEntityInstance();
    
    EntityEntry $$_hibernate_getEntityEntry();
    
    void $$_hibernate_setEntityEntry(final EntityEntry p0);
    
    ManagedEntity $$_hibernate_getPreviousManagedEntity();
    
    void $$_hibernate_setPreviousManagedEntity(final ManagedEntity p0);
    
    ManagedEntity $$_hibernate_getNextManagedEntity();
    
    void $$_hibernate_setNextManagedEntity(final ManagedEntity p0);
    
    void $$_hibernate_setUseTracker(final boolean p0);
    
    boolean $$_hibernate_useTracker();
    
    default ManagedEntity asManagedEntity() {
        return this;
    }
}
