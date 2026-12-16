// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.reflect;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Function;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Iterators;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ForwardingSet;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ForwardingMapEntry;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotCall;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ForwardingMap;

@ElementTypesAreNonnullByDefault
public final class MutableTypeToInstanceMap<B> extends ForwardingMap<TypeToken<? extends B>, B> implements TypeToInstanceMap<B>
{
    private final Map<TypeToken<? extends B>, B> backingMap;
    
    public MutableTypeToInstanceMap() {
        this.backingMap = (Map<TypeToken<? extends B>, B>)Maps.newHashMap();
    }
    
    @CheckForNull
    @Override
    public <T extends B> T getInstance(final Class<T> type) {
        return this.trustedGet((TypeToken<T>)TypeToken.of((Class<T>)type));
    }
    
    @CheckForNull
    @Override
    public <T extends B> T getInstance(final TypeToken<T> type) {
        return (T)this.trustedGet((TypeToken<Object>)type.rejectTypeVariables());
    }
    
    @CheckForNull
    @CanIgnoreReturnValue
    @Override
    public <T extends B> T putInstance(final Class<T> type, @ParametricNullness final T value) {
        return this.trustedPut((TypeToken<T>)TypeToken.of((Class<T>)type), value);
    }
    
    @CheckForNull
    @CanIgnoreReturnValue
    @Override
    public <T extends B> T putInstance(final TypeToken<T> type, @ParametricNullness final T value) {
        return (T)this.trustedPut((TypeToken<Object>)type.rejectTypeVariables(), value);
    }
    
    @Deprecated
    @CheckForNull
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public B put(final TypeToken<? extends B> key, @ParametricNullness final B value) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }
    
    @Deprecated
    @DoNotCall("Always throws UnsupportedOperationException")
    @Override
    public void putAll(final Map<? extends TypeToken<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }
    
    @Override
    public Set<Map.Entry<TypeToken<? extends B>, B>> entrySet() {
        return UnmodifiableEntry.transformEntries(super.entrySet());
    }
    
    @Override
    protected Map<TypeToken<? extends B>, B> delegate() {
        return this.backingMap;
    }
    
    @CheckForNull
    private <T extends B> T trustedPut(final TypeToken<T> type, @ParametricNullness final T value) {
        return (T)this.backingMap.put((TypeToken<? extends B>)type, value);
    }
    
    @CheckForNull
    private <T extends B> T trustedGet(final TypeToken<T> type) {
        return (T)this.backingMap.get(type);
    }
    
    private static final class UnmodifiableEntry<K, V> extends ForwardingMapEntry<K, V>
    {
        private final Map.Entry<K, V> delegate;
        
        static <K, V> Set<Map.Entry<K, V>> transformEntries(final Set<Map.Entry<K, V>> entries) {
            return new ForwardingSet<Map.Entry<K, V>>() {
                @Override
                protected Set<Map.Entry<K, V>> delegate() {
                    return entries;
                }
                
                @Override
                public Iterator<Map.Entry<K, V>> iterator() {
                    return (Iterator<Map.Entry<K, V>>)transformEntries((Iterator<Map.Entry<Object, Object>>)super.iterator());
                }
                
                @Override
                public Object[] toArray() {
                    final Object[] result = this.standardToArray();
                    return result;
                }
                
                @Override
                public <T> T[] toArray(final T[] array) {
                    return this.standardToArray(array);
                }
            };
        }
        
        private static <K, V> Iterator<Map.Entry<K, V>> transformEntries(final Iterator<Map.Entry<K, V>> entries) {
            return Iterators.transform(entries, (Function<? super Map.Entry<K, V>, ? extends Map.Entry<K, V>>)UnmodifiableEntry::new);
        }
        
        private UnmodifiableEntry(final Map.Entry<K, V> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @Override
        protected Map.Entry<K, V> delegate() {
            return this.delegate;
        }
        
        @ParametricNullness
        @Override
        public V setValue(@ParametricNullness final V value) {
            throw new UnsupportedOperationException();
        }
    }
}
