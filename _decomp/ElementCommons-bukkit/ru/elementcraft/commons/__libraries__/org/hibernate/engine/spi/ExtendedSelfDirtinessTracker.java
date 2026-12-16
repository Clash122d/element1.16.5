// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.DirtyTracker;

public interface ExtendedSelfDirtinessTracker extends SelfDirtinessTracker
{
    public static final String REMOVE_DIRTY_FIELDS_NAME = "$$_hibernate_removeDirtyFields";
    
    void $$_hibernate_getCollectionFieldDirtyNames(final DirtyTracker p0);
    
    boolean $$_hibernate_areCollectionFieldsDirty();
    
    void $$_hibernate_clearDirtyCollectionNames();
    
    void $$_hibernate_removeDirtyFields(final LazyAttributeLoadingInterceptor p0);
}
