// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EvictEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EvictEventListener;

public class DefaultEvictEventListener implements EvictEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onEvict(final EvictEvent event) throws HibernateException {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final Object object = event.getObject();
        if (object == null) {
            throw new NullPointerException("null passed to Session.evict()");
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            final Object id = lazyInitializer.getInternalIdentifier();
            if (id == null) {
                throw new IllegalArgumentException("Could not determine identifier of proxy passed to evict()");
            }
            final EntityPersister persister = source.getFactory().getMappingMetamodel().getEntityDescriptor(lazyInitializer.getEntityName());
            final EntityKey key = source.generateEntityKey(id, persister);
            final EntityHolder holder = persistenceContext.detachEntity(key);
            if (holder != null && !lazyInitializer.isUninitialized()) {
                final Object entity = holder.getEntity();
                if (entity != null) {
                    final EntityEntry entry = persistenceContext.removeEntry(entity);
                    this.doEvict(entity, key, entry.getPersister(), event.getSession());
                }
            }
            lazyInitializer.unsetSession();
        }
        else {
            final EntityEntry entry2 = persistenceContext.getEntry(object);
            if (entry2 != null) {
                this.doEvict(object, entry2.getEntityKey(), entry2.getPersister(), source);
            }
            else {
                checkEntity(object, source);
            }
        }
    }
    
    private static void checkEntity(final Object object, final EventSource source) {
        final String entityName = source.getSession().guessEntityName(object);
        if (entityName != null) {
            try {
                final EntityPersister persister = source.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
                if (persister != null) {
                    return;
                }
            }
            catch (final Exception ex) {}
        }
        throw new IllegalArgumentException("Non-entity object instance passed to evict: " + object);
    }
    
    protected void doEvict(final Object object, final EntityKey key, final EntityPersister persister, final EventSource session) throws HibernateException {
        if (DefaultEvictEventListener.LOG.isTraceEnabled()) {
            DefaultEvictEventListener.LOG.tracev("Evicting {0}", MessageHelper.infoString(persister));
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        if (persister.hasNaturalIdentifier()) {
            persistenceContext.getNaturalIdResolutions().handleEviction(key.getIdentifier(), object, persister);
        }
        if (persister.hasCollections()) {
            new EvictVisitor(session, object).process(object, persister);
        }
        persistenceContext.removeEntityHolder(key);
        persistenceContext.removeEntry(object);
        Cascade.cascade(CascadingActions.EVICT, CascadePoint.AFTER_EVICT, session, persister, object);
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultEvictEventListener.class);
    }
}
