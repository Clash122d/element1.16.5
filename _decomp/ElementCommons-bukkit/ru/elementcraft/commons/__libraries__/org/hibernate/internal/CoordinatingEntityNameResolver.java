// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;

public class CoordinatingEntityNameResolver implements EntityNameResolver
{
    private final SessionFactoryImplementor sessionFactory;
    private final Interceptor interceptor;
    
    public CoordinatingEntityNameResolver(final SessionFactoryImplementor sessionFactory, final Interceptor interceptor) {
        this.sessionFactory = sessionFactory;
        this.interceptor = interceptor;
    }
    
    @Override
    public String resolveEntityName(final Object entity) {
        String entityName = this.interceptor.getEntityName(entity);
        if (entityName != null) {
            return entityName;
        }
        for (final EntityNameResolver resolver : this.sessionFactory.getSessionFactoryOptions().getEntityNameResolvers()) {
            entityName = resolver.resolveEntityName(entity);
            if (entityName != null) {
                return entityName;
            }
        }
        final MappingMetamodelImplementor mappingMetamodel = this.sessionFactory.getRuntimeMetamodels().getMappingMetamodel();
        for (final EntityNameResolver resolver2 : mappingMetamodel.getEntityNameResolvers()) {
            entityName = resolver2.resolveEntityName(entity);
            if (entityName != null) {
                return entityName;
            }
        }
        return entity.getClass().getName();
    }
}
