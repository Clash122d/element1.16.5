// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.CustomEntityDirtinessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Nullability;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEntityEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NaturalIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.DelayedPostInsertIdentifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEntityEventListener;

public class DefaultFlushEntityEventListener implements FlushEntityEventListener, CallbackRegistryConsumer
{
    private static final CoreMessageLogger LOG;
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    public void checkId(final Object object, final EntityPersister persister, final Object id, final SessionImplementor session) throws HibernateException {
        if (id instanceof DelayedPostInsertIdentifier) {
            return;
        }
        final Object oid = persister.getIdentifier(object, session);
        if (id == null) {
            throw new AssertionFailure("null id in " + persister.getEntityName() + " entry (don't flush the Session after an exception occurs)");
        }
        if (id == oid) {
            return;
        }
        if (!persister.getIdentifierType().isEqual(id, oid, session.getFactory())) {
            throw new HibernateException("identifier of an instance of " + persister.getEntityName() + " was altered from " + oid + " to " + id);
        }
    }
    
    private void checkNaturalId(final EntityPersister persister, final Object entity, final EntityEntry entry, final Object[] current, final Object[] loaded, final SessionImplementor session) {
        if (!isUninitializedEnhanced(entity)) {
            final NaturalIdMapping naturalIdMapping = persister.getNaturalIdMapping();
            if (naturalIdMapping != null && entry.getStatus() != Status.READ_ONLY) {
                naturalIdMapping.verifyFlushState(entry.getId(), current, loaded, session);
            }
        }
    }
    
