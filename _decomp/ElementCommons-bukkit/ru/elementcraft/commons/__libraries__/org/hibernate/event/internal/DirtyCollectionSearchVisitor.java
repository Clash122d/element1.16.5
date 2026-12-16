// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;

public class DirtyCollectionSearchVisitor extends AbstractVisitor
{
    private final EnhancementAsProxyLazinessInterceptor interceptor;
    private final boolean[] propertyVersionability;
    private boolean dirty;
    
    public DirtyCollectionSearchVisitor(final Object entity, final EventSource session, final boolean[] propertyVersionability) {
        super(session);
        EnhancementAsProxyLazinessInterceptor interceptor = null;
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptor attributeInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
            if (attributeInterceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                interceptor = (EnhancementAsProxyLazinessInterceptor)attributeInterceptor;
            }
        }
        this.interceptor = interceptor;
        this.propertyVersionability = propertyVersionability;
    }
    
    public boolean wasDirtyCollectionFound() {
        return this.dirty;
    }
    
    @Override
    Object processCollection(final Object collection, final CollectionType type) throws HibernateException {
        if (collection != null) {
            final SessionImplementor session = this.getSession();
            PersistentCollection<?> persistentCollection;
            if (type.isArrayType()) {
                persistentCollection = session.getPersistenceContextInternal().getCollectionHolder(collection);
            }
            else {
                if (this.interceptor != null && !this.interceptor.isAttributeLoaded(type.getName())) {
                    return null;
                }
                persistentCollection = (PersistentCollection)collection;
            }
            if (persistentCollection.isDirty()) {
                this.dirty = true;
            }
        }
        return null;
    }
    
    @Override
    boolean includeEntityProperty(final Object[] values, final int i) {
        return this.propertyVersionability[i] && super.includeEntityProperty(values, i);
    }
}
