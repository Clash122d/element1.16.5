// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MarkerObject;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractPersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentArrayHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.SortedMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.QueryableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class CollectionType extends AbstractType implements AssociationType
{
    private static final CoreMessageLogger LOG;
    @Internal
    public static final Object UNFETCHED_COLLECTION;
    private final String role;
    private final String foreignKeyPropertyName;
    private volatile CollectionPersister persister;
    
    public CollectionType(final String role, final String foreignKeyPropertyName) {
        this.role = role;
        this.foreignKeyPropertyName = foreignKeyPropertyName;
    }
    
    public abstract CollectionClassification getCollectionClassification();
    
    public String getRole() {
        return this.role;
    }
    
    public Object indexOf(final Object collection, final Object element) {
        throw new UnsupportedOperationException("generic collections don't have indexes");
    }
    
    public boolean contains(final Object collection, final Object childObject, final SharedSessionContractImplementor session) {
        final Iterator<?> elems = this.getElementsIterator(collection);
        while (elems.hasNext()) {
            Object element = elems.next();
            final LazyInitializer li = HibernateProxy.extractLazyInitializer(element);
            if (li != null && !li.isUninitialized()) {
                element = li.getImplementation();
            }
            if (element == childObject) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isCollectionType() {
        return true;
    }
    
    @Override
    public final boolean isEqual(final Object x, final Object y) {
        return x == y || (x instanceof PersistentCollection && this.isEqual((PersistentCollection<?>)x, y)) || (y instanceof PersistentCollection && this.isEqual((PersistentCollection<?>)y, x));
    }
    
    private boolean isEqual(final PersistentCollection<?> x, final Object y) {
        return x.wasInitialized() && (x.isWrapper(y) || x.isDirectlyProvidedCollection(y));
    }
    
    @Override
    public int compare(final Object x, final Object y) {
        return 0;
    }
    
    @Override
    public int compare(final Object x, final Object y, final SessionFactoryImplementor sessionFactory) {
        return this.compare(x, y);
    }
    
    @Override
    public int getHashCode(final Object x) {
        throw new UnsupportedOperationException("cannot doAfterTransactionCompletion lookups on collections");
    }
    
    public abstract PersistentCollection<?> instantiate(final SharedSessionContractImplementor p0, final CollectionPersister p1, final Object p2);
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping session) throws MappingException {
        return ArrayHelper.EMPTY_INT_ARRAY;
    }
    
    @Override
    public int getColumnSpan(final Mapping session) throws MappingException {
        return 0;
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == null) {
            return "null";
        }
        if (!this.getReturnedClass().isInstance(value) && !(value instanceof PersistentCollection)) {
            final CollectionPersister persister = this.getPersister(factory);
            final Type keyType = persister.getKeyType();
            if (keyType.getReturnedClass().isInstance(value)) {
                return this.getRole() + "#" + keyType.toLoggableString(value, factory);
            }
            final Type identifierType = persister.getIdentifierType();
            if (identifierType != null && identifierType.getReturnedClass().isInstance(value)) {
                return this.getRole() + "#" + identifierType.toLoggableString(value, factory);
            }
        }
        return this.renderLoggableString(value, factory);
    }
    
    protected String renderLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (!Hibernate.isInitialized(value)) {
            return "<uninitialized>";
        }
        final List<String> list = new ArrayList<String>();
        final Type elemType = this.getElementType(factory);
        final Iterator<?> itr = this.getElementsIterator(value);
        while (itr.hasNext()) {
            final Object element = itr.next();
            final String string = (element == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(element)) ? "<uninitialized>" : elemType.toLoggableString(element, factory);
            list.add(string);
        }
        return list.toString();
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return value;
    }
    
    @Override
    public String getName() {
        return this.getReturnedClassName() + "(" + this.getRole();
    }
    
    @Deprecated
    public Iterator<?> getElementsIterator(final Object collection, final SharedSessionContractImplementor session) {
        return this.getElementsIterator(collection);
    }
    
    public Iterator<?> getElementsIterator(final Object collection) {
        return ((Collection)collection).iterator();
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Internal
    @Incubating
    public boolean isInverse(final SessionFactoryImplementor factory) {
        return this.getPersister(factory).isInverse();
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        final Object key = this.getKeyOfOwner(owner, session);
        return (key == null) ? null : this.getPersister(session).getKeyType().disassemble(key, session, owner);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        throw new UnsupportedOperationException("CollectionType not supported as part of cache key!");
    }
    
    @Override
    public Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        if (cached == null) {
            return null;
        }
        final Object key = this.getPersister(session).getKeyType().assemble(cached, session, owner);
        return this.resolveKey(key, session, owner);
    }
    
    private CollectionPersister getPersister(final SharedSessionContractImplementor session) {
        final CollectionPersister p = this.persister;
        return (p != null) ? p : this.getPersister(session.getFactory());
    }
    
    private CollectionPersister getPersister(final SessionFactoryImplementor factory) {
        CollectionPersister p = this.persister;
        if (p != null) {
            return p;
        }
        synchronized (this) {
            p = this.persister;
            if (p != null) {
                return p;
            }
            p = factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.role);
            return this.persister = p;
        }
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) throws HibernateException {
        return super.isDirty(old, current, session);
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return this.isDirty(old, current, session);
    }
    
    public abstract PersistentCollection<?> wrap(final SharedSessionContractImplementor p0, final Object p1);
    
    @Override
    public boolean isAssociationType() {
        return true;
    }
    
    @Override
    public ForeignKeyDirection getForeignKeyDirection() {
        return ForeignKeyDirection.TO_PARENT;
    }
    
    public Object getKeyOfOwner(final Object owner, final SharedSessionContractImplementor session) {
        final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(owner);
        if (entityEntry == null) {
            return null;
        }
        if (this.foreignKeyPropertyName == null) {
            return entityEntry.getId();
        }
        final Object loadedValue = entityEntry.getLoadedValue(this.foreignKeyPropertyName);
        return (loadedValue == null) ? entityEntry.getPersister().getPropertyValue(owner, this.foreignKeyPropertyName) : loadedValue;
    }
    
    public Object getIdOfOwnerOrNull(final Object key, final SharedSessionContractImplementor session) {
        if (this.foreignKeyPropertyName == null) {
            return key;
        }
        final CollectionPersister persister = this.getPersister(session);
        final EntityPersister ownerPersister = persister.getOwnerEntityPersister();
        final Class<?> keyClass = this.keyClass(session);
        if (ownerPersister.getMappedClass().isAssignableFrom(keyClass) && keyClass.isInstance(key)) {
            return ownerPersister.getIdentifier(key, session);
        }
        return null;
    }
    
    private Class<?> keyClass(final SharedSessionContractImplementor session) {
        return this.getPersister(session).getKeyType().getReturnedClass();
    }
    
    private Object resolveKey(final Object key, final SharedSessionContractImplementor session, final Object owner) {
        return (key == null) ? null : this.getCollection(key, session, owner, null);
    }
    
    public boolean isArrayType() {
        return false;
    }
    
    @Override
    public boolean useLHSPrimaryKey() {
        return this.foreignKeyPropertyName == null;
    }
    
    @Override
    public String getRHSUniqueKeyPropertyName() {
        return null;
    }
    
    @Override
    public Joinable getAssociatedJoinable(final SessionFactoryImplementor factory) throws MappingException {
        return (Joinable)factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.role);
    }
    
    @Override
    public boolean isModified(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return false;
    }
    
    @Override
    public String getAssociatedEntityName(final SessionFactoryImplementor factory) throws MappingException {
        try {
            final QueryableCollection collectionPersister = (QueryableCollection)factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.role);
            if (!(collectionPersister.getElementType() instanceof EntityType)) {
                throw new MappingException("collection was not an association: " + collectionPersister.getRole());
            }
            return collectionPersister.getElementPersister().getEntityName();
        }
        catch (final ClassCastException cce) {
            throw new MappingException("collection role is not queryable " + this.role);
        }
    }
    
    public Object replaceElements(final Object original, final Object target, final Object owner, final Map<Object, Object> copyCache, final SharedSessionContractImplementor session) {
        final Collection result = (Collection)target;
        result.clear();
        final Type elemType = this.getElementType(session.getFactory());
        for (final Object o : (Collection)original) {
            result.add(elemType.replace(o, null, session, owner, copyCache));
        }
        if (original instanceof PersistentCollection && result instanceof PersistentCollection) {
            final PersistentCollection<?> originalPersistentCollection = (PersistentCollection<?>)original;
            final PersistentCollection<?> resultPersistentCollection = (PersistentCollection<?>)result;
            this.preserveSnapshot(originalPersistentCollection, resultPersistentCollection, elemType, owner, copyCache, session);
            if (!originalPersistentCollection.isDirty()) {
                resultPersistentCollection.clearDirty();
            }
        }
        return result;
    }
    
    private void preserveSnapshot(final PersistentCollection<?> original, final PersistentCollection<?> result, final Type elemType, final Object owner, final Map<Object, Object> copyCache, final SharedSessionContractImplementor session) {
        final Serializable originalSnapshot = original.getStoredSnapshot();
        final Serializable resultSnapshot = result.getStoredSnapshot();
        Serializable targetSnapshot;
        if (originalSnapshot instanceof List) {
            final ArrayList<Object> targetList = (ArrayList<Object>)(targetSnapshot = new ArrayList<Object>(((List)originalSnapshot).size()));
            for (final Object obj : (List)originalSnapshot) {
                targetList.add(elemType.replace(obj, null, session, owner, copyCache));
            }
        }
        else if (originalSnapshot instanceof Map) {
            Map<Object, Object> targetMap;
            if (originalSnapshot instanceof SortedMap) {
                final Comparator<Object> comparator = ((SortedMap)originalSnapshot).comparator();
                targetMap = new TreeMap<Object, Object>(comparator);
            }
            else {
                targetMap = new HashMap<Object, Object>(CollectionHelper.determineProperSizing(((Map)originalSnapshot).size()), 0.75f);
            }
            targetSnapshot = (Serializable)targetMap;
            for (final Map.Entry<?, ?> entry : ((Map)originalSnapshot).entrySet()) {
                final Object key = entry.getKey();
                final Object value = entry.getValue();
                final Object resultSnapshotValue = (resultSnapshot == null) ? null : ((Map)resultSnapshot).get(key);
                final Object newValue = elemType.replace(value, resultSnapshotValue, session, owner, copyCache);
                if (key == value) {
                    targetMap.put(newValue, newValue);
                }
                else {
                    targetMap.put(key, newValue);
                }
            }
        }
        else if (originalSnapshot instanceof Object[]) {
            final Object[] arr = (Object)originalSnapshot;
            for (int i = 0; i < arr.length; ++i) {
                arr[i] = elemType.replace(arr[i], null, session, owner, copyCache);
            }
            targetSnapshot = originalSnapshot;
        }
        else {
            targetSnapshot = resultSnapshot;
        }
        final CollectionEntry ce = session.getPersistenceContextInternal().getCollectionEntry(result);
        if (ce != null) {
            ce.resetStoredSnapshot(result, targetSnapshot);
        }
    }
    
    protected Object instantiateResult(final Object original) {
        return this.instantiate(-1);
    }
    
    public abstract Object instantiate(final int p0);
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) throws HibernateException {
        if (original == null) {
            if (target == null) {
                return null;
            }
            if (target instanceof Collection) {
                ((Collection)target).clear();
                return target;
            }
            if (target instanceof Map) {
                ((Map)target).clear();
                return target;
            }
            final PersistenceContext persistenceContext = session.getPersistenceContext();
            final PersistentCollection<?> collectionHolder = persistenceContext.getCollectionHolder(target);
            if (collectionHolder != null && collectionHolder instanceof PersistentArrayHolder) {
                final PersistentArrayHolder<?> persistentArrayHolder = (PersistentArrayHolder)collectionHolder;
                persistenceContext.removeCollectionHolder(target);
                persistentArrayHolder.beginRead();
                persistentArrayHolder.injectLoadedState(persistenceContext.getCollectionEntry(collectionHolder).getLoadedPersister().getAttributeMapping(), null);
                persistentArrayHolder.endRead();
                persistentArrayHolder.dirty();
                persistenceContext.addCollectionHolder(collectionHolder);
                return persistentArrayHolder.getArray();
            }
            return null;
        }
        else {
            if (!Hibernate.isInitialized(original)) {
                if (((PersistentCollection)original).hasQueuedOperations()) {
                    if (original == target) {
                        final AbstractPersistentCollection<?> pc = (AbstractPersistentCollection<?>)original;
                        pc.replaceQueuedOperationValues(this.getPersister(session), copyCache);
                    }
                    else {
                        CollectionType.LOG.ignoreQueuedOperationsOnMerge(MessageHelper.collectionInfoString(this.getRole(), ((PersistentCollection)original).getKey()));
                    }
                }
                return target;
            }
            Object result = (target == null || target == original || target == LazyPropertyInitializer.UNFETCHED_PROPERTY || (target instanceof PersistentCollection && ((PersistentCollection)target).isWrapper(original))) ? this.instantiateResult(original) : target;
            result = this.replaceElements(original, result, owner, copyCache, session);
            if (original == target) {
                final boolean wasClean = target instanceof PersistentCollection && !((PersistentCollection)target).isDirty();
                this.replaceElements(result, target, owner, copyCache, session);
                if (wasClean) {
                    ((PersistentCollection)target).clearDirty();
                }
                result = target;
            }
            return result;
        }
    }
    
    public final Type getElementType(final SessionFactoryImplementor factory) throws MappingException {
        return factory.getMappingMetamodel().getCollectionDescriptor(this.role).getElementType();
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "(" + this.getRole();
    }
    
    public Object getCollection(final Object key, final SharedSessionContractImplementor session, final Object owner, final Boolean overridingEager) {
        final CollectionPersister persister = this.getPersister(session);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionKey collectionKey = new CollectionKey(persister, key);
        PersistentCollection<?> collection = null;
        final LoadingCollectionEntry loadingCollectionEntry = persistenceContext.getLoadContexts().findLoadingCollectionEntry(collectionKey);
        if (loadingCollectionEntry != null) {
            collection = loadingCollectionEntry.getCollectionInstance();
        }
        if (collection == null) {
            collection = persistenceContext.useUnownedCollection(collectionKey);
            if (collection == null) {
                collection = persistenceContext.getCollection(collectionKey);
                if (collection == null) {
                    collection = this.instantiate(session, persister, key);
                    collection.setOwner(owner);
                    persistenceContext.addUninitializedCollection(persister, collection, key);
                    final boolean eager = (overridingEager != null) ? overridingEager : (!persister.isLazy());
                    if (this.initializeImmediately()) {
                        session.initializeCollection(collection, false);
                    }
                    else if (eager) {
                        persistenceContext.addNonLazyCollection(collection);
                    }
                    if (this.hasHolder()) {
                        persistenceContext.addCollectionHolder(collection);
                    }
                    if (CollectionType.LOG.isTraceEnabled()) {
                        CollectionType.LOG.tracef("Created collection wrapper: %s", MessageHelper.collectionInfoString(persister, collection, key, session));
                    }
                    return collection.getValue();
                }
            }
        }
        collection.setOwner(owner);
        return collection.getValue();
    }
    
    public boolean hasHolder() {
        return false;
    }
    
    protected boolean initializeImmediately() {
        return false;
    }
    
    @Override
    public String getLHSPropertyName() {
        return this.foreignKeyPropertyName;
    }
    
    @Override
    public boolean isAlwaysDirtyChecked() {
        return true;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return ArrayHelper.EMPTY_BOOLEAN_ARRAY;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, CollectionType.class.getName());
        UNFETCHED_COLLECTION = new MarkerObject("UNFETCHED COLLECTION");
    }
}
