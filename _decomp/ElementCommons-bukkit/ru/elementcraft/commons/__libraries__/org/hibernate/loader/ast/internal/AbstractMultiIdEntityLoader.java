// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdEntityLoader;

public abstract class AbstractMultiIdEntityLoader<T> implements MultiIdEntityLoader<T>
{
    private final EntityMappingType entityDescriptor;
    private final SessionFactoryImplementor sessionFactory;
    private final EntityIdentifierMapping identifierMapping;
    
    public AbstractMultiIdEntityLoader(final EntityMappingType entityDescriptor, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        this.sessionFactory = sessionFactory;
        this.identifierMapping = this.getLoadable().getIdentifierMapping();
    }
    
    protected EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public EntityIdentifierMapping getIdentifierMapping() {
        return this.identifierMapping;
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.getEntityDescriptor();
    }
    
    @Override
    public final <K> List<T> load(final K[] ids, final MultiIdLoadOptions loadOptions, final EventSource session) {
        assert ids != null;
        if (loadOptions.isOrderReturnEnabled()) {
            return this.performOrderedMultiLoad((Object[])ids, loadOptions, session);
        }
        return this.performUnorderedMultiLoad((Object[])ids, loadOptions, session);
    }
    
    protected abstract <K> List<T> performOrderedMultiLoad(final K[] p0, final MultiIdLoadOptions p1, final EventSource p2);
    
    protected abstract <K> List<T> performUnorderedMultiLoad(final K[] p0, final MultiIdLoadOptions p1, final EventSource p2);
}
