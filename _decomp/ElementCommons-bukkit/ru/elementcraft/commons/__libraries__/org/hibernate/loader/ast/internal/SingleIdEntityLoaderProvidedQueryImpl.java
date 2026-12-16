// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SingleIdEntityLoader;

public class SingleIdEntityLoaderProvidedQueryImpl<T> implements SingleIdEntityLoader<T>
{
    private final EntityMappingType entityDescriptor;
    private final NamedQueryMemento namedQueryMemento;
    
    public SingleIdEntityLoaderProvidedQueryImpl(final EntityMappingType entityDescriptor, final NamedQueryMemento namedQueryMemento) {
        this.entityDescriptor = entityDescriptor;
        this.namedQueryMemento = namedQueryMemento;
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor;
    }
    
    @Override
    public T load(final Object pkValue, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        final QueryImplementor<T> query = this.namedQueryMemento.toQuery(session, this.entityDescriptor.getMappedJavaType().getJavaTypeClass());
        query.setParameter((Parameter<Object>)query.getParameters().iterator().next(), pkValue);
        query.setHibernateFlushMode(FlushMode.MANUAL);
        return query.uniqueResult();
    }
    
    @Override
    public T load(final Object pkValue, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        if (entityInstance != null) {
            throw new UnsupportedOperationException("null entity instance");
        }
        return this.load(pkValue, lockOptions, readOnly, session);
    }
    
    @Override
    public Object[] loadDatabaseSnapshot(final Object id, final SharedSessionContractImplementor session) {
        return ArrayHelper.EMPTY_OBJECT_ARRAY;
    }
}
