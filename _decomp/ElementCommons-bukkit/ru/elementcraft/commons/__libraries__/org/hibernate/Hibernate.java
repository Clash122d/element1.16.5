// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.SortedMap;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedMap;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSortedSet;
import java.util.SortedSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentList;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSet;
import java.util.Set;
import java.util.function.Supplier;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.LazyInitializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;

public final class Hibernate
{
    private Hibernate() {
        throw new UnsupportedOperationException();
    }
    
    public static void initialize(final Object proxy) throws HibernateException {
        if (proxy == null) {
            return;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        if (lazyInitializer != null) {
            lazyInitializer.initialize();
        }
        else if (proxy instanceof LazyInitializable) {
            ((LazyInitializable)proxy).forceInitialization();
        }
        else if (ManagedTypeHelper.isPersistentAttributeInterceptable(proxy)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(proxy).$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                ((EnhancementAsProxyLazinessInterceptor)interceptor).forceInitialize(proxy, null);
            }
        }
    }
    
    public static boolean isInitialized(final Object proxy) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        if (lazyInitializer != null) {
            return !lazyInitializer.isUninitialized();
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(proxy)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(proxy).$$_hibernate_getInterceptor();
            return !(interceptor instanceof EnhancementAsProxyLazinessInterceptor) || ((EnhancementAsProxyLazinessInterceptor)interceptor).isInitialized();
        }
        return !(proxy instanceof LazyInitializable) || ((LazyInitializable)proxy).wasInitialized();
    }
    
    public static int size(final Collection<?> collection) {
        return (collection instanceof PersistentCollection) ? ((PersistentCollection)collection).getSize() : collection.size();
    }
    
    public static <T> boolean contains(final Collection<? super T> collection, final T element) {
        return (collection instanceof PersistentCollection) ? ((PersistentCollection)collection).elementExists(element) : collection.contains(element);
    }
    
    public static <K, V> V get(final Map<? super K, V> map, final K key) {
        return (map instanceof PersistentCollection) ? ((PersistentCollection)map).elementByIndex(key) : map.get(key);
    }
    
    public static <T> T get(final List<T> list, final int key) {
        return (list instanceof PersistentCollection) ? ((PersistentCollection)list).elementByIndex(key) : list.get(key);
    }
    
    public static <T> Class<? extends T> getClass(final T proxy) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        Class<?> result;
        if (lazyInitializer != null) {
            result = lazyInitializer.getImplementation().getClass();
        }
        else {
            result = proxy.getClass();
        }
        return (Class<? extends T>)result;
    }
    
    public static <T> Class<? extends T> getClassLazy(final T proxy) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        Class<?> result;
        if (lazyInitializer != null) {
            result = lazyInitializer.getImplementationClass();
        }
        else {
            result = proxy.getClass();
        }
        return (Class<? extends T>)result;
    }
    
    public static boolean isInstance(final Object proxy, final Class<?> entityClass) {
        return entityClass.isInstance(proxy) || entityClass.isAssignableFrom(getClass(proxy));
    }
    
    public <E> boolean isPropertyInitialized(final E entity, final Attribute<? super E, ?> attribute) {
        return isPropertyInitialized(entity, attribute.getName());
    }
    
    public static boolean isPropertyInitialized(final Object proxy, final String attributeName) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        Object entity;
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                return false;
            }
            entity = lazyInitializer.getImplementation();
        }
        else {
            entity = proxy;
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
            if (interceptor instanceof BytecodeLazyAttributeInterceptor) {
                return ((BytecodeLazyAttributeInterceptor)interceptor).isAttributeLoaded(attributeName);
            }
        }
        return true;
    }
    
    public static Object unproxy(final Object proxy) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        if (lazyInitializer != null) {
            return lazyInitializer.getImplementation();
        }
        return proxy;
    }
    
    public static <T> T unproxy(final T proxy, final Class<T> entityClass) {
        return entityClass.cast(unproxy(proxy));
    }
    
    public static <E> E createDetachedProxy(final SessionFactory sessionFactory, final Class<E> entityClass, final Object id) {
        final EntityPersister persister = sessionFactory.unwrap(SessionFactoryImplementor.class).getRuntimeMetamodels().getMappingMetamodel().findEntityDescriptor(entityClass);
        if (persister == null) {
            throw new UnknownEntityTypeException("unknown entity type");
        }
        return (E)persister.createProxy(id, null);
    }
    
    public static <U> CollectionInterface<Collection<U>> bag() {
        return new CollectionInterface<Collection<U>>((Supplier<Collection<U>>)PersistentBag::new, (Supplier<Collection<U>>)ArrayList::new);
    }
    
    public static <U> CollectionInterface<Set<U>> set() {
        return new CollectionInterface<Set<U>>((Supplier<Set<U>>)PersistentSet::new, (Supplier<Set<U>>)HashSet::new);
    }
    
    public static <U> CollectionInterface<List<U>> list() {
        return new CollectionInterface<List<U>>((Supplier<List<U>>)PersistentList::new, (Supplier<List<U>>)ArrayList::new);
    }
    
    public static <U, V> CollectionInterface<Map<U, V>> map() {
        return new CollectionInterface<Map<U, V>>((Supplier<Map<U, V>>)PersistentMap::new, (Supplier<Map<U, V>>)HashMap::new);
    }
    
    public static <U> CollectionInterface<SortedSet<U>> sortedSet() {
        return new CollectionInterface<SortedSet<U>>((Supplier<SortedSet<U>>)PersistentSortedSet::new, (Supplier<SortedSet<U>>)TreeSet::new);
    }
    
    public static <U, V> CollectionInterface<Map<U, V>> sortedMap() {
        return new CollectionInterface<Map<U, V>>((Supplier<Map<U, V>>)PersistentSortedMap::new, (Supplier<Map<U, V>>)TreeMap::new);
    }
    
    public static <C> CollectionInterface<C> collection(final Class<C> collectionClass) {
        if (collectionClass == List.class) {
            return (CollectionInterface<C>)list();
        }
        if (collectionClass == Set.class) {
            return (CollectionInterface<C>)set();
        }
        if (collectionClass == Map.class) {
            return (CollectionInterface<C>)map();
        }
        if (collectionClass == SortedMap.class) {
            return (CollectionInterface<C>)sortedMap();
        }
        if (collectionClass == SortedSet.class) {
            return (CollectionInterface<C>)sortedSet();
        }
        if (collectionClass == Collection.class) {
            return (CollectionInterface<C>)bag();
        }
        throw new IllegalArgumentException("illegal collection interface type");
    }
    
    public static final class CollectionInterface<C>
    {
        private final Supplier<C> detached;
        private final Supplier<C> created;
        
        private CollectionInterface(final Supplier<C> detached, final Supplier<C> created) {
            this.detached = detached;
            this.created = created;
        }
        
        public C createDetachedInstance() {
            return this.detached.get();
        }
        
        public C createNewInstance() {
            return this.created.get();
        }
    }
}
