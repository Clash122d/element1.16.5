// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.util;

import java.util.Collections;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.Cache;
import javax.annotation.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import me.lucko.helper.messaging.Channel;
import java.util.function.Function;
import me.lucko.helper.messaging.ChannelAgent;
import me.lucko.helper.terminable.Terminable;

public final class MappedChannelReceiver<T, K, V> implements Terminable
{
    private final ChannelAgent<T> agent;
    private final Function<? super T, ? extends K> keyMapper;
    private final Function<? super T, ? extends V> valueMapper;
    private final MessageStore<K, V> messageStore;
    
    @Nonnull
    public static <T, K, V> MappedChannelReceiver<T, K, V> createExpiring(@Nonnull final Channel<T> channel, @Nonnull final Function<? super T, ? extends K> keyMapper, @Nonnull final Function<? super T, ? extends V> valueMapper, final long expiryDuration, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(keyMapper, "keyMapper");
        Objects.requireNonNull(unit, "unit");
        return new MappedChannelReceiver<T, K, V>(channel, keyMapper, valueMapper, new CacheMessageStore<K, V>(expiryDuration, unit));
    }
    
    @Nonnull
    public static <T, K> MappedChannelReceiver<T, K, T> createExpiring(@Nonnull final Channel<T> channel, @Nonnull final Function<? super T, ? extends K> keyMapper, final long expiryDuration, @Nonnull final TimeUnit unit) {
        return new MappedChannelReceiver<T, K, T>(channel, keyMapper, (Function<? super T, ? extends T>)Function.identity(), new CacheMessageStore<K, T>(expiryDuration, unit));
    }
    
    @Nonnull
    public static <T, K, V> MappedChannelReceiver<T, K, V> create(@Nonnull final Channel<T> channel, @Nonnull final Function<? super T, ? extends K> keyMapper, @Nonnull final Function<? super T, ? extends V> valueMapper, final Map<K, V> map) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(keyMapper, "keyMapper");
        Objects.requireNonNull(valueMapper, "valueMapper");
        Objects.requireNonNull(map, "map");
        return new MappedChannelReceiver<T, K, V>(channel, keyMapper, valueMapper, new MapMessageStore<K, V>((Map)map));
    }
    
    @Nonnull
    public static <T, K> MappedChannelReceiver<T, K, T> create(@Nonnull final Channel<T> channel, @Nonnull final Function<? super T, ? extends K> keyMapper, final Map<K, T> map) {
        return create(channel, keyMapper, (Function<? super T, ? extends T>)Function.identity(), map);
    }
    
    private MappedChannelReceiver(final Channel<T> channel, final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper, final MessageStore<K, V> messageStore) {
        this.keyMapper = keyMapper;
        this.valueMapper = valueMapper;
        this.messageStore = messageStore;
        this.agent = channel.newAgent(this::handleMessage);
    }
    
    private void handleMessage(final ChannelAgent<T> agent, final T message) {
        final K key = (K)this.keyMapper.apply(message);
        final V value = (V)this.valueMapper.apply(message);
        this.messageStore.put(key, value);
    }
    
    @Nonnull
    public Map<K, V> asMap() {
        return this.messageStore.asMap();
    }
    
    @Nullable
    public V getValue(@Nonnull final K key) {
        return this.messageStore.getValue(key);
    }
    
    public void invalidateEntry(@Nonnull final K key) {
        this.messageStore.invalidateEntry(key);
    }
    
    @Override
    public void close() {
        this.agent.close();
    }
    
    private static final class CacheMessageStore<K, V> implements MessageStore<K, V>
    {
        private final Cache<K, V> cache;
        private final Map<K, V> asMap;
        
        CacheMessageStore(final long expiryDuration, final TimeUnit unit) {
            this.cache = (Cache<K, V>)CacheBuilder.newBuilder().expireAfterWrite(expiryDuration, unit).build();
            this.asMap = Collections.unmodifiableMap((Map<? extends K, ? extends V>)this.cache.asMap());
        }
        
        @Override
        public void put(final K key, final V message) {
            this.cache.put((Object)key, (Object)message);
        }
        
        @Override
        public Map<K, V> asMap() {
            return this.asMap;
        }
        
        @Override
        public V getValue(final K key) {
            return (V)this.cache.getIfPresent((Object)key);
        }
        
        @Override
        public void invalidateEntry(final K key) {
            this.cache.invalidate((Object)key);
        }
    }
    
    private static final class MapMessageStore<K, V> implements MessageStore<K, V>
    {
        private final Map<K, V> map;
        private final Map<K, V> asMap;
        
        private MapMessageStore(final Map<K, V> map) {
            this.map = map;
            this.asMap = Collections.unmodifiableMap((Map<? extends K, ? extends V>)this.map);
        }
        
        @Override
        public void put(final K key, final V message) {
            this.map.put(key, message);
        }
        
        @Override
        public Map<K, V> asMap() {
            return this.asMap;
        }
        
        @Override
        public V getValue(final K key) {
            return this.map.get(key);
        }
        
        @Override
        public void invalidateEntry(final K key) {
            this.map.remove(key);
        }
    }
    
    private interface MessageStore<K, T>
    {
        void put(final K p0, final T p1);
        
        Map<K, T> asMap();
        
        T getValue(final K p0);
        
        void invalidateEntry(final K p0);
    }
}
