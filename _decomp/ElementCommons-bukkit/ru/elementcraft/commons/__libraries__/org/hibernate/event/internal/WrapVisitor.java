// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class WrapVisitor extends ProxyVisitor
{
    private static final CoreMessageLogger LOG;
    protected Object entity;
    protected Object id;
    private boolean substitute;
    
    public WrapVisitor(final Object entity, final Object id, final EventSource session) {
        super(session);
        this.entity = entity;
        this.id = id;
    }
    
    public boolean isSubstitutionRequired() {
        return this.substitute;
    }
    
    protected Object processCollection(final Object collection, final CollectionType collectionType) throws HibernateException {
        if (collection == null || collection == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
            return null;
        }
        if (collection instanceof PersistentCollection) {
            final PersistentCollection<?> coll = (PersistentCollection<?>)collection;
            if (coll.setCurrentSession(this.getSession())) {
                this.reattachCollection(coll, collectionType);
            }
            return null;
        }
        return this.processArrayOrNewCollection(collection, collectionType);
    }
    
    final Object processArrayOrNewCollection(final Object collection, final CollectionType collectionType) throws HibernateException {
        final SessionImplementor session = this.getSession();
        if (collection == null) {
            return null;
        }
        final MappingMetamodelImplementor mappingMetamodel = session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final CollectionPersister persister = mappingMetamodel.getCollectionDescriptor(collectionType.getRole());
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        if (!collectionType.hasHolder()) {
            if (ManagedTypeHelper.isPersistentAttributeInterceptable(this.entity)) {
                final PersistentAttributeInterceptor attributeInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(this.entity).$$_hibernate_getInterceptor();
                if (attributeInterceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                    return null;
                }
                if (attributeInterceptor != null && ((LazyAttributeLoadingInterceptor)attributeInterceptor).isAttributeLoaded(persister.getAttributeMapping().getAttributeName())) {
                    final EntityEntry entry = persistenceContext.getEntry(this.entity);
                    if (entry.isExistsInDatabase()) {
                        final AbstractEntityPersister entityDescriptor = (AbstractEntityPersister)persister.getOwnerEntityPersister();
                        final Object key = entityDescriptor.getCollectionKey(persister, this.entity, entry, session);
                        if (key != null) {
                            PersistentCollection<?> collectionInstance = persistenceContext.getCollection(new CollectionKey(persister, key));
                            if (collectionInstance == null) {
                                collectionInstance = persister.getCollectionSemantics().instantiateWrapper(key, persister, session);
                                persistenceContext.addUninitializedCollection(persister, collectionInstance, key);
                                final CollectionEntry collectionEntry = persistenceContext.getCollectionEntry(collectionInstance);
                                collectionEntry.setDoremove(true);
                            }
                        }
                    }
                }
            }
            final PersistentCollection<?> persistentCollection = collectionType.wrap(session, collection);
            persistenceContext.addNewCollection(persister, persistentCollection);
            if (WrapVisitor.LOG.isTraceEnabled()) {
                WrapVisitor.LOG.tracev("Wrapped collection in role: {0}", collectionType.getRole());
            }
            return persistentCollection;
        }
        if (collection == CollectionType.UNFETCHED_COLLECTION) {
            return null;
        }
        PersistentCollection<?> ah = persistenceContext.getCollectionHolder(collection);
        if (ah == null) {
            ah = collectionType.wrap(session, collection);
            persistenceContext.addNewCollection(persister, ah);
            persistenceContext.addCollectionHolder(ah);
        }
        return null;
    }
    
    protected void processValue(final int i, final Object[] values, final Type[] types) {
        final Object result = this.processValue(values[i], types[i]);
        if (result != null) {
            this.substitute = true;
            values[i] = result;
        }
    }
    
    protected Object processComponent(final Object component, final CompositeType componentType) throws HibernateException {
        if (component != null) {
            final Object[] values = componentType.getPropertyValues(component, this.getSession());
            final Type[] types = componentType.getSubtypes();
            boolean substituteComponent = false;
            for (int i = 0; i < types.length; ++i) {
                final Object result = this.processValue(values[i], types[i]);
                if (result != null) {
                    values[i] = result;
                    substituteComponent = true;
                }
            }
            if (substituteComponent) {
                componentType.setPropertyValues(component, values);
            }
        }
        return null;
    }
    
    @Override
    public void process(final Object object, final EntityPersister persister) throws HibernateException {
        final Object[] values = persister.getValues(object);
        final Type[] types = persister.getPropertyTypes();
        this.processEntityPropertyValues(values, types);
        if (this.isSubstitutionRequired()) {
            persister.setValues(object, values);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(WrapVisitor.class);
    }
}
