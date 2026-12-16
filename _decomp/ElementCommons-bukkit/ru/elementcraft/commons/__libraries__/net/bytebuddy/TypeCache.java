// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import java.util.Iterator;
import java.util.HashSet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Arrays;
import java.util.Set;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.ref.Reference;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.lang.ref.ReferenceQueue;

public class TypeCache<T> extends ReferenceQueue<ClassLoader>
{
    @AlwaysNull
    private static final Class<?> NOT_FOUND;
    protected final Sort sort;
    protected final ConcurrentMap<StorageKey, ConcurrentMap<T, Object>> cache;
    
    public TypeCache() {
        this(Sort.STRONG);
    }
    
    public TypeCache(final Sort sort) {
        this.sort = sort;
        this.cache = new ConcurrentHashMap<StorageKey, ConcurrentMap<T, Object>>();
    }
    
    @MaybeNull
    @SuppressFBWarnings(value = { "GC_UNRELATED_TYPES" }, justification = "Cross-comparison is intended.")
    public Class<?> find(@MaybeNull final ClassLoader classLoader, final T key) {
        final ConcurrentMap<T, Object> storage = this.cache.get(new LookupKey(classLoader));
        if (storage == null) {
            return TypeCache.NOT_FOUND;
        }
        final Object value = storage.get(key);
        if (value == null) {
            return TypeCache.NOT_FOUND;
        }
        if (value instanceof Reference) {
            return ((Reference)value).get();
        }
        return (Class)value;
    }
    
    @SuppressFBWarnings(value = { "GC_UNRELATED_TYPES" }, justification = "Cross-comparison is intended.")
    public Class<?> insert(@MaybeNull final ClassLoader classLoader, final T key, final Class<?> type) {
        ConcurrentMap<T, Object> storage = this.cache.get(new LookupKey(classLoader));
        if (storage == null) {
            storage = new ConcurrentHashMap<T, Object>();
            final ConcurrentMap<T, Object> previous = this.cache.putIfAbsent(new StorageKey(classLoader, this), storage);
            if (previous != null) {
                storage = previous;
            }
        }
        final Object value = this.sort.wrap(type);
        Object previous2 = storage.putIfAbsent(key, value);
        while (previous2 != null) {
            final Class<?> previousType = (Class<?>)((previous2 instanceof Reference) ? ((Reference)previous2).get() : previous2);
            if (previousType != null) {
                return previousType;
            }
            if (storage.remove(key, previous2)) {
                previous2 = storage.putIfAbsent(key, value);
            }
            else {
                previous2 = storage.get(key);
                if (previous2 != null) {
                    continue;
                }
                previous2 = storage.putIfAbsent(key, value);
            }
        }
        return type;
    }
    
    public Class<?> findOrInsert(@MaybeNull final ClassLoader classLoader, final T key, final Callable<Class<?>> lazy) {
        final Class<?> type = this.find(classLoader, key);
        if (type != null) {
            return type;
        }
        try {
            return this.insert(classLoader, key, lazy.call());
        }
        catch (final Throwable throwable) {
            throw new IllegalArgumentException("Could not create type", throwable);
        }
    }
    
    public Class<?> findOrInsert(@MaybeNull final ClassLoader classLoader, final T key, final Callable<Class<?>> lazy, final Object monitor) {
        final Class<?> type = this.find(classLoader, key);
        if (type != null) {
            return type;
        }
        synchronized (monitor) {
            return this.findOrInsert(classLoader, key, lazy);
        }
    }
    
    public void expungeStaleEntries() {
        Reference<?> reference;
        while ((reference = this.poll()) != null) {
            this.cache.remove(reference);
        }
    }
    
    public void clear() {
        this.cache.clear();
    }
    
    static {
        NOT_FOUND = null;
    }
    
    public enum Sort
    {
        WEAK {
            @Override
            protected Reference<Class<?>> wrap(final Class<?> type) {
                return new WeakReference<Class<?>>(type);
            }
        }, 
        SOFT {
            @Override
            protected Reference<Class<?>> wrap(final Class<?> type) {
                return new SoftReference<Class<?>>(type);
            }
        }, 
        STRONG {
            @Override
            protected Class<?> wrap(final Class<?> type) {
                return type;
            }
        };
        
