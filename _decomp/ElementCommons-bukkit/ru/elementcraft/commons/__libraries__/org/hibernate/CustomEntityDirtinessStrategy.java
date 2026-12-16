// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public interface CustomEntityDirtinessStrategy
{
    boolean canDirtyCheck(final Object p0, final EntityPersister p1, final Session p2);
    
    boolean isDirty(final Object p0, final EntityPersister p1, final Session p2);
    
    void resetDirty(final Object p0, final EntityPersister p1, final Session p2);
    
    void findDirty(final Object p0, final EntityPersister p1, final Session p2, final DirtyCheckContext p3);
    
    public interface AttributeInformation
    {
        EntityPersister getContainingPersister();
        
        int getAttributeIndex();
        
        String getName();
        
        Type getType();
        
        Object getCurrentValue();
        
        Object getLoadedValue();
    }
    
    @FunctionalInterface
    public interface AttributeChecker
    {
        boolean isDirty(final AttributeInformation p0);
    }
    
    @FunctionalInterface
    public interface DirtyCheckContext
    {
        void doDirtyChecking(final AttributeChecker p0);
    }
}
