// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class StatsHelper
{
    public static final StatsHelper INSTANCE;
    
    public NavigableRole getRootEntityRole(final EntityPersister entityDescriptor) {
        final String rootEntityName = entityDescriptor.getRootEntityName();
        if (entityDescriptor.getEntityName().equals(rootEntityName)) {
            return entityDescriptor.getNavigableRole();
        }
        final EntityPersister rootEntityDescriptor = entityDescriptor.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(rootEntityName);
        return rootEntityDescriptor.getNavigableRole();
    }
    
    private StatsHelper() {
    }
    
    static {
        INSTANCE = new StatsHelper();
    }
}
