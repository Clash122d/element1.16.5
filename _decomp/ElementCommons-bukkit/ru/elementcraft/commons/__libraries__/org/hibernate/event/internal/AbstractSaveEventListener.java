// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityInsertAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityIdentityInsertAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.AbstractEntityInsertAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntryExtraState;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.CompositeNestedGeneratedValueGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Assigned;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;

public abstract class AbstractSaveEventListener<C> extends AbstractReassociateEventListener implements CallbackRegistryConsumer
{
    private static final CoreMessageLogger LOG;
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    protected Object saveWithRequestedId(final Object entity, final Object requestedId, final String entityName, final C context, final EventSource source) {
        final EntityPersister persister = source.getEntityPersister(entityName, entity);
        return this.performSave(entity, requestedId, persister, false, context, source, false);
    }
    
    protected Object saveWithGeneratedId(final Object entity, final String entityName, final C context, final EventSource source, final boolean requiresImmediateIdAccess) {
        final EntityPersister persister = source.getEntityPersister(entityName, entity);
        final Generator generator = persister.getGenerator();
        final boolean generatedOnExecution = generator.generatedOnExecution(entity, source);
        Object generatedId;
        if (generatedOnExecution) {
            generatedId = null;
        }
        else if (generator instanceof Assigned) {
            generatedId = null;
        }
        else {
            generatedId = generateId(entity, source, (BeforeExecutionGenerator)generator, persister);
            if (generatedId == IdentifierGeneratorHelper.SHORT_CIRCUIT_INDICATOR) {
                return source.getIdentifier(entity);
            }
            persister.setIdentifier(entity, generatedId, source);
        }
        final boolean delayIdentityInserts = !source.isTransactionInProgress() && !requiresImmediateIdAccess && generatedOnExecution;
        return this.performSave(entity, generatedId, persister, generatedOnExecution, context, source, delayIdentityInserts);
    }
    
    private static Object generateId(final Object entity, final EventSource source, final BeforeExecutionGenerator generator, final EntityPersister persister) {
        final Object id = generator.generate(source, entity, null, EventType.INSERT);
        if (id == null) {
            throw new IdentifierGenerationException("Null id generated for entity '" + persister.getEntityName());
        }
        if (AbstractSaveEventListener.LOG.isDebugEnabled()) {
            AbstractSaveEventListener.LOG.debugf("Generated identifier: %s, using strategy: %s", persister.getIdentifierType().toLoggableString(id, source.getFactory()), generator.getClass().getName());
        }
        return id;
    }
    
    protected Object performSave(final Object entity, Object id, final EntityPersister persister, final boolean useIdentityColumn, final C context, final EventSource source, final boolean delayIdentityInserts) {
        this.callbackRegistry.preCreate(entity);
        ManagedTypeHelper.processIfSelfDirtinessTracker(entity, SelfDirtinessTracker::$$_hibernate_clearDirtyAttributes);
        ManagedTypeHelper.processIfManagedEntity(entity, managedEntity -> managedEntity.$$_hibernate_setUseTracker(true));
        final Generator generator = persister.getGenerator();
        if (generator instanceof Assigned || generator instanceof CompositeNestedGeneratedValueGenerator) {
            id = persister.getIdentifier(entity, source);
            if (id == null) {
                throw new IdentifierGenerationException("Identifier of entity '" + persister.getEntityName() + "' must be manually assigned before calling 'persist()'");
            }
        }
        if (AbstractSaveEventListener.LOG.isTraceEnabled()) {
            AbstractSaveEventListener.LOG.tracev("Saving {0}", MessageHelper.infoString(persister, id, source.getFactory()));
        }
        final EntityKey key = useIdentityColumn ? null : entityKey(id, persister, source);
        if (this.invokeSaveLifecycle(entity, persister, source)) {
            return id;
        }
        return this.performSaveOrReplicate(entity, key, persister, useIdentityColumn, context, source, delayIdentityInserts);
    }
    
    private static EntityKey entityKey(final Object id, final EntityPersister persister, final EventSource source) {
        final EntityKey key = source.generateEntityKey(id, persister);
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final Object old = persistenceContext.getEntity(key);
        if (old != null) {
            if (persistenceContext.getEntry(old).getStatus() != Status.DELETED) {
                throw new NonUniqueObjectException(id, persister.getEntityName());
            }
            source.forceFlush(persistenceContext.getEntry(old));
        }
        else if (persistenceContext.containsDeletedUnloadedEntityKey(key)) {
            source.forceFlush(key);
        }
        return key;
    }
    
    protected boolean invokeSaveLifecycle(final Object entity, final EntityPersister persister, final EventSource source) {
        if (persister.implementsLifecycle()) {
            AbstractSaveEventListener.LOG.debug("Calling onSave()");
            if (((Lifecycle)entity).onSave(source)) {
                AbstractSaveEventListener.LOG.debug("Insertion vetoed by onSave()");
                return true;
            }
        }
        return false;
    }
    
