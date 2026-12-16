// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class Cascade
{
    private static final CoreMessageLogger LOG;
    
    private Cascade() {
    }
    
    public static <T> void cascade(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final EntityPersister persister, final Object parent) throws HibernateException {
        cascade(action, cascadePoint, eventSource, persister, parent, (T)null);
    }
    
    public static <T> void cascade(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final EntityPersister persister, final Object parent, final T anything) throws HibernateException {
        if (persister.hasCascades() || action == CascadingActions.CHECK_ON_FLUSH) {
            final boolean traceEnabled = Cascade.LOG.isTraceEnabled();
            if (traceEnabled) {
                Cascade.LOG.tracev("Processing cascade {0} for: {1}", action, persister.getEntityName());
            }
            final PersistenceContext persistenceContext = eventSource.getPersistenceContextInternal();
            final boolean enhancedForLazyLoading = persister.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
            EntityEntry entry;
            Set<String> dirtyAttributes;
            if (enhancedForLazyLoading) {
                entry = persistenceContext.getEntry(parent);
                if (entry != null && entry.getLoadedState() == null && entry.getStatus() == Status.MANAGED) {
                    final SelfDirtinessTracker selfDirtinessTracker = ManagedTypeHelper.asSelfDirtinessTrackerOrNull(parent);
                    if (selfDirtinessTracker == null) {
                        return;
                    }
                    if (ManagedTypeHelper.asManagedEntity(parent).$$_hibernate_useTracker()) {
                        dirtyAttributes = Set.of(selfDirtinessTracker.$$_hibernate_getDirtyAttributes());
                    }
                    else {
                        dirtyAttributes = null;
                    }
                }
                else {
                    dirtyAttributes = null;
                }
            }
            else {
                dirtyAttributes = null;
                entry = null;
            }
            final Type[] types = persister.getPropertyTypes();
            final String[] propertyNames = persister.getPropertyNames();
            final CascadeStyle[] cascadeStyles = persister.getPropertyCascadeStyles();
            final boolean hasUninitializedLazyProperties = persister.hasUninitializedLazyProperties(parent);
            for (int i = 0; i < types.length; ++i) {
                final String propertyName = propertyNames[i];
                if (dirtyAttributes != null && !dirtyAttributes.contains(propertyName)) {
                    return;
                }
                final CascadeStyle style = cascadeStyles[i];
                final Type type = types[i];
                final boolean isUninitializedProperty = hasUninitializedLazyProperties && !persister.getBytecodeEnhancementMetadata().isAttributeLoaded(parent, propertyName);
                if (style.doCascade(action)) {
                    Object child;
                    if (isUninitializedProperty) {
                        assert enhancedForLazyLoading;
                        if (entry == null) {
                            continue;
                        }
                        if (type instanceof CollectionType) {
                            final CollectionType collectionType = (CollectionType)type;
                            child = collectionType.getCollection(collectionType.getKeyOfOwner(parent, eventSource), eventSource, parent, null);
                        }
                        else {
                            if (type instanceof AnyType || type instanceof ComponentType) {
                                throw new UnsupportedOperationException("Lazy components are not supported.");
                            }
                            if (!action.performOnLazyProperty() || !(type instanceof EntityType)) {
                                continue;
                            }
                            final LazyAttributeLoadingInterceptor interceptor = persister.getBytecodeEnhancementMetadata().extractInterceptor(parent);
                            child = interceptor.fetchAttribute(parent, propertyName);
                        }
                    }
                    else {
                        child = persister.getValue(parent, i);
                    }
                    cascadeProperty(action, cascadePoint, eventSource, null, parent, child, type, style, propertyName, anything, false);
                }
                else if (action.deleteOrphans() && !isUninitializedProperty && isLogicalOneToOne(type)) {
                    cascadeLogicalOneToOneOrphanRemoval(action, eventSource, null, parent, persister.getValue(parent, i), type, style, propertyName, false);
                }
            }
            if (traceEnabled) {
                Cascade.LOG.tracev("Done processing cascade {0} for: {1}", action, persister.getEntityName());
            }
        }
    }
    
    private static <T> void cascadeProperty(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, List<String> componentPath, final Object parent, final Object child, final Type type, final CascadeStyle style, final String propertyName, final T anything, final boolean isCascadeDeleteEnabled) throws HibernateException {
        if (child != null) {
            if (type instanceof EntityType || type instanceof CollectionType || type instanceof AnyType) {
                final AssociationType associationType = (AssociationType)type;
                final boolean unownedTransient = eventSource.getSessionFactory().getSessionFactoryOptions().isUnownedAssociationTransientCheck();
                if (cascadeAssociationNow(action, cascadePoint, associationType, eventSource.getFactory(), unownedTransient)) {
                    cascadeAssociation(action, cascadePoint, eventSource, componentPath, parent, child, type, style, anything, isCascadeDeleteEnabled);
                }
            }
            else if (type instanceof ComponentType) {
                if (componentPath == null && propertyName != null) {
                    componentPath = new ArrayList<String>();
                }
                if (componentPath != null) {
                    componentPath.add(propertyName);
                }
                cascadeComponent(action, cascadePoint, eventSource, componentPath, parent, child, (CompositeType)type, anything);
                if (componentPath != null) {
                    componentPath.remove(componentPath.size() - 1);
                }
            }
        }
        if (isLogicalOneToOne(type)) {
            cascadeLogicalOneToOneOrphanRemoval(action, eventSource, componentPath, parent, child, type, style, propertyName, isCascadeDeleteEnabled);
        }
    }
    
    private static <T> void cascadeLogicalOneToOneOrphanRemoval(final CascadingAction<T> action, final EventSource eventSource, final List<String> componentPath, final Object parent, final Object child, final Type type, final CascadeStyle style, final String propertyName, final boolean isCascadeDeleteEnabled) throws HibernateException {
        if (style.hasOrphanDelete() && action.deleteOrphans()) {
            final PersistenceContext persistenceContext = eventSource.getPersistenceContextInternal();
            final EntityEntry entry = persistenceContext.getEntry(parent);
            if (entry != null && entry.getStatus() != Status.SAVING) {
                Object loadedValue;
                if (componentPath == null) {
                    loadedValue = entry.getLoadedValue(propertyName);
                }
                else {
                    final Type propertyType = entry.getPersister().getPropertyType(componentPath.get(0));
                    if (propertyType instanceof ComponentType) {
                        loadedValue = entry.getLoadedValue(componentPath.get(0));
                        ComponentType componentType = (ComponentType)propertyType;
                        if (componentPath.size() != 1) {
                            for (int i = 1; i < componentPath.size(); ++i) {
                                final int subPropertyIndex = componentType.getPropertyIndex(componentPath.get(i));
                                loadedValue = componentType.getPropertyValue(loadedValue, subPropertyIndex);
                                componentType = (ComponentType)componentType.getSubtypes()[subPropertyIndex];
                            }
                        }
                        loadedValue = componentType.getPropertyValue(loadedValue, componentType.getPropertyIndex(propertyName));
                    }
                    else {
                        loadedValue = null;
                    }
                }
                if (child == null || (loadedValue != null && child != loadedValue)) {
                    EntityEntry valueEntry = persistenceContext.getEntry(loadedValue);
                    if (valueEntry == null && ManagedTypeHelper.isHibernateProxy(loadedValue)) {
                        loadedValue = persistenceContext.unproxyAndReassociate(loadedValue);
                        valueEntry = persistenceContext.getEntry(loadedValue);
                        if (child == loadedValue) {
                            return;
                        }
                    }
                    if (valueEntry != null) {
                        final EntityPersister persister = valueEntry.getPersister();
                        final String entityName = persister.getEntityName();
                        if (Cascade.LOG.isTraceEnabled()) {
                            Cascade.LOG.tracev("Deleting orphaned entity instance: {0}", MessageHelper.infoString(entityName, persister.getIdentifier(loadedValue, eventSource)));
                        }
                        if (type instanceof CollectionType || (type instanceof OneToOneType && ((OneToOneType)type).getForeignKeyDirection() == ForeignKeyDirection.TO_PARENT)) {
                            eventSource.removeOrphanBeforeUpdates(entityName, loadedValue);
                        }
                        else {
                            eventSource.delete(entityName, loadedValue, isCascadeDeleteEnabled, DeleteContext.create());
                        }
                    }
                }
            }
        }
    }
    
    private static boolean isLogicalOneToOne(final Type type) {
        return type instanceof EntityType && ((EntityType)type).isLogicalOneToOne();
    }
    
    private static boolean cascadeAssociationNow(final CascadingAction<?> action, final CascadePoint cascadePoint, final AssociationType associationType, final SessionFactoryImplementor factory, final boolean unownedTransient) {
        return associationType.getForeignKeyDirection().cascadeNow(cascadePoint) && (action != CascadingActions.CHECK_ON_FLUSH || unownedTransient || !isUnownedAssociation(associationType, factory));
    }
    
    private static boolean isUnownedAssociation(final AssociationType associationType, final SessionFactoryImplementor factory) {
        if (associationType instanceof ManyToOneType) {
            final ManyToOneType manyToOne = (ManyToOneType)associationType;
            return manyToOne.isLogicalOneToOne() && manyToOne.getRHSUniqueKeyPropertyName() != null;
        }
        if (associationType instanceof OneToOneType) {
            final OneToOneType oneToOne = (OneToOneType)associationType;
            return oneToOne.isNullable() && oneToOne.getRHSUniqueKeyPropertyName() != null;
        }
        return associationType instanceof CollectionType && ((CollectionType)associationType).isInverse(factory);
    }
    
    private static <T> void cascadeComponent(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final List<String> componentPath, final Object parent, final Object child, final CompositeType componentType, final T anything) {
        Object[] children = null;
        final Type[] types = componentType.getSubtypes();
        final String[] propertyNames = componentType.getPropertyNames();
        for (int i = 0; i < types.length; ++i) {
            final CascadeStyle componentPropertyStyle = componentType.getCascadeStyle(i);
            final String subPropertyName = propertyNames[i];
            if (componentPropertyStyle.doCascade(action) || (componentPropertyStyle.hasOrphanDelete() && action.deleteOrphans())) {
                if (children == null) {
                    children = componentType.getPropertyValues(child, eventSource);
                }
                cascadeProperty(action, cascadePoint, eventSource, componentPath, parent, children[i], types[i], componentPropertyStyle, subPropertyName, anything, false);
            }
        }
    }
    
    private static <T> void cascadeAssociation(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final List<String> componentPath, final Object parent, final Object child, final Type type, final CascadeStyle style, final T anything, final boolean isCascadeDeleteEnabled) {
        if (type instanceof EntityType || type instanceof AnyType) {
            cascadeToOne(action, eventSource, parent, child, type, style, anything, isCascadeDeleteEnabled);
        }
        else if (type instanceof CollectionType) {
            cascadeCollection(action, cascadePoint, eventSource, componentPath, parent, child, style, anything, (CollectionType)type);
        }
    }
    
    private static <T> void cascadeCollection(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final List<String> componentPath, final Object parent, final Object child, final CascadeStyle style, final T anything, final CollectionType type) {
        final CollectionPersister persister = eventSource.getFactory().getMappingMetamodel().getCollectionDescriptor(type.getRole());
        final Type elemType = persister.getElementType();
        CascadePoint elementsCascadePoint = cascadePoint;
        if (cascadePoint == CascadePoint.AFTER_INSERT_BEFORE_DELETE) {
            elementsCascadePoint = CascadePoint.AFTER_INSERT_BEFORE_DELETE_VIA_COLLECTION;
        }
        if (elemType instanceof EntityType || elemType instanceof AnyType || elemType instanceof ComponentType) {
            cascadeCollectionElements(action, elementsCascadePoint, eventSource, componentPath, parent, child, type, style, elemType, anything, persister.isCascadeDeleteEnabled());
        }
    }
    
    private static <T> void cascadeToOne(final CascadingAction<T> action, final EventSource eventSource, final Object parent, final Object child, final Type type, final CascadeStyle style, final T anything, final boolean isCascadeDeleteEnabled) {
        final String entityName = (type instanceof EntityType) ? ((EntityType)type).getAssociatedEntityName() : null;
        if (style.reallyDoCascade(action)) {
            final PersistenceContext persistenceContext = eventSource.getPersistenceContextInternal();
            persistenceContext.addChildParent(child, parent);
            try {
                action.cascade(eventSource, child, entityName, anything, isCascadeDeleteEnabled);
            }
            finally {
                persistenceContext.removeChildParent(child);
            }
        }
    }
    
    private static <T> void cascadeCollectionElements(final CascadingAction<T> action, final CascadePoint cascadePoint, final EventSource eventSource, final List<String> componentPath, final Object parent, final Object child, final CollectionType collectionType, final CascadeStyle style, final Type elemType, final T anything, final boolean isCascadeDeleteEnabled) throws HibernateException {
        final boolean reallyDoCascade = style.reallyDoCascade(action) && child != CollectionType.UNFETCHED_COLLECTION;
        if (reallyDoCascade) {
            final boolean traceEnabled = Cascade.LOG.isTraceEnabled();
            if (traceEnabled) {
                Cascade.LOG.tracev("Cascade {0} for collection: {1}", action, collectionType.getRole());
            }
            final Iterator<?> itr = action.getCascadableChildrenIterator(eventSource, collectionType, child);
            while (itr.hasNext()) {
                cascadeProperty(action, cascadePoint, eventSource, componentPath, parent, itr.next(), elemType, style, collectionType.getRole().substring(collectionType.getRole().lastIndexOf(46) + 1), anything, isCascadeDeleteEnabled);
            }
            if (traceEnabled) {
                Cascade.LOG.tracev("Done cascade {0} for collection: {1}", action, collectionType.getRole());
            }
        }
        PersistentCollection<?> persistentCollection;
        if (child instanceof PersistentCollection) {
            persistentCollection = (PersistentCollection)child;
        }
        else {
            persistentCollection = eventSource.getPersistenceContext().getCollectionHolder(child);
        }
        final boolean deleteOrphans = style.hasOrphanDelete() && action.deleteOrphans() && elemType instanceof EntityType && persistentCollection != null && !persistentCollection.isNewlyInstantiated();
        if (deleteOrphans) {
            final boolean traceEnabled2 = Cascade.LOG.isTraceEnabled();
            if (traceEnabled2) {
                Cascade.LOG.tracev("Deleting orphans for collection: {0}", collectionType.getRole());
            }
            final String entityName = collectionType.getAssociatedEntityName(eventSource.getFactory());
            deleteOrphans(eventSource, entityName, persistentCollection);
            if (traceEnabled2) {
                Cascade.LOG.tracev("Done deleting orphans for collection: {0}", collectionType.getRole());
            }
        }
    }
    
    private static void deleteOrphans(final EventSource eventSource, final String entityName, final PersistentCollection<?> pc) {
        Collection<?> orphans;
        if (pc.wasInitialized()) {
            final CollectionEntry ce = eventSource.getPersistenceContextInternal().getCollectionEntry(pc);
            orphans = ((ce == null) ? Collections.EMPTY_LIST : ce.getOrphans(entityName, pc));
        }
        else {
            orphans = pc.getQueuedOrphans(entityName);
        }
        for (final Object orphan : orphans) {
            if (orphan != null) {
                Cascade.LOG.tracev("Deleting orphaned entity instance: {0}", entityName);
                eventSource.delete(entityName, orphan, false, DeleteContext.create());
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(Cascade.class);
    }
}