        protected abstract Object wrap(final Class<?> p0);
    }
    
    protected static class LookupKey
    {
        @MaybeNull
        private final ClassLoader classLoader;
        private final int hashCode;
        
        protected LookupKey(@MaybeNull final ClassLoader classLoader) {
            this.classLoader = classLoader;
            this.hashCode = System.identityHashCode(classLoader);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS" }, justification = "Cross-comparison is intended.")
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof LookupKey) {
                return this.classLoader == ((LookupKey)other).classLoader;
            }
            if (other instanceof StorageKey) {
                final StorageKey storageKey = (StorageKey)other;
                return this.hashCode == storageKey.hashCode && this.classLoader == storageKey.get();
            }
            return false;
        }
    }
    
    protected static class StorageKey extends WeakReference<ClassLoader>
    {
        private final int hashCode;
        
        protected StorageKey(@MaybeNull final ClassLoader classLoader, final ReferenceQueue<? super ClassLoader> referenceQueue) {
            super(classLoader, referenceQueue);
            this.hashCode = System.identityHashCode(classLoader);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
        
        @SuppressFBWarnings(value = { "EQ_CHECK_FOR_OPERAND_NOT_COMPATIBLE_WITH_THIS" }, justification = "Cross-comparison is intended.")
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof LookupKey) {
                final LookupKey lookupKey = (LookupKey)other;
                return this.hashCode == lookupKey.hashCode && this.get() == lookupKey.classLoader;
            }
            if (other instanceof StorageKey) {
                final StorageKey storageKey = (StorageKey)other;
                return this.hashCode == storageKey.hashCode && this.get() == storageKey.get();
            }
            return false;
        }
    }
    
    public static class WithInlineExpunction<S> extends TypeCache<S>
    {
        public WithInlineExpunction() {
            this(Sort.STRONG);
        }
        
        public WithInlineExpunction(final Sort sort) {
            super(sort);
        }
        
        @Override
        public Class<?> find(@MaybeNull final ClassLoader classLoader, final S key) {
            try {
                return super.find(classLoader, key);
            }
            finally {
                this.expungeStaleEntries();
            }
        }
        
        @Override
        public Class<?> insert(@MaybeNull final ClassLoader classLoader, final S key, final Class<?> type) {
            try {
                return super.insert(classLoader, key, type);
            }
            finally {
                this.expungeStaleEntries();
            }
        }
        
        @Override
        public Class<?> findOrInsert(@MaybeNull final ClassLoader classLoader, final S key, final Callable<Class<?>> builder) {
            try {
                return super.findOrInsert(classLoader, key, builder);
            }
            finally {
                this.expungeStaleEntries();
            }
        }
        
        @Override
        public Class<?> findOrInsert(@MaybeNull final ClassLoader classLoader, final S key, final Callable<Class<?>> builder, final Object monitor) {
            try {
                return super.findOrInsert(classLoader, key, builder, monitor);
            }
            finally {
                this.expungeStaleEntries();
            }
        }
    }
    
    public static class SimpleKey
    {
        private final Set<String> types;
        private transient /* synthetic */ int hashCode;
        
        public SimpleKey(final Class<?> type, final Class<?>... additionalType) {
            this(type, Arrays.asList(additionalType));
        }
        
        public SimpleKey(final Class<?> type, final Collection<? extends Class<?>> additionalTypes) {
            this(CompoundList.of(type, new ArrayList<Class<?>>(additionalTypes)));
        }
        
        public SimpleKey(final Collection<? extends Class<?>> types) {
            this.types = new HashSet<String>();
            for (final Class<?> type : types) {
                this.types.add(type.getName());
            }
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : this.types.hashCode();
            if (hashCode == 0) {
                hashCode = this.hashCode;
            }
            else {
                this.hashCode = hashCode;
            }
            return hashCode;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final SimpleKey simpleKey = (SimpleKey)other;
            return this.types.equals(simpleKey.types);
        }
    }
}
