// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;

public interface SelfDirtinessTracker extends PrimeAmongSecondarySupertypes
{
    boolean $$_hibernate_hasDirtyAttributes();
    
    String[] $$_hibernate_getDirtyAttributes();
    
    void $$_hibernate_trackChange(final String p0);
    
    void $$_hibernate_clearDirtyAttributes();
    
    void $$_hibernate_suspendDirtyTracking(final boolean p0);
    
    CollectionTracker $$_hibernate_getCollectionTracker();
    
    default SelfDirtinessTracker asSelfDirtinessTracker() {
        return this;
    }
}
