// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentitySet;
import java.util.Iterator;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientPropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.IdentityHashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.NonNullableTransientDependencies;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class UnresolvedEntityInsertActions
{
    private static final CoreMessageLogger LOG;
    private static final int INIT_SIZE = 5;
    private final Map<AbstractEntityInsertAction, NonNullableTransientDependencies> dependenciesByAction;
    private final Map<Object, Set<AbstractEntityInsertAction>> dependentActionsByTransientEntity;
    
    public UnresolvedEntityInsertActions() {
        this.dependenciesByAction = new IdentityHashMap<AbstractEntityInsertAction, NonNullableTransientDependencies>(5);
        this.dependentActionsByTransientEntity = new IdentityHashMap<Object, Set<AbstractEntityInsertAction>>(5);
    }
    
    public void addUnresolvedEntityInsertAction(final AbstractEntityInsertAction insert, final NonNullableTransientDependencies dependencies) {
        if (dependencies == null || dependencies.isEmpty()) {
            throw new IllegalArgumentException("Attempt to add an unresolved insert action that has no non-nullable transient entities.");
        }
        if (UnresolvedEntityInsertActions.LOG.isTraceEnabled()) {
            UnresolvedEntityInsertActions.LOG.tracev("Adding insert with non-nullable, transient entities; insert=[{0}], dependencies=[{1}]", insert, dependencies.toLoggableString(insert.getSession()));
        }
        this.dependenciesByAction.put(insert, dependencies);
        this.addDependenciesByTransientEntity(insert, dependencies);
    }
    
    public Iterable<AbstractEntityInsertAction> getDependentEntityInsertActions() {
        return this.dependenciesByAction.keySet();
    }
    
    public void checkNoUnresolvedActionsAfterOperation() throws PropertyValueException {
        if (this.isEmpty()) {
            UnresolvedEntityInsertActions.LOG.trace("No entity insert actions have non-nullable, transient entity dependencies.");
            return;
        }
        final AbstractEntityInsertAction firstDependentAction = this.dependenciesByAction.keySet().iterator().next();
        this.logCannotResolveNonNullableTransientDependencies(firstDependentAction.getSession());
        final NonNullableTransientDependencies nonNullableTransientDependencies = this.dependenciesByAction.get(firstDependentAction);
        final Object firstTransientDependency = nonNullableTransientDependencies.getNonNullableTransientEntities().iterator().next();
        final String firstPropertyPath = nonNullableTransientDependencies.getNonNullableTransientPropertyPaths(firstTransientDependency).iterator().next();
        throw new TransientPropertyValueException("Not-null property references a transient value - transient instance must be saved before current operation", firstDependentAction.getSession().guessEntityName(firstTransientDependency), firstDependentAction.getEntityName(), firstPropertyPath);
    }
    
    private void logCannotResolveNonNullableTransientDependencies(final SharedSessionContractImplementor session) {
        for (Map.Entry<Object, Set<AbstractEntityInsertAction>> entry : this.dependentActionsByTransientEntity.entrySet()) {
            final Object transientEntity = entry.getKey();
            final String transientEntityName = session.guessEntityName(transientEntity);
            final Object transientEntityId = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(transientEntityName).getIdentifier(transientEntity, session);
            final String transientEntityString = MessageHelper.infoString(transientEntityName, transientEntityId);
            final Set<String> dependentEntityStrings = new TreeSet<String>();
            final Set<String> nonNullableTransientPropertyPaths = new TreeSet<String>();
            for (AbstractEntityInsertAction dependentAction : entry.getValue()) {
                dependentEntityStrings.add(MessageHelper.infoString(dependentAction.getEntityName(), dependentAction.getId()));
                for (String path : this.dependenciesByAction.get(dependentAction).getNonNullableTransientPropertyPaths(transientEntity)) {
                    final String fullPath = dependentAction.getEntityName() + "." + path;
                    nonNullableTransientPropertyPaths.add(fullPath);
                }
            }
            UnresolvedEntityInsertActions.LOG.cannotResolveNonNullableTransientDependencies(transientEntityString, dependentEntityStrings, nonNullableTransientPropertyPaths);
        }
    }
    
    public boolean isEmpty() {
        return this.dependenciesByAction.isEmpty();
    }
    
    private void addDependenciesByTransientEntity(final AbstractEntityInsertAction insert, final NonNullableTransientDependencies dependencies) {
        for (final Object transientEntity : dependencies.getNonNullableTransientEntities()) {
            Set<AbstractEntityInsertAction> dependentActions = this.dependentActionsByTransientEntity.get(transientEntity);
            if (dependentActions == null) {
                dependentActions = new IdentitySet<AbstractEntityInsertAction>();
                this.dependentActionsByTransientEntity.put(transientEntity, dependentActions);
            }
            dependentActions.add(insert);
        }
    }
    
    public Set<AbstractEntityInsertAction> resolveDependentActions(final Object managedEntity, final SessionImplementor session) {
        final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(managedEntity);
        if (entityEntry.getStatus() != Status.MANAGED && entityEntry.getStatus() != Status.READ_ONLY) {
            throw new IllegalArgumentException("EntityEntry did not have status MANAGED or READ_ONLY: " + entityEntry);
        }
        final boolean traceEnabled = UnresolvedEntityInsertActions.LOG.isTraceEnabled();
        final Set<AbstractEntityInsertAction> dependentActions = this.dependentActionsByTransientEntity.remove(managedEntity);
        if (dependentActions == null) {
            if (traceEnabled) {
                UnresolvedEntityInsertActions.LOG.tracev("No unresolved entity inserts that depended on [{0}]", MessageHelper.infoString(entityEntry.getEntityName(), entityEntry.getId()));
            }
            return Collections.emptySet();
        }
        final Set<AbstractEntityInsertAction> resolvedActions = new IdentitySet<AbstractEntityInsertAction>();
        if (traceEnabled) {
            UnresolvedEntityInsertActions.LOG.tracev("Unresolved inserts before resolving [{0}]: [{1}]", MessageHelper.infoString(entityEntry.getEntityName(), entityEntry.getId()), this.toString());
        }
        for (final AbstractEntityInsertAction dependentAction : dependentActions) {
            if (traceEnabled) {
                UnresolvedEntityInsertActions.LOG.tracev("Resolving insert [{0}] dependency on [{1}]", MessageHelper.infoString(dependentAction.getEntityName(), dependentAction.getId()), MessageHelper.infoString(entityEntry.getEntityName(), entityEntry.getId()));
            }
            final NonNullableTransientDependencies dependencies = this.dependenciesByAction.get(dependentAction);
            dependencies.resolveNonNullableTransientEntity(managedEntity);
            if (dependencies.isEmpty()) {
                if (traceEnabled) {
                    UnresolvedEntityInsertActions.LOG.tracev("Resolving insert [{0}] (only depended on [{1}])", dependentAction, MessageHelper.infoString(entityEntry.getEntityName(), entityEntry.getId()));
                }
                this.dependenciesByAction.remove(dependentAction);
                resolvedActions.add(dependentAction);
            }
        }
        if (traceEnabled) {
            UnresolvedEntityInsertActions.LOG.tracev("Unresolved inserts after resolving [{0}]: [{1}]", MessageHelper.infoString(entityEntry.getEntityName(), entityEntry.getId()), this.toString());
        }
        return resolvedActions;
    }
    
    public void clear() {
        this.dependenciesByAction.clear();
        this.dependentActionsByTransientEntity.clear();
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.getClass().getSimpleName()).append('[');
        for (final Map.Entry<AbstractEntityInsertAction, NonNullableTransientDependencies> entry : this.dependenciesByAction.entrySet()) {
            final AbstractEntityInsertAction insert = entry.getKey();
            final NonNullableTransientDependencies dependencies = entry.getValue();
            sb.append("[insert=").append(insert).append(" dependencies=[").append(dependencies.toLoggableString(insert.getSession())).append("]");
        }
        sb.append(']');
        return sb.toString();
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        final int queueSize = this.dependenciesByAction.size();
        UnresolvedEntityInsertActions.LOG.tracev("Starting serialization of [{0}] unresolved insert entries", (Object)queueSize);
        oos.writeInt(queueSize);
        for (final AbstractEntityInsertAction unresolvedAction : this.dependenciesByAction.keySet()) {
            oos.writeObject(unresolvedAction);
        }
    }
    
    public static UnresolvedEntityInsertActions deserialize(final ObjectInputStream ois, final EventSource session) throws IOException, ClassNotFoundException {
        final UnresolvedEntityInsertActions rtn = new UnresolvedEntityInsertActions();
        final int queueSize = ois.readInt();
        UnresolvedEntityInsertActions.LOG.tracev("Starting deserialization of [{0}] unresolved insert entries", (Object)queueSize);
        for (int i = 0; i < queueSize; ++i) {
            final AbstractEntityInsertAction unresolvedAction = (AbstractEntityInsertAction)ois.readObject();
            unresolvedAction.afterDeserialize(session);
            rtn.addUnresolvedEntityInsertAction(unresolvedAction, unresolvedAction.findNonNullableTransientEntities());
        }
        return rtn;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, UnresolvedEntityInsertActions.class.getName());
    }
}
