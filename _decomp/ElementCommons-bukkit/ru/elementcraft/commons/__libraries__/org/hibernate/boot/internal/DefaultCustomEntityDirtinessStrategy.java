// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;

public class DefaultCustomEntityDirtinessStrategy implements CustomEntityDirtinessStrategy
{
    public static final DefaultCustomEntityDirtinessStrategy INSTANCE;
    
    @Override
    public boolean canDirtyCheck(final Object entity, final EntityPersister persister, final Session session) {
        return false;
    }
    
    @Override
    public boolean isDirty(final Object entity, final EntityPersister persister, final Session session) {
        return false;
    }
    
    @Override
    public void resetDirty(final Object entity, final EntityPersister persister, final Session session) {
    }
    
    @Override
    public void findDirty(final Object entity, final EntityPersister persister, final Session session, final DirtyCheckContext dirtyCheckContext) {
    }
    
    static {
        INSTANCE = new DefaultCustomEntityDirtinessStrategy();
    }
}
