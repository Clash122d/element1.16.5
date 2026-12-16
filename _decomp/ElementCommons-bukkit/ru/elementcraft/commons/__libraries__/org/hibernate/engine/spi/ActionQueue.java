// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.ArrayList;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.BitSet;
import java.util.Map;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.IdentityHashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.CacheException;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.ObjectInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import java.io.Serializable;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.AfterTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.Executable;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityIdentityInsertAction;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityActionVetoException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.NonNullableTransientDependencies;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityInsertAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.OrphanRemovalAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRemoveAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.QueuedOperationCollectionAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRecreateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.AbstractEntityInsertAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.UnresolvedEntityInsertActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class ActionQueue
{
    private static final CoreMessageLogger LOG;
    private final SessionImplementor session;
    private UnresolvedEntityInsertActions unresolvedInsertions;
    private ExecutableList<AbstractEntityInsertAction> insertions;
    private ExecutableList<EntityDeleteAction> deletions;
    private ExecutableList<EntityUpdateAction> updates;
    private ExecutableList<CollectionRecreateAction> collectionCreations;
    private ExecutableList<CollectionUpdateAction> collectionUpdates;
    private ExecutableList<QueuedOperationCollectionAction> collectionQueuedOps;
    private ExecutableList<CollectionRemoveAction> collectionRemovals;
    private ExecutableList<CollectionRemoveAction> orphanCollectionRemovals;
    private ExecutableList<OrphanRemovalAction> orphanRemovals;
    private transient boolean isTransactionCoordinatorShared;
    private AfterTransactionCompletionProcessQueue afterTransactionProcesses;
    private BeforeTransactionCompletionProcessQueue beforeTransactionProcesses;
    private static final OrderedActions[] ORDERED_OPERATIONS;
    
    public ActionQueue(final SessionImplementor session) {
        this.session = session;
        this.isTransactionCoordinatorShared = false;
    }
    
    public void clear() {
        for (final OrderedActions value : ActionQueue.ORDERED_OPERATIONS) {
            final ExecutableList<?> list = value.getActions(this);
            if (list != null) {
                list.clear();
            }
        }
        if (this.unresolvedInsertions != null) {
            this.unresolvedInsertions.clear();
        }
    }
    
    public void addAction(final EntityInsertAction action) {
        ActionQueue.LOG.tracev("Adding an EntityInsertAction for [{0}] object", action.getEntityName());
        this.addInsertAction(action);
    }
    
    private void addInsertAction(final AbstractEntityInsertAction insert) {
        if (insert.isEarlyInsert()) {
            ActionQueue.LOG.tracev("Executing inserts before finding non-nullable transient entities for early insert: [{0}]", insert);
            this.executeInserts();
        }
        final NonNullableTransientDependencies nonNullableTransientDependencies = insert.findNonNullableTransientEntities();
        if (nonNullableTransientDependencies == null) {
            ActionQueue.LOG.tracev("Adding insert with no non-nullable, transient entities: [{0}]", insert);
            this.addResolvedEntityInsertAction(insert);
        }
        else {
            if (ActionQueue.LOG.isTraceEnabled()) {
                ActionQueue.LOG.tracev("Adding insert with non-nullable, transient entities; insert=[{0}], dependencies=[{1}]", insert, nonNullableTransientDependencies.toLoggableString(insert.getSession()));
            }
            if (this.unresolvedInsertions == null) {
                this.unresolvedInsertions = new UnresolvedEntityInsertActions();
            }
            this.unresolvedInsertions.addUnresolvedEntityInsertAction(insert, nonNullableTransientDependencies);
        }
    }
    
    private void addResolvedEntityInsertAction(final AbstractEntityInsertAction insert) {
        if (insert.isEarlyInsert()) {
            ActionQueue.LOG.trace("Executing insertions before resolved early-insert");
            this.executeInserts();
            ActionQueue.LOG.debug("Executing identity-insert immediately");
            this.execute(insert);
        }
        else {
            ActionQueue.LOG.trace("Adding resolved non-early insert action.");
            OrderedActions.EntityInsertAction.ensureInitialized(this);
            this.insertions.add(insert);
        }
        if (!insert.isVeto()) {
            insert.makeEntityManaged();
            if (this.unresolvedInsertions != null) {
                for (final AbstractEntityInsertAction resolvedAction : this.unresolvedInsertions.resolveDependentActions(insert.getInstance(), this.session)) {
                    this.addResolvedEntityInsertAction(resolvedAction);
                }
            }
            return;
        }
        throw new EntityActionVetoException("The EntityInsertAction was vetoed.", insert);
    }
    
    public void addAction(final EntityIdentityInsertAction action) {
        ActionQueue.LOG.tracev("Adding an EntityIdentityInsertAction for [{0}] object", action.getEntityName());
        this.addInsertAction(action);
    }
    
    public void addAction(final EntityDeleteAction action) {
        OrderedActions.EntityDeleteAction.ensureInitialized(this);
        this.deletions.add(action);
    }
    
    public void addAction(final OrphanRemovalAction action) {
        OrderedActions.OrphanRemovalAction.ensureInitialized(this);
        this.orphanRemovals.add(action);
    }
    
    public void addAction(final EntityUpdateAction action) {
        OrderedActions.EntityUpdateAction.ensureInitialized(this);
        this.updates.add(action);
    }
    
    public void addAction(final CollectionRecreateAction action) {
        OrderedActions.CollectionRecreateAction.ensureInitialized(this);
        this.collectionCreations.add(action);
    }
    
    public void addAction(final CollectionRemoveAction action) {
        if (this.orphanRemovals != null && action.getAffectedOwner() != null && this.session.getPersistenceContextInternal().getEntry(action.getAffectedOwner()).getStatus().isDeletedOrGone()) {
            for (final OrphanRemovalAction orphanRemoval : this.orphanRemovals) {
                if (orphanRemoval.getInstance() == action.getAffectedOwner()) {
                    OrderedActions.OrphanCollectionRemoveAction.ensureInitialized(this);
                    this.orphanCollectionRemovals.add(action);
                    return;
                }
            }
        }
        OrderedActions.CollectionRemoveAction.ensureInitialized(this);
        this.collectionRemovals.add(action);
    }
    
    public void addAction(final CollectionUpdateAction action) {
        OrderedActions.CollectionUpdateAction.ensureInitialized(this);
        this.collectionUpdates.add(action);
    }
    
    public void addAction(final QueuedOperationCollectionAction action) {
        OrderedActions.QueuedOperationCollectionAction.ensureInitialized(this);
        this.collectionQueuedOps.add(action);
    }
    
    public void addAction(final BulkOperationCleanupAction action) {
        this.registerCleanupActions(action);
    }
    
    private void registerCleanupActions(final Executable executable) {
        if (executable.getBeforeTransactionCompletionProcess() != null) {
            if (this.beforeTransactionProcesses == null) {
                this.beforeTransactionProcesses = new BeforeTransactionCompletionProcessQueue(this.session);
            }
            this.beforeTransactionProcesses.register(executable.getBeforeTransactionCompletionProcess());
        }
        if (this.session.getFactory().getSessionFactoryOptions().isQueryCacheEnabled()) {
            this.invalidateSpaces(executable.getPropertySpaces());
        }
        if (executable.getAfterTransactionCompletionProcess() != null) {
            if (this.afterTransactionProcesses == null) {
                this.afterTransactionProcesses = new AfterTransactionCompletionProcessQueue(this.session);
            }
            this.afterTransactionProcesses.register(executable.getAfterTransactionCompletionProcess());
        }
    }
    
    public boolean hasUnresolvedEntityInsertActions() {
        return this.unresolvedInsertions != null && !this.unresolvedInsertions.isEmpty();
    }
    
    public void checkNoUnresolvedActionsAfterOperation() throws PropertyValueException {
        if (this.unresolvedInsertions != null) {
            this.unresolvedInsertions.checkNoUnresolvedActionsAfterOperation();
        }
    }
    
    public void registerProcess(final AfterTransactionCompletionProcess process) {
        if (this.afterTransactionProcesses == null) {
            this.afterTransactionProcesses = new AfterTransactionCompletionProcessQueue(this.session);
        }
        this.afterTransactionProcesses.register(process);
    }
    
    public void registerProcess(final BeforeTransactionCompletionProcess process) {
        if (this.beforeTransactionProcesses == null) {
            this.beforeTransactionProcesses = new BeforeTransactionCompletionProcessQueue(this.session);
        }
        this.beforeTransactionProcesses.register(process);
    }
    
    public void executeInserts() throws HibernateException {
        if (this.insertions != null && !this.insertions.isEmpty()) {
            this.executeActions(this.insertions);
        }
    }
    
    public void executeActions() throws HibernateException {
        if (this.hasUnresolvedEntityInsertActions()) {
            final AbstractEntityInsertAction insertAction = this.unresolvedInsertions.getDependentEntityInsertActions().iterator().next();
            final NonNullableTransientDependencies transientEntities = insertAction.findNonNullableTransientEntities();
            final Object transientEntity = transientEntities.getNonNullableTransientEntities().iterator().next();
            final String path = transientEntities.getNonNullableTransientPropertyPaths(transientEntity).iterator().next();
            throw new TransientObjectException("Persistent instance of '" + insertAction.getEntityName() + "' with id '" + insertAction.getId() + "' references an unsaved transient instance via attribute '" + path + "' (save the transient instance before flushing)");
        }
        for (final OrderedActions action : ActionQueue.ORDERED_OPERATIONS) {
            this.executeActions(action.getActions(this));
        }
    }
    
    public void prepareActions() throws HibernateException {
        this.prepareActions(this.collectionRemovals);
        this.prepareActions(this.collectionUpdates);
        this.prepareActions(this.collectionCreations);
        this.prepareActions(this.collectionQueuedOps);
    }
    
    private void prepareActions(final ExecutableList<?> queue) throws HibernateException {
        if (queue == null) {
            return;
        }
        for (final Executable executable : queue) {
            executable.beforeExecutions();
        }
    }
    
    public void afterTransactionCompletion(final boolean success) {
        if (!this.isTransactionCoordinatorShared && this.afterTransactionProcesses != null) {
            this.afterTransactionProcesses.afterTransactionCompletion(success);
        }
    }
    
    public void beforeTransactionCompletion() {
        if (!this.isTransactionCoordinatorShared && this.beforeTransactionProcesses != null) {
            this.beforeTransactionProcesses.beforeTransactionCompletion();
            this.session.getJdbcCoordinator().executeBatch();
        }
    }
    
    public boolean areInsertionsOrDeletionsQueued() {
        return (this.insertions != null && !this.insertions.isEmpty()) || this.hasUnresolvedEntityInsertActions() || (this.deletions != null && !this.deletions.isEmpty()) || (this.orphanRemovals != null && !this.orphanRemovals.isEmpty());
    }
    
    public boolean areTablesToBeUpdated(final Set<? extends Serializable> tables) {
        if (tables.isEmpty()) {
            return false;
        }
        for (final OrderedActions action : ActionQueue.ORDERED_OPERATIONS) {
            final ExecutableList<?> list = action.getActions(this);
            if (areTablesToBeUpdated(list, tables)) {
                return true;
            }
        }
        return this.unresolvedInsertions != null && areTablesToBeUpdated(this.unresolvedInsertions, tables);
    }
    
    private static boolean areTablesToBeUpdated(final ExecutableList<?> actions, final Set<? extends Serializable> tableSpaces) {
        if (actions == null || actions.isEmpty()) {
            return false;
        }
        for (final Serializable actionSpace : actions.getQuerySpaces()) {
            if (tableSpaces.contains(actionSpace)) {
                ActionQueue.LOG.debugf("Changes must be flushed to space: %s", actionSpace);
                return true;
            }
        }
        return false;
    }
    
    private static boolean areTablesToBeUpdated(final UnresolvedEntityInsertActions actions, final Set<? extends Serializable> tableSpaces) {
        for (final Executable action : actions.getDependentEntityInsertActions()) {
            final String[] propertySpaces;
            final Serializable[] spaces = propertySpaces = action.getPropertySpaces();
            for (final Serializable space : propertySpaces) {
                if (tableSpaces.contains(space)) {
                    ActionQueue.LOG.debugf("Changes must be flushed to space: %s", space);
                    return true;
                }
            }
        }
        return false;
    }
    
    private <E extends ComparableExecutable> void executeActions(final ExecutableList<E> list) throws HibernateException {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            for (final ComparableExecutable e : list) {
                try {
                    e.execute();
                }
                finally {
                    if (e.getBeforeTransactionCompletionProcess() != null) {
                        if (this.beforeTransactionProcesses == null) {
                            this.beforeTransactionProcesses = new BeforeTransactionCompletionProcessQueue(this.session);
                        }
                        this.beforeTransactionProcesses.register(e.getBeforeTransactionCompletionProcess());
                    }
                    if (e.getAfterTransactionCompletionProcess() != null) {
                        if (this.afterTransactionProcesses == null) {
                            this.afterTransactionProcesses = new AfterTransactionCompletionProcessQueue(this.session);
                        }
                        this.afterTransactionProcesses.register(e.getAfterTransactionCompletionProcess());
                    }
                }
            }
        }
        finally {
            if (this.session.getFactory().getSessionFactoryOptions().isQueryCacheEnabled()) {
                this.invalidateSpaces(list.getQuerySpaces().toArray(new String[0]));
            }
        }
        list.clear();
        this.session.getJdbcCoordinator().executeBatch();
    }
    
    public <E extends Executable & Comparable<?>> void execute(final E executable) {
        try {
            executable.execute();
        }
        finally {
            this.registerCleanupActions(executable);
        }
    }
    
    private void invalidateSpaces(final String[] spaces) {
        if (spaces != null && spaces.length > 0) {
            for (final String space : spaces) {
                if (this.afterTransactionProcesses == null) {
                    this.afterTransactionProcesses = new AfterTransactionCompletionProcessQueue(this.session);
                }
                this.afterTransactionProcesses.addSpaceToInvalidate(space);
            }
            this.session.getFactory().getCache().getTimestampsCache().preInvalidate(spaces, this.session);
        }
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "ActionQueue[insertions=" + toString(this.insertions) + " updates=" + toString(this.updates) + " deletions=" + toString(this.deletions) + " orphanRemovals=" + toString(this.orphanRemovals) + " collectionCreations=" + toString(this.collectionCreations) + " collectionRemovals=" + toString(this.collectionRemovals) + " collectionUpdates=" + toString(this.collectionUpdates) + " collectionQueuedOps=" + toString(this.collectionQueuedOps) + " unresolvedInsertDependencies=" + this.unresolvedInsertions;
    }
    
    private static String toString(final ExecutableList<?> q) {
        return (q == null) ? "ExecutableList{size=0}" : q.toString();
    }
    
    public int numberOfCollectionRemovals() {
        if (this.collectionRemovals == null) {
            return 0;
        }
        return this.collectionRemovals.size();
    }
    
    public int numberOfCollectionUpdates() {
        if (this.collectionUpdates == null) {
            return 0;
        }
        return this.collectionUpdates.size();
    }
    
    public int numberOfCollectionCreations() {
        if (this.collectionCreations == null) {
            return 0;
        }
        return this.collectionCreations.size();
    }
    
    public int numberOfDeletions() {
        final int del = (this.deletions == null) ? 0 : this.deletions.size();
        final int orph = (this.orphanRemovals == null) ? 0 : this.orphanRemovals.size();
        return del + orph;
    }
    
    public int numberOfUpdates() {
        if (this.updates == null) {
            return 0;
        }
        return this.updates.size();
    }
    
    public int numberOfInsertions() {
        if (this.insertions == null) {
            return 0;
        }
        return this.insertions.size();
    }
    
    public TransactionCompletionProcesses getTransactionCompletionProcesses() {
        if (this.beforeTransactionProcesses == null) {
            this.beforeTransactionProcesses = new BeforeTransactionCompletionProcessQueue(this.session);
        }
        if (this.afterTransactionProcesses == null) {
            this.afterTransactionProcesses = new AfterTransactionCompletionProcessQueue(this.session);
        }
        return new TransactionCompletionProcesses(this.beforeTransactionProcesses, this.afterTransactionProcesses);
    }
    
    public void setTransactionCompletionProcesses(final TransactionCompletionProcesses processes, final boolean isTransactionCoordinatorShared) {
        this.isTransactionCoordinatorShared = isTransactionCoordinatorShared;
        this.beforeTransactionProcesses = processes.beforeTransactionCompletionProcesses;
        this.afterTransactionProcesses = processes.afterTransactionCompletionProcesses;
    }
    
    public void sortCollectionActions() {
        if (this.isOrderUpdatesEnabled()) {
            if (this.collectionCreations != null) {
                this.collectionCreations.sort();
            }
            if (this.collectionUpdates != null) {
                this.collectionUpdates.sort();
            }
            if (this.collectionQueuedOps != null) {
                this.collectionQueuedOps.sort();
            }
            if (this.collectionRemovals != null) {
                this.collectionRemovals.sort();
            }
        }
    }
    
    public void sortActions() {
        if (this.isOrderUpdatesEnabled() && this.updates != null) {
            this.updates.sort();
        }
        if (this.isOrderInsertsEnabled() && this.insertions != null) {
            this.insertions.sort();
        }
    }
    
    private boolean isOrderUpdatesEnabled() {
        return this.session.getFactory().getSessionFactoryOptions().isOrderUpdatesEnabled();
    }
    
    private boolean isOrderInsertsEnabled() {
        return this.session.getFactory().getSessionFactoryOptions().isOrderInsertsEnabled();
    }
    
    public void clearFromFlushNeededCheck(final int previousCollectionRemovalSize) {
        if (this.collectionCreations != null) {
            this.collectionCreations.clear();
        }
        if (this.collectionUpdates != null) {
            this.collectionUpdates.clear();
        }
        if (this.collectionQueuedOps != null) {
            this.collectionQueuedOps.clear();
        }
        if (this.updates != null) {
            this.updates.clear();
        }
        if (this.collectionRemovals != null && this.collectionRemovals.size() > previousCollectionRemovalSize) {
            this.collectionRemovals.removeLastN(this.collectionRemovals.size() - previousCollectionRemovalSize);
        }
    }
    
    public boolean hasAfterTransactionActions() {
        return !this.isTransactionCoordinatorShared && (this.afterTransactionProcesses != null && this.afterTransactionProcesses.hasActions());
    }
    
    public boolean hasBeforeTransactionActions() {
        return !this.isTransactionCoordinatorShared && (this.beforeTransactionProcesses != null && this.beforeTransactionProcesses.hasActions());
    }
    
    public boolean hasAnyQueuedActions() {
        return this.hasUnresolvedEntityInsertActions() || this.nonempty(this.updates) || this.nonempty(this.insertions) || this.nonempty(this.deletions) || this.nonempty(this.collectionUpdates) || this.nonempty(this.collectionQueuedOps) || this.nonempty(this.collectionRemovals) || this.nonempty(this.collectionCreations);
    }
    
    private boolean nonempty(final ExecutableList<?> list) {
        return list != null && !list.isEmpty();
    }
    
    public void unScheduleUnloadedDeletion(final Object newEntity) {
        final EntityPersister entityPersister = this.session.getEntityPersister(null, newEntity);
        final Object identifier = entityPersister.getIdentifier(newEntity, this.session);
        if (this.deletions != null) {
            for (int i = 0; i < this.deletions.size(); ++i) {
                final EntityDeleteAction action = this.deletions.get(i);
                if (action.getInstance() == null && action.getEntityName().equals(entityPersister.getEntityName()) && entityPersister.getIdentifierMapping().areEqual(action.getId(), identifier, this.session)) {
                    this.session.getPersistenceContextInternal().removeDeletedUnloadedEntityKey(this.session.generateEntityKey(identifier, entityPersister));
                    this.deletions.remove(i);
                    return;
                }
            }
        }
        throw new AssertionFailure("Unable to perform un-delete for unloaded entity delete " + entityPersister.getEntityName());
    }
    
    public void unScheduleDeletion(final EntityEntry entry, Object rescuedEntity) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(rescuedEntity);
        if (lazyInitializer != null && !lazyInitializer.isUninitialized()) {
            rescuedEntity = lazyInitializer.getImplementation(this.session);
        }
        if (this.deletions != null) {
            for (int i = 0; i < this.deletions.size(); ++i) {
                final EntityDeleteAction action = this.deletions.get(i);
                if (action.getInstance() == rescuedEntity) {
                    this.deletions.remove(i);
                    return;
                }
            }
        }
        if (this.orphanRemovals != null) {
            for (int i = 0; i < this.orphanRemovals.size(); ++i) {
                final EntityDeleteAction action = this.orphanRemovals.get(i);
                if (action.getInstance() == rescuedEntity) {
                    this.orphanRemovals.remove(i);
                    return;
                }
            }
        }
        throw new AssertionFailure("Unable to perform un-delete for instance " + entry.getEntityName());
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        ActionQueue.LOG.trace("Serializing action-queue");
        if (this.unresolvedInsertions == null) {
            this.unresolvedInsertions = new UnresolvedEntityInsertActions();
        }
        this.unresolvedInsertions.serialize(oos);
        for (final OrderedActions action : ActionQueue.ORDERED_OPERATIONS) {
            final ExecutableList<?> l = action.getActions(this);
            if (l == null) {
                oos.writeBoolean(false);
            }
            else {
                oos.writeBoolean(true);
                l.writeExternal(oos);
            }
        }
    }
    
    public static ActionQueue deserialize(final ObjectInputStream ois, final EventSource session) throws IOException, ClassNotFoundException {
        final boolean traceEnabled = ActionQueue.LOG.isTraceEnabled();
        if (traceEnabled) {
            ActionQueue.LOG.trace("Deserializing action-queue");
        }
        final ActionQueue rtn = new ActionQueue(session);
        rtn.unresolvedInsertions = UnresolvedEntityInsertActions.deserialize(ois, session);
        for (final OrderedActions action : ActionQueue.ORDERED_OPERATIONS) {
            ExecutableList<?> l = action.getActions(rtn);
            final boolean notNull = ois.readBoolean();
            if (notNull) {
                if (l == null) {
                    action.ensureInitialized(rtn);
                    l = action.getActions(rtn);
                }
                l.readExternal(ois);
                if (traceEnabled) {
                    ActionQueue.LOG.tracev("Deserialized [{0}] entries", (Object)l.size());
                }
                l.afterDeserialize(session);
            }
        }
        return rtn;
    }
    
    static {
        LOG = CoreLogging.messageLogger(ActionQueue.class);
        ORDERED_OPERATIONS = OrderedActions.values();
    }
    
    private enum OrderedActions
    {
        OrphanCollectionRemoveAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.orphanCollectionRemovals;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.orphanCollectionRemovals == null) {
                    instance.orphanCollectionRemovals = new ExecutableList<CollectionRemoveAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        OrphanRemovalAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.orphanRemovals;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.orphanRemovals == null) {
                    instance.orphanRemovals = new ExecutableList<OrphanRemovalAction>(false);
                }
            }
        }, 
        EntityInsertAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.insertions;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.insertions == null) {
                    instance.insertions = (instance.isOrderInsertsEnabled() ? new ExecutableList<AbstractEntityInsertAction>(InsertActionSorter.INSTANCE) : new ExecutableList<AbstractEntityInsertAction>(false));
                }
            }
        }, 
        EntityUpdateAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.updates;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.updates == null) {
                    instance.updates = new ExecutableList<EntityUpdateAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        QueuedOperationCollectionAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.collectionQueuedOps;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.collectionQueuedOps == null) {
                    instance.collectionQueuedOps = new ExecutableList<QueuedOperationCollectionAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        CollectionRemoveAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.collectionRemovals;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.collectionRemovals == null) {
                    instance.collectionRemovals = new ExecutableList<CollectionRemoveAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        CollectionUpdateAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.collectionUpdates;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.collectionUpdates == null) {
                    instance.collectionUpdates = new ExecutableList<CollectionUpdateAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        CollectionRecreateAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.collectionCreations;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.collectionCreations == null) {
                    instance.collectionCreations = new ExecutableList<CollectionRecreateAction>(instance.isOrderUpdatesEnabled());
                }
            }
        }, 
        EntityDeleteAction {
            @Override
            public ExecutableList<?> getActions(final ActionQueue instance) {
                return instance.deletions;
            }
            
            @Override
            public void ensureInitialized(final ActionQueue instance) {
                if (instance.deletions == null) {
                    instance.deletions = new ExecutableList<EntityDeleteAction>(false);
                }
            }
        };
        
        public abstract ExecutableList<?> getActions(final ActionQueue p0);
        
        public abstract void ensureInitialized(final ActionQueue p0);
    }
    
    private abstract static class AbstractTransactionCompletionProcessQueue<T>
    {
        protected SessionImplementor session;
        protected ConcurrentLinkedQueue<T> processes;
        
        private AbstractTransactionCompletionProcessQueue(final SessionImplementor session) {
            this.processes = new ConcurrentLinkedQueue<T>();
            this.session = session;
        }
        
        public void register(final T process) {
            if (process != null) {
                this.processes.add(process);
            }
        }
        
        public boolean hasActions() {
            return !this.processes.isEmpty();
        }
    }
    
    private static class BeforeTransactionCompletionProcessQueue extends AbstractTransactionCompletionProcessQueue<BeforeTransactionCompletionProcess>
    {
        private BeforeTransactionCompletionProcessQueue(final SessionImplementor session) {
            super(session);
        }
        
        public void beforeTransactionCompletion() {
            BeforeTransactionCompletionProcess process;
            while ((process = (BeforeTransactionCompletionProcess)this.processes.poll()) != null) {
                try {
                    process.doBeforeTransactionCompletion(this.session);
                    continue;
                }
                catch (final HibernateException he) {
                    throw he;
                }
                catch (final Exception e) {
                    throw new HibernateException("Unable to perform beforeTransactionCompletion callback: " + e.getMessage(), (Throwable)e);
                }
                break;
            }
        }
    }
    
    private static class AfterTransactionCompletionProcessQueue extends AbstractTransactionCompletionProcessQueue<AfterTransactionCompletionProcess>
    {
        private final Set<String> querySpacesToInvalidate;
        
        private AfterTransactionCompletionProcessQueue(final SessionImplementor session) {
            super(session);
            this.querySpacesToInvalidate = new HashSet<String>();
        }
        
        public void addSpaceToInvalidate(final String space) {
            this.querySpacesToInvalidate.add(space);
        }
        
        public void afterTransactionCompletion(final boolean success) {
            AfterTransactionCompletionProcess process;
            while ((process = (AfterTransactionCompletionProcess)this.processes.poll()) != null) {
                try {
                    process.doAfterTransactionCompletion(success, this.session);
                    continue;
                }
                catch (final CacheException ce) {
                    ActionQueue.LOG.unableToReleaseCacheLock(ce);
                    continue;
                }
                catch (final Exception e) {
                    throw new HibernateException("Unable to perform afterTransactionCompletion callback: " + e.getMessage(), (Throwable)e);
                }
                break;
            }
            if (this.session.getFactory().getSessionFactoryOptions().isQueryCacheEnabled()) {
                this.session.getFactory().getCache().getTimestampsCache().invalidate(this.querySpacesToInvalidate.toArray(new String[0]), this.session);
            }
            this.querySpacesToInvalidate.clear();
        }
    }
    
    public static class TransactionCompletionProcesses
    {
        private final BeforeTransactionCompletionProcessQueue beforeTransactionCompletionProcesses;
        private final AfterTransactionCompletionProcessQueue afterTransactionCompletionProcesses;
        
        private TransactionCompletionProcesses(final BeforeTransactionCompletionProcessQueue beforeTransactionCompletionProcessQueue, final AfterTransactionCompletionProcessQueue afterTransactionCompletionProcessQueue) {
            this.beforeTransactionCompletionProcesses = beforeTransactionCompletionProcessQueue;
            this.afterTransactionCompletionProcesses = afterTransactionCompletionProcessQueue;
        }
    }
    
    private static class InsertActionSorter implements ExecutableList.Sorter<AbstractEntityInsertAction>
    {
        public static final InsertActionSorter INSTANCE;
        
        public InsertActionSorter() {
        }
        
        @Override
        public void sort(final List<AbstractEntityInsertAction> insertions) {
            final int insertInfoCount = insertions.size();
            final InsertInfo[] insertInfos = new InsertInfo[insertInfoCount];
            final IdentityHashMap<Object, InsertInfo> insertInfosByEntity = new IdentityHashMap<Object, InsertInfo>(insertInfos.length);
            for (int i = 0; i < insertInfoCount; ++i) {
                final AbstractEntityInsertAction insertAction = insertions.get(i);
                final InsertInfo insertInfo = new InsertInfo(insertAction, i);
                insertInfosByEntity.put(insertAction.getInstance(), insertInfo);
                insertInfos[i] = insertInfo;
            }
            for (int i = 0; i < insertInfoCount; ++i) {
                insertInfos[i].buildDirectDependencies(insertInfosByEntity);
            }
            for (int i = 0; i < insertInfoCount; ++i) {
                insertInfos[i].propagateChildDependencies();
            }
            final Set<InsertInfo> visited = new HashSet<InsertInfo>();
            final Map<String, EntityInsertGroup> insertInfosByEntityName = new LinkedHashMap<String, EntityInsertGroup>();
            for (final InsertInfo insertInfo2 : insertInfos) {
                insertInfo2.buildTransitiveDependencies(visited);
                final String entityName = insertInfo2.insertAction.getPersister().getEntityName();
                EntityInsertGroup entityInsertGroup = insertInfosByEntityName.get(entityName);
                if (entityInsertGroup == null) {
                    insertInfosByEntityName.put(entityName, entityInsertGroup = new EntityInsertGroup(entityName));
                }
                entityInsertGroup.add(insertInfo2);
            }
            final Set<String> scheduledEntityNames = new HashSet<String>(insertInfosByEntityName.size());
            int schedulePosition = 0;
            int lastScheduleSize;
            do {
                lastScheduleSize = scheduledEntityNames.size();
                final Iterator<EntityInsertGroup> iterator = insertInfosByEntityName.values().iterator();
                while (iterator.hasNext()) {
                    final EntityInsertGroup insertGroup = iterator.next();
                    if (scheduledEntityNames.containsAll(insertGroup.dependentEntityNames)) {
                        schedulePosition = this.schedule(insertInfos, insertGroup.insertInfos, schedulePosition);
                        scheduledEntityNames.add(insertGroup.entityName);
                        iterator.remove();
                    }
                }
            } while (lastScheduleSize != scheduledEntityNames.size());
            if (!insertInfosByEntityName.isEmpty()) {
                ActionQueue.LOG.warn("The batch containing " + insertions.size() + " statements could not be sorted. This might indicate a circular entity relationship.");
            }
            insertions.clear();
            for (final InsertInfo insertInfo3 : insertInfos) {
                insertions.add(insertInfo3.insertAction);
            }
        }
        
        private int schedule(final InsertInfo[] insertInfos, final List<InsertInfo> insertInfosToSchedule, final int schedulePosition) {
            final InsertInfo[] newInsertInfos = new InsertInfo[insertInfos.length];
            final BitSet bitSet = new BitSet(insertInfos.length);
            int smallestScheduledIndex = -1;
            int biggestScheduledIndex = -1;
            for (int i = 0; i < insertInfosToSchedule.size(); ++i) {
                final int index = insertInfosToSchedule.get(i).index;
                bitSet.set(index);
                smallestScheduledIndex = Math.min(smallestScheduledIndex, index);
                biggestScheduledIndex = Math.max(biggestScheduledIndex, index);
            }
            final int nextSchedulePosition = schedulePosition + insertInfosToSchedule.size();
            if (smallestScheduledIndex == schedulePosition && biggestScheduledIndex == nextSchedulePosition) {
                return nextSchedulePosition;
            }
            int shiftSchedulePosition = nextSchedulePosition;
            for (int j = 0; j < insertInfosToSchedule.size(); ++j) {
                final InsertInfo insertInfoToSchedule = insertInfosToSchedule.get(j);
                final int targetSchedulePosition = schedulePosition + j;
                newInsertInfos[targetSchedulePosition] = insertInfoToSchedule;
                insertInfoToSchedule.index = targetSchedulePosition;
                final InsertInfo oldInsertInfo = insertInfos[targetSchedulePosition];
                if (!bitSet.get(targetSchedulePosition)) {
                    oldInsertInfo.index = shiftSchedulePosition;
                    bitSet.set(targetSchedulePosition);
                    newInsertInfos[shiftSchedulePosition++] = oldInsertInfo;
                }
            }
            ++biggestScheduledIndex;
            for (int j = bitSet.nextClearBit(schedulePosition); j < biggestScheduledIndex; ++j) {
                if (!bitSet.get(j)) {
                    final InsertInfo insertInfo = insertInfos[j];
                    insertInfo.index = shiftSchedulePosition;
                    newInsertInfos[shiftSchedulePosition++] = insertInfo;
                }
            }
            System.arraycopy(newInsertInfos, schedulePosition, insertInfos, schedulePosition, biggestScheduledIndex - schedulePosition);
            return nextSchedulePosition;
        }
        
        static {
            INSTANCE = new InsertActionSorter();
        }
        
        private static class InsertInfo
        {
            private final AbstractEntityInsertAction insertAction;
            private Set<InsertInfo> transitiveIncomingDependencies;
            private Set<InsertInfo> outgoingDependencies;
            private int index;
            
            public InsertInfo(final AbstractEntityInsertAction insertAction, final int index) {
                this.insertAction = insertAction;
                this.index = index;
            }
            
            public void buildDirectDependencies(final IdentityHashMap<Object, InsertInfo> insertInfosByEntity) {
                final Object[] propertyValues = this.insertAction.getState();
                final Type[] propertyTypes = this.insertAction.getPersister().getPropertyTypes();
                for (int i = 0, propertyTypesLength = propertyTypes.length; i < propertyTypesLength; ++i) {
                    this.addDirectDependency(propertyTypes[i], propertyValues[i], insertInfosByEntity);
                }
            }
            
            public void propagateChildDependencies() {
                if (this.outgoingDependencies != null) {
                    for (final InsertInfo childDependency : this.outgoingDependencies) {
                        if (childDependency.transitiveIncomingDependencies == null) {
                            childDependency.transitiveIncomingDependencies = new HashSet<InsertInfo>();
                        }
                        childDependency.transitiveIncomingDependencies.add(this);
                    }
                }
            }
            
            public void buildTransitiveDependencies(final Set<InsertInfo> visited) {
                if (this.transitiveIncomingDependencies != null) {
                    visited.addAll(this.transitiveIncomingDependencies);
                    for (final InsertInfo insertInfo : this.transitiveIncomingDependencies.toArray(new InsertInfo[0])) {
                        insertInfo.addTransitiveDependencies(this, visited);
                    }
                    visited.clear();
                }
            }
            
            public void addTransitiveDependencies(final InsertInfo origin, final Set<InsertInfo> visited) {
                if (this.transitiveIncomingDependencies != null) {
                    for (final InsertInfo insertInfo : this.transitiveIncomingDependencies) {
                        if (visited.add(insertInfo)) {
                            origin.transitiveIncomingDependencies.add(insertInfo);
                            insertInfo.addTransitiveDependencies(origin, visited);
                        }
                    }
                }
            }
            
            private void addDirectDependency(final Type type, final Object value, final IdentityHashMap<Object, InsertInfo> insertInfosByEntity) {
                if (value == null) {
                    return;
                }
                if (type instanceof EntityType) {
                    final EntityType entityType = (EntityType)type;
                    final InsertInfo insertInfo = insertInfosByEntity.get(value);
                    if (insertInfo != null) {
                        if (entityType.isOneToOne() && entityType.getForeignKeyDirection() == ForeignKeyDirection.TO_PARENT) {
                            if (!entityType.isReferenceToPrimaryKey()) {
                                if (this.outgoingDependencies == null) {
                                    this.outgoingDependencies = new HashSet<InsertInfo>();
                                }
                                this.outgoingDependencies.add(insertInfo);
                            }
                        }
                        else {
                            if (this.transitiveIncomingDependencies == null) {
                                this.transitiveIncomingDependencies = new HashSet<InsertInfo>();
                            }
                            this.transitiveIncomingDependencies.add(insertInfo);
                        }
                    }
                }
                else if (type instanceof CollectionType) {
                    final CollectionType collectionType = (CollectionType)type;
                    final PluralAttributeMapping pluralAttributeMapping = this.insertAction.getSession().getFactory().getMappingMetamodel().getCollectionDescriptor(collectionType.getRole()).getAttributeMapping();
                    if (pluralAttributeMapping.getCollectionDescriptor().isOneToMany() && pluralAttributeMapping.getElementDescriptor() instanceof EntityCollectionPart) {
                        final Iterator<?> elementsIterator = collectionType.getElementsIterator(value);
                        while (elementsIterator.hasNext()) {
                            final Object element = elementsIterator.next();
                            final InsertInfo insertInfo2 = insertInfosByEntity.get(element);
                            if (insertInfo2 != null) {
                                if (this.outgoingDependencies == null) {
                                    this.outgoingDependencies = new HashSet<InsertInfo>();
                                }
                                this.outgoingDependencies.add(insertInfo2);
                            }
                        }
                    }
                }
                else if (type instanceof ComponentType) {
                    final ComponentType compositeType = (ComponentType)type;
                    final SharedSessionContractImplementor session = this.insertAction.getSession();
                    final Object[] componentValues = compositeType.getPropertyValues(value, session);
                    for (int j = 0; j < componentValues.length; ++j) {
                        final Type componentValueType = compositeType.getSubtypes()[j];
                        final Object componentValue = componentValues[j];
                        this.addDirectDependency(componentValueType, componentValue, insertInfosByEntity);
                    }
                }
            }
            
            @EnsuresNonNullIf(expression = { "#1" }, result = true)
            @Pure
            @Override
            public boolean equals(final Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || this.getClass() != o.getClass()) {
                    return false;
                }
                final InsertInfo that = (InsertInfo)o;
                return this.insertAction.equals(that.insertAction);
            }
            
            @Pure
            @Override
            public int hashCode() {
                return this.insertAction.hashCode();
            }
            
            @SideEffectFree
            @Override
            public String toString() {
                return "InsertInfo{insertAction=" + this.insertAction;
            }
        }
        
        public static class EntityInsertGroup
        {
            private final String entityName;
            private final List<InsertInfo> insertInfos;
            private final Set<String> dependentEntityNames;
            
            public EntityInsertGroup(final String entityName) {
                this.insertInfos = new ArrayList<InsertInfo>();
                this.dependentEntityNames = new HashSet<String>();
                this.entityName = entityName;
            }
            
            public void add(final InsertInfo insertInfo) {
                this.insertInfos.add(insertInfo);
                if (insertInfo.transitiveIncomingDependencies != null) {
                    for (final InsertInfo dependency : insertInfo.transitiveIncomingDependencies) {
                        this.dependentEntityNames.add(dependency.insertAction.getEntityName());
                    }
                }
            }
            
            @SideEffectFree
            @Override
            public String toString() {
                return "EntityInsertGroup{entityName='" + this.entityName + "'}";
            }
        }
    }
}