    protected Object performSaveOrReplicate(final Object entity, final EntityKey key, final EntityPersister persister, final boolean useIdentityColumn, final C context, final EventSource source, final boolean delayIdentityInserts) {
        final Object id = (key == null) ? null : key.getIdentifier();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final EntityEntry original = persistenceContext.addEntry(entity, Status.SAVING, null, null, id, null, LockMode.WRITE, useIdentityColumn, persister, false);
        if (original.getLoadedState() != null) {
            persistenceContext.getEntityHolder(key).setEntityEntry(original);
        }
        this.cascadeBeforeSave(source, persister, entity, context);
        final AbstractEntityInsertAction insert = this.addInsertAction(this.cloneAndSubstituteValues(entity, persister, context, source, id), id, entity, persister, useIdentityColumn, source, delayIdentityInserts);
        this.cascadeAfterSave(source, persister, entity, context);
        final Object finalId = handleGeneratedId(useIdentityColumn, id, insert);
        final EntityEntry newEntry = persistenceContext.getEntry(entity);
        if (newEntry != original) {
            final EntityEntryExtraState extraState = newEntry.getExtraState(EntityEntryExtraState.class);
            if (extraState == null) {
                newEntry.addExtraState(original.getExtraState(EntityEntryExtraState.class));
            }
        }
        return finalId;
    }
    
    private static Object handleGeneratedId(final boolean useIdentityColumn, final Object id, final AbstractEntityInsertAction insert) {
        if (!useIdentityColumn || !insert.isEarlyInsert()) {
            return id;
        }
        if (insert instanceof EntityIdentityInsertAction) {
            final Object generatedId = ((EntityIdentityInsertAction)insert).getGeneratedId();
            insert.handleNaturalIdPostSaveNotifications(generatedId);
            return generatedId;
        }
        throw new IllegalStateException("Insert should be using an identity column, but action is of unexpected type: " + insert.getClass().getName());
    }
    
    private Object[] cloneAndSubstituteValues(final Object entity, final EntityPersister persister, final C context, final EventSource source, final Object id) {
        final Object[] values = persister.getPropertyValuesToInsert(entity, this.getMergeMap(context), source);
        final Type[] types = persister.getPropertyTypes();
        boolean substitute = this.substituteValuesIfNecessary(entity, id, values, persister, source);
        if (persister.hasCollections()) {
            substitute = (this.visitCollectionsBeforeSave(entity, id, values, types, source) || substitute);
        }
        if (substitute) {
            persister.setValues(entity, values);
        }
        TypeHelper.deepCopy(values, types, persister.getPropertyUpdateability(), values, source);
        return values;
    }
    
    private AbstractEntityInsertAction addInsertAction(final Object[] values, final Object id, final Object entity, final EntityPersister persister, final boolean useIdentityColumn, final EventSource source, final boolean delayIdentityInserts) {
        if (useIdentityColumn) {
            final EntityIdentityInsertAction insert = new EntityIdentityInsertAction(values, entity, persister, this.isVersionIncrementDisabled(), source, delayIdentityInserts);
            source.getActionQueue().addAction(insert);
            return insert;
        }
        final EntityInsertAction insert2 = new EntityInsertAction(id, values, entity, Versioning.getVersion(values, persister), persister, this.isVersionIncrementDisabled(), source);
        source.getActionQueue().addAction(insert2);
        return insert2;
    }
    
    protected Map<Object, Object> getMergeMap(final C anything) {
        return null;
    }
    
    protected boolean isVersionIncrementDisabled() {
        return false;
    }
    
    protected boolean visitCollectionsBeforeSave(final Object entity, final Object id, final Object[] values, final Type[] types, final EventSource source) {
        final WrapVisitor visitor = new WrapVisitor(entity, id, source);
        visitor.processEntityPropertyValues(values, types);
        return visitor.isSubstitutionRequired();
    }
    
    protected boolean substituteValuesIfNecessary(final Object entity, final Object id, final Object[] values, final EntityPersister persister, final SessionImplementor source) {
        boolean substitute = source.getInterceptor().onPersist(entity, id, values, persister.getPropertyNames(), persister.getPropertyTypes());
        if (persister.isVersioned()) {
            substitute = (Versioning.seedVersion(entity, values, persister, source) || substitute);
        }
        return substitute;
    }
    
    protected void cascadeBeforeSave(final EventSource source, final EntityPersister persister, final Object entity, final C context) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(this.getCascadeAction(), CascadePoint.BEFORE_INSERT_AFTER_DELETE, source, persister, entity, context);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    protected void cascadeAfterSave(final EventSource source, final EntityPersister persister, final Object entity, final C context) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(this.getCascadeAction(), CascadePoint.AFTER_INSERT_BEFORE_DELETE, source, persister, entity, context);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    protected abstract CascadingAction<C> getCascadeAction();
    
    static {
        LOG = CoreLogging.messageLogger(AbstractSaveEventListener.class);
    }
}