    private static boolean isUninitializedEnhanced(final Object entity) {
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
            return interceptor instanceof EnhancementAsProxyLazinessInterceptor;
        }
        return false;
    }
    
    @Override
    public void onFlushEntity(final FlushEntityEvent event) throws HibernateException {
        final Object entity = event.getEntity();
        final EntityEntry entry = event.getEntityEntry();
        final EventSource session = event.getSession();
        final boolean mightBeDirty = entry.requiresDirtyCheck(entity);
        final Object[] values = this.getValues(entity, entry, mightBeDirty, session);
        event.setPropertyValues(values);
        boolean substitute = this.wrapCollections(event, values);
        if (this.isUpdateNecessary(event, mightBeDirty)) {
            substitute = (this.scheduleUpdate(event) || substitute);
        }
        if (entry.getStatus() != Status.DELETED) {
            final EntityPersister persister = entry.getPersister();
            if (substitute) {
                persister.setPropertyValues(entity, values);
            }
            if (persister.hasCollections()) {
                new FlushVisitor(session, entity).processEntityPropertyValues(values, persister.getPropertyTypes());
            }
        }
    }
    
    private Object[] getValues(final Object entity, final EntityEntry entry, final boolean mightBeDirty, final SessionImplementor session) {
        final Object[] loadedState = entry.getLoadedState();
        if (entry.getStatus() == Status.DELETED) {
            return entry.getDeletedState();
        }
        if (!mightBeDirty && loadedState != null) {
            return loadedState;
        }
        final EntityPersister persister = entry.getPersister();
        this.checkId(entity, persister, entry.getId(), session);
        final Object[] values = persister.getValues(entity);
        this.checkNaturalId(persister, entity, entry, values, loadedState, session);
        return values;
    }
    
    private boolean wrapCollections(final FlushEntityEvent event, final Object[] values) {
        final EntityEntry entry = event.getEntityEntry();
        final EntityPersister persister = entry.getPersister();
        if (persister.hasCollections()) {
            final WrapVisitor visitor = new WrapVisitor(event.getEntity(), entry.getId(), event.getSession());
            visitor.processEntityPropertyValues(values, persister.getPropertyTypes());
            return visitor.isSubstitutionRequired();
        }
        return false;
    }
    
    private boolean isUpdateNecessary(final FlushEntityEvent event, final boolean mightBeDirty) {
        final EntityEntry entry = event.getEntityEntry();
        if (!mightBeDirty && entry.getStatus() != Status.DELETED) {
            return this.hasDirtyCollections(event);
        }
        this.dirtyCheck(event);
        if (this.isUpdateNecessary(event)) {
            return true;
        }
        final Object entity = event.getEntity();
        ManagedTypeHelper.processIfSelfDirtinessTracker(entity, SelfDirtinessTracker::$$_hibernate_clearDirtyAttributes);
        ManagedTypeHelper.processIfManagedEntity(entity, DefaultFlushEntityEventListener::useTracker);
        event.getFactory().getCustomEntityDirtinessStrategy().resetDirty(entity, entry.getPersister(), event.getSession());
        return false;
    }
    
    private static void useTracker(final ManagedEntity entity) {
        entity.$$_hibernate_setUseTracker(true);
    }
    
    private boolean scheduleUpdate(final FlushEntityEvent event) {
        final EntityEntry entry = event.getEntityEntry();
        final EventSource session = event.getSession();
        final Object entity = event.getEntity();
        final Status status = entry.getStatus();
        final EntityPersister persister = entry.getPersister();
        final Object[] values = event.getPropertyValues();
        logScheduleUpdate(entry, event.getFactory(), status, persister);
        final boolean intercepted = !entry.isBeingReplicated() && this.handleInterception(event);
        final Object nextVersion = this.getNextVersion(event);
        final int[] dirtyProperties = getDirtyProperties(event, intercepted);
        new Nullability(session).checkNullability(values, persister, true);
        session.getActionQueue().addAction(new EntityUpdateAction(entry.getId(), values, dirtyProperties, event.hasDirtyCollection(), (status == Status.DELETED && !entry.isModifiableEntity()) ? persister.getValues(entity) : entry.getLoadedState(), entry.getVersion(), nextVersion, entity, entry.getRowId(), persister, session));
        return intercepted;
    }
    
    private static int[] getDirtyProperties(final FlushEntityEvent event, final boolean intercepted) {
        final int[] dirtyProperties = event.getDirtyProperties();
        if (!event.isDirtyCheckPossible() || dirtyProperties != null) {
            return dirtyProperties;
        }
        if (!intercepted && !event.hasDirtyCollection()) {
            throw new AssertionFailure("dirty, but no dirty properties");
        }
        return ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    private static void logScheduleUpdate(final EntityEntry entry, final SessionFactoryImplementor factory, final Status status, final EntityPersister persister) {
        if (DefaultFlushEntityEventListener.LOG.isTraceEnabled()) {
            if (status == Status.DELETED) {
                if (!persister.isMutable()) {
                    DefaultFlushEntityEventListener.LOG.tracev("Updating immutable, deleted entity: {0}", MessageHelper.infoString(persister, entry.getId(), factory));
                }
                else if (!entry.isModifiableEntity()) {
                    DefaultFlushEntityEventListener.LOG.tracev("Updating non-modifiable, deleted entity: {0}", MessageHelper.infoString(persister, entry.getId(), factory));
                }
                else {
                    DefaultFlushEntityEventListener.LOG.tracev("Updating deleted entity: {0}", MessageHelper.infoString(persister, entry.getId(), factory));
                }
            }
            else {
                DefaultFlushEntityEventListener.LOG.tracev("Updating entity: {0}", MessageHelper.infoString(persister, entry.getId(), factory));
            }
        }
    }
    
    protected boolean handleInterception(final FlushEntityEvent event) {
        final boolean intercepted = this.invokeInterceptor(event);
        if (intercepted && event.isDirtyCheckPossible()) {
            this.dirtyCheck(event);
        }
        return intercepted;
    }
    
    protected boolean invokeInterceptor(final FlushEntityEvent event) {
        final EntityEntry entry = event.getEntityEntry();
        final Object entity = event.getEntity();
        final Object id = entry.getId();
        final Object[] values = event.getPropertyValues();
        final EntityPersister persister = entry.getPersister();
        final EventSource session = event.getSession();
        boolean isDirty = false;
        if (entry.getStatus() != Status.DELETED && this.callbackRegistry.preUpdate(entity)) {
            isDirty = this.copyState(entity, persister.getPropertyTypes(), values, event.getFactory());
        }
        final boolean stateModified = session.getInterceptor().onFlushDirty(entity, id, values, entry.getLoadedState(), persister.getPropertyNames(), persister.getPropertyTypes());
        return stateModified || isDirty;
    }
    
    private boolean copyState(final Object entity, final Type[] types, final Object[] state, final SessionFactoryImplementor factory) {
        final Object[] newState = currentState(entity, factory);
        boolean isDirty = false;
        for (int index = 0, size = newState.length; index < size; ++index) {
            if (isDirty(types[index], state[index], newState[index])) {
                isDirty = true;
                state[index] = newState[index];
            }
        }
        return isDirty;
    }
    
    private static Object[] currentState(final Object entity, final SessionFactoryImplementor factory) {
        return factory.getRuntimeMetamodels().getEntityMappingType(entity.getClass()).getEntityPersister().getValues(entity);
    }
    
    private static boolean isDirty(final Type types, final Object state, final Object newState) {
        return (state == LazyPropertyInitializer.UNFETCHED_PROPERTY && newState != LazyPropertyInitializer.UNFETCHED_PROPERTY) || (state != newState && !types.isEqual(state, newState));
    }
    
    private Object getNextVersion(final FlushEntityEvent event) throws HibernateException {
        final EntityEntry entry = event.getEntityEntry();
        final EntityPersister persister = entry.getPersister();
        if (!persister.isVersioned()) {
            return null;
        }
        final Object[] values = event.getPropertyValues();
        if (entry.isBeingReplicated()) {
            return Versioning.getVersion(values, persister);
        }
        final Object nextVersion = isVersionIncrementRequired(event, entry) ? Versioning.incrementVersion(event.getEntity(), entry.getVersion(), persister, event.getSession()) : entry.getVersion();
        Versioning.setVersion(values, nextVersion, persister);
        return nextVersion;
    }
    
    private static boolean isVersionIncrementRequired(final FlushEntityEvent event, final EntityEntry entry) {
        if (entry.getStatus() == Status.DELETED) {
            return false;
        }
        final int[] dirtyProperties = event.getDirtyProperties();
        return dirtyProperties == null || Versioning.isVersionIncrementRequired(dirtyProperties, event.hasDirtyCollection(), event.getEntityEntry().getPersister().getPropertyVersionability());
    }
    
    protected final boolean isUpdateNecessary(final FlushEntityEvent event) throws HibernateException {
        return !event.isDirtyCheckPossible() || event.hasDirtyProperties() || this.hasDirtyCollections(event);
    }
    
    private boolean hasDirtyCollections(final FlushEntityEvent event) {
        final EntityEntry entityEntry = event.getEntityEntry();
        final EntityPersister persister = entityEntry.getPersister();
        if (this.isCollectionDirtyCheckNecessary(persister, entityEntry.getStatus())) {
            final DirtyCollectionSearchVisitor visitor = new DirtyCollectionSearchVisitor(event.getEntity(), event.getSession(), persister.getPropertyVersionability());
            visitor.processEntityPropertyValues(event.getPropertyValues(), persister.getPropertyTypes());
            final boolean hasDirtyCollections = visitor.wasDirtyCollectionFound();
            event.setHasDirtyCollection(hasDirtyCollections);
            return hasDirtyCollections;
        }
        return false;
    }
    
    private boolean isCollectionDirtyCheckNecessary(final EntityPersister persister, final Status status) {
        return (status == Status.MANAGED || status == Status.READ_ONLY) && persister.isVersioned() && persister.hasCollections();
    }
    
    protected void dirtyCheck(final FlushEntityEvent event) throws HibernateException {
        int[] dirtyProperties = getDirtyProperties(event);
        event.setDatabaseSnapshot(null);
        if (dirtyProperties == null) {
            dirtyProperties = performDirtyCheck(event);
        }
        else {
            event.setDirtyProperties(dirtyProperties);
            event.setDirtyCheckHandledByInterceptor(true);
            event.setDirtyCheckPossible(true);
        }
        this.logDirtyProperties(event.getEntityEntry(), dirtyProperties);
    }
    
    private static int[] performDirtyCheck(final FlushEntityEvent event) {
        final SessionImplementor session = event.getSession();
        int[] dirtyProperties = null;
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent dirtyCalculationEvent = eventManager.beginDirtyCalculationEvent();
        final EntityEntry entry = event.getEntityEntry();
        final EntityPersister persister = entry.getPersister();
        try {
            session.getEventListenerManager().dirtyCalculationStart();
            final Object[] values = event.getPropertyValues();
            final Object[] loadedState = entry.getLoadedState();
            final Object entity = event.getEntity();
            boolean dirtyCheckPossible;
            if (loadedState != null) {
                dirtyProperties = persister.findDirty(values, loadedState, entity, session);
                dirtyCheckPossible = true;
            }
            else if (entry.getStatus() == Status.DELETED && !entry.isModifiableEntity()) {
                if (values != entry.getDeletedState()) {
                    throw new IllegalStateException("Entity has status Status.DELETED but values != entry.getDeletedState");
                }
                final Object[] currentState = persister.getValues(event.getEntity());
                dirtyProperties = persister.findDirty(entry.getDeletedState(), currentState, entity, session);
                dirtyCheckPossible = true;
            }
            else {
                final Object[] databaseSnapshot = getDatabaseSnapshot(persister, entry.getId(), session);
                if (databaseSnapshot != null) {
                    dirtyProperties = persister.findModified(databaseSnapshot, values, entity, session);
                    dirtyCheckPossible = true;
                    event.setDatabaseSnapshot(databaseSnapshot);
                }
                else {
                    dirtyCheckPossible = false;
                }
            }
            event.setDirtyProperties(dirtyProperties);
            event.setDirtyCheckHandledByInterceptor(false);
            event.setDirtyCheckPossible(dirtyCheckPossible);
        }
        finally {
            eventManager.completeDirtyCalculationEvent(dirtyCalculationEvent, session, persister, entry, dirtyProperties);
            session.getEventListenerManager().dirtyCalculationEnd(dirtyProperties != null);
        }
        return dirtyProperties;
    }
    
    private static int[] getDirtyProperties(final FlushEntityEvent event) {
        final int[] dirtyProperties = getDirtyPropertiesFromInterceptor(event);
        if (dirtyProperties != null) {
            return dirtyProperties;
        }
        final Object entity = event.getEntity();
        if (ManagedTypeHelper.isSelfDirtinessTracker(entity) && ManagedTypeHelper.asManagedEntity(entity).$$_hibernate_useTracker()) {
            return getDirtyPropertiesFromSelfDirtinessTracker(ManagedTypeHelper.asSelfDirtinessTracker(entity), event);
        }
        return getDirtyPropertiesFromCustomEntityDirtinessStrategy(event);
    }
    
    private static int[] getDirtyPropertiesFromInterceptor(final FlushEntityEvent event) {
        final EntityEntry entry = event.getEntityEntry();
        final EntityPersister persister = entry.getPersister();
        return event.getSession().getInterceptor().findDirty(event.getEntity(), entry.getId(), event.getPropertyValues(), entry.getLoadedState(), persister.getPropertyNames(), persister.getPropertyTypes());
    }
    
    private static int[] getDirtyPropertiesFromCustomEntityDirtinessStrategy(final FlushEntityEvent event) {
        class DirtyCheckContextImpl implements CustomEntityDirtinessStrategy.DirtyCheckContext
        {
            private int[] found;
            
            @Override
            public void doDirtyChecking(final CustomEntityDirtinessStrategy.AttributeChecker attributeChecker) {
                this.found = new DirtyCheckAttributeInfoImpl(event).visitAttributes(attributeChecker);
                if (this.found.length == 0) {
                    this.found = null;
                }
            }
        }
        final DirtyCheckContextImpl context = new DirtyCheckContextImpl();
        event.getFactory().getCustomEntityDirtinessStrategy().findDirty(event.getEntity(), event.getEntityEntry().getPersister(), event.getSession(), context);
        return context.found;
    }
    
    private static int[] getDirtyPropertiesFromSelfDirtinessTracker(final SelfDirtinessTracker tracker, final FlushEntityEvent event) {
        final EntityEntry entry = event.getEntityEntry();
        final EntityPersister persister = entry.getPersister();
        if (tracker.$$_hibernate_hasDirtyAttributes() || persister.hasMutableProperties()) {
            return resolveDirtyAttributeIndex(tracker, event, persister, entry);
        }
        return ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    private static int[] resolveDirtyAttributeIndex(final SelfDirtinessTracker tracker, final FlushEntityEvent event, final EntityPersister persister, final EntityEntry entry) {
        return persister.resolveDirtyAttributeIndexes(event.getPropertyValues(), entry.getLoadedState(), tracker.$$_hibernate_getDirtyAttributes(), event.getSession());
    }
    
    private void logDirtyProperties(final EntityEntry entry, final int[] dirtyProperties) {
        if (dirtyProperties != null && dirtyProperties.length > 0 && DefaultFlushEntityEventListener.LOG.isTraceEnabled()) {
            final EntityPersister persister = entry.getPersister();
            final String[] allPropertyNames = persister.getPropertyNames();
            final String[] dirtyPropertyNames = new String[dirtyProperties.length];
            for (int i = 0; i < dirtyProperties.length; ++i) {
                dirtyPropertyNames[i] = allPropertyNames[dirtyProperties[i]];
            }
            DefaultFlushEntityEventListener.LOG.tracev("Found dirty properties [{0}] : {1}", MessageHelper.infoString(persister.getEntityName(), entry.getId()), Arrays.toString(dirtyPropertyNames));
        }
    }
    
    private static Object[] getDatabaseSnapshot(final EntityPersister persister, final Object id, final SessionImplementor session) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        if (!persister.isSelectBeforeUpdateRequired()) {
            return persistenceContext.getCachedDatabaseSnapshot(session.generateEntityKey(id, persister));
        }
        final Object[] snapshot = persistenceContext.getDatabaseSnapshot(id, persister);
        if (snapshot == null) {
            final StatisticsImplementor statistics = session.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.optimisticFailure(persister.getEntityName());
            }
            throw new StaleObjectStateException(persister.getEntityName(), id);
        }
        return snapshot;
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultFlushEntityEventListener.class);
    }
    
    private static class DirtyCheckAttributeInfoImpl implements CustomEntityDirtinessStrategy.AttributeInformation
    {
        private final FlushEntityEvent event;
        private final EntityPersister persister;
        private final int numberOfAttributes;
        private int index;
        Object[] databaseSnapshot;
        
        private DirtyCheckAttributeInfoImpl(final FlushEntityEvent event) {
            this.event = event;
            this.persister = event.getEntityEntry().getPersister();
            this.numberOfAttributes = this.persister.getPropertyNames().length;
        }
        
        @Override
        public EntityPersister getContainingPersister() {
            return this.persister;
        }
        
        @Override
        public int getAttributeIndex() {
            return this.index;
        }
        
        @Override
        public String getName() {
            return this.persister.getPropertyNames()[this.index];
        }
        
        @Override
        public Type getType() {
            return this.persister.getPropertyTypes()[this.index];
        }
        
        @Override
        public Object getCurrentValue() {
            return this.event.getPropertyValues()[this.index];
        }
        
        @Override
        public Object getLoadedValue() {
            if (this.databaseSnapshot == null) {
                this.databaseSnapshot = DefaultFlushEntityEventListener.getDatabaseSnapshot(this.persister, this.event.getEntityEntry().getId(), this.event.getSession());
            }
            return this.databaseSnapshot[this.index];
        }
        
        public int[] visitAttributes(final CustomEntityDirtinessStrategy.AttributeChecker attributeChecker) {
            this.databaseSnapshot = null;
            final int[] indexes = new int[this.numberOfAttributes];
            int count = 0;
            this.index = 0;
            while (this.index < this.numberOfAttributes) {
                if (attributeChecker.isDirty(this)) {
                    indexes[count++] = this.index;
                }
                ++this.index;
            }
            return Arrays.copyOf(indexes, count);
        }
    }
}
