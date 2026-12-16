// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ClearExpireOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireAtOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireOperation;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapReplaceOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapRemoveOperation;
import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapFastRemoveOperation;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapFastPutOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapFastPutIfAbsentOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapFastPutIfExistsOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapPutOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapPutIfAbsentOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapPutIfExistsOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.NumberConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapAddAndGetOperation;
import java.math.BigDecimal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.DeleteOperation;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TouchOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.UnlinkOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.HashValue;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;

public class BaseTransactionalMap<K, V> extends BaseTransactionalObject
{
    private final long timeout;
    final List<TransactionalOperation> operations;
    final Map<HashValue, MapEntry> state;
    final RMap<K, V> map;
    Boolean deleted;
    boolean hasExpiration;
    
    public BaseTransactionalMap(final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final RMap<K, V> map, final String transactionId) {
        super(transactionId, BaseTransactionalObject.getLockName(map.getName()), commandExecutor);
        this.state = new HashMap<HashValue, MapEntry>();
        this.timeout = timeout;
        this.operations = operations;
        this.map = map;
    }
    
    HashValue toKeyHash(final Object key) {
        final ByteBuf keyState = ((RedissonObject)this.map).encodeMapKey(key);
        try {
            return new HashValue(Hash.hash128(keyState));
        }
        finally {
            keyState.release();
        }
    }
    
    public RFuture<Boolean> isExistsAsync() {
        if (this.deleted != null) {
            return new CompletableFutureWrapper<Boolean>(!this.deleted);
        }
        return this.map.isExistsAsync();
    }
    
    public RFuture<Boolean> unlinkAsync(final CommandAsyncExecutor commandExecutor) {
        return this.deleteAsync(commandExecutor, new UnlinkOperation(this.map.getName()));
    }
    
    public RFuture<Boolean> touchAsync(final CommandAsyncExecutor commandExecutor) {
        if (this.deleted != null && this.deleted) {
            this.operations.add(new TouchOperation(this.map.getName()));
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final CompletionStage<Boolean> f = this.map.isExistsAsync().thenApply(exists -> {
            this.operations.add(new TouchOperation(this.map.getName()));
            if (!exists) {
                return Boolean.valueOf(this.isExists());
            }
            else {
                return Boolean.valueOf(true);
            }
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    public RFuture<Boolean> deleteAsync(final CommandAsyncExecutor commandExecutor) {
        return this.deleteAsync(commandExecutor, new DeleteOperation(this.map.getName()));
    }
    
    protected RFuture<Boolean> deleteAsync(final CommandAsyncExecutor commandExecutor, final TransactionalOperation operation) {
        if (this.deleted != null) {
            this.operations.add(operation);
            final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
            result.complete(!this.deleted);
            this.deleted = true;
            return new CompletableFutureWrapper<Boolean>(result);
        }
        final CompletionStage<Boolean> f = this.map.isExistsAsync().thenApply(res -> {
            this.operations.add(operation);
            this.state.replaceAll((k, v) -> MapEntry.NULL);
            this.deleted = true;
            return res;
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    protected ScanResult<Map.Entry<Object, Object>> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final ScanResult<Map.Entry<Object, Object>> res = ((RedissonMap)this.map).scanIterator(name, client, startPos, pattern, count);
        final Map<HashValue, MapEntry> newstate = new HashMap<HashValue, MapEntry>(this.state);
        Map<Object, Object> newres = null;
        final Iterator<Map.Entry<Object, Object>> iterator = res.getValues().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Object, Object> entry = iterator.next();
            final MapEntry mapEntry = newstate.remove(this.toKeyHash(entry.getKey()));
            if (mapEntry != null) {
                if (mapEntry == MapEntry.NULL) {
                    iterator.remove();
                }
                else {
                    if (newres == null) {
                        newres = new HashMap<Object, Object>();
                        for (final Map.Entry<Object, Object> e : res.getValues()) {
                            newres.put(e.getKey(), e.getValue());
                        }
                    }
                    newres.put(entry.getKey(), mapEntry.getValue());
                }
            }
        }
        if ("0".equals(startPos)) {
            for (final Map.Entry<HashValue, MapEntry> entry2 : newstate.entrySet()) {
                if (entry2.getValue() == MapEntry.NULL) {
                    continue;
                }
                if (newres == null) {
                    newres = new HashMap<Object, Object>();
                    for (final Map.Entry<Object, Object> e2 : res.getValues()) {
                        newres.put(e2.getKey(), e2.getValue());
                    }
                }
                newres.put(entry2.getValue().getKey(), entry2.getValue().getValue());
            }
        }
        if (newres != null) {
            return new MapScanResult<Object, Object>(res.getPos(), newres);
        }
        return res;
    }
    
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        final HashValue keyHash = this.toKeyHash(key);
        final MapEntry currentValue = this.state.get(keyHash);
        if (currentValue == null) {
            return this.map.containsKeyAsync(key);
        }
        if (currentValue == MapEntry.NULL) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return new CompletableFutureWrapper<Boolean>(true);
    }
    
    public RFuture<Boolean> containsValueAsync(final Object value) {
        for (final MapEntry entry : this.state.values()) {
            if (entry != MapEntry.NULL && this.isEqual(entry.getValue(), value)) {
                return new CompletableFutureWrapper<Boolean>(true);
            }
        }
        return this.map.containsValueAsync(value);
    }
    
    protected RFuture<V> addAndGetOperationAsync(final K key, final Number value) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                BigDecimal currentValue = BigDecimal.ZERO;
                if (entry != MapEntry.NULL) {
                    currentValue = (BigDecimal)entry.getValue();
                }
                final BigDecimal res = currentValue.add(new BigDecimal(value.toString()));
                this.operations.add(new MapAddAndGetOperation(this.map, key, value, this.transactionId, threadId));
                this.state.put(keyHash, new MapEntry(key, res));
                if (this.deleted != null) {
                    this.deleted = false;
                }
                final NumberConvertor convertor = new NumberConvertor(value.getClass());
                return CompletableFuture.completedFuture(convertor.convert(res.toPlainString()));
            }
            else {
                return this.map.getAsync((K)key).thenApply(r -> {
                    final BigDecimal currentValue2 = new BigDecimal(r.toString());
                    final BigDecimal res2 = currentValue2.add(new BigDecimal(value.toString()));
                    this.operations.add(new MapAddAndGetOperation(this.map, key, value, this.transactionId, threadId));
                    this.state.put(keyHash, new MapEntry(key, res2));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    final NumberConvertor convertor2 = new NumberConvertor(value.getClass());
                    return convertor2.convert(res2.toPlainString());
                });
            }
        });
    }
    
    protected RFuture<V> putIfExistsOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.putIfExistsOperationAsync(key, value, new MapPutIfExistsOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<V> putIfExistsOperationAsync(final K key, final V value, final MapOperation mapOperation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(mapOperation);
                if (entry != MapEntry.NULL) {
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return CompletableFuture.completedFuture(entry.getValue());
                }
                else {
                    return CompletableFuture.completedFuture((Object)null);
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(mapOperation);
                    if (res != null) {
                        this.state.put(keyHash, new MapEntry(key, value));
                        if (this.deleted != null) {
                            this.deleted = false;
                        }
                    }
                    return res;
                });
            }
        });
    }
    
    protected RFuture<V> putIfAbsentOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.putIfAbsentOperationAsync(key, value, new MapPutIfAbsentOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<V> putIfAbsentOperationAsync(final K key, final V value, final MapOperation mapOperation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(mapOperation);
                if (entry == MapEntry.NULL) {
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return CompletableFuture.completedFuture((Object)null);
                }
                else {
                    return CompletableFuture.completedFuture(entry.getValue());
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(mapOperation);
                    if (res == null) {
                        this.state.put(keyHash, new MapEntry(key, value));
                        if (this.deleted != null) {
                            this.deleted = false;
                        }
                    }
                    return res;
                });
            }
        });
    }
    
    protected final RFuture<V> putOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.putOperationAsync(key, value, new MapPutOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<V> putOperationAsync(final K key, final V value, final MapOperation operation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(operation);
                this.state.put(keyHash, new MapEntry(key, value));
                if (this.deleted != null) {
                    this.deleted = false;
                }
                if (entry == MapEntry.NULL) {
                    return CompletableFuture.completedFuture((Object)null);
                }
                else {
                    return CompletableFuture.completedFuture(entry.getValue());
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(operation);
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return res;
                });
            }
        });
    }
    
    protected RFuture<Boolean> fastPutIfExistsOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.fastPutIfExistsOperationAsync(key, value, new MapFastPutIfExistsOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<Boolean> fastPutIfExistsOperationAsync(final K key, final V value, final MapOperation mapOperation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(mapOperation);
                if (entry != MapEntry.NULL) {
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return CompletableFuture.completedFuture(true);
                }
                else {
                    return CompletableFuture.completedFuture(false);
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(mapOperation);
                    if (res != null) {
                        this.state.put(keyHash, new MapEntry(key, value));
                        if (this.deleted != null) {
                            this.deleted = false;
                        }
                    }
                    return Boolean.valueOf(true);
                });
            }
        });
    }
    
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.fastPutIfAbsentOperationAsync(key, value, new MapFastPutIfAbsentOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value, final MapOperation mapOperation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(mapOperation);
                if (entry == MapEntry.NULL) {
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return CompletableFuture.completedFuture(true);
                }
                else {
                    return CompletableFuture.completedFuture(false);
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(mapOperation);
                    final boolean isUpdated = res == null;
                    if (isUpdated) {
                        this.state.put(keyHash, new MapEntry(key, value));
                        if (this.deleted != null) {
                            this.deleted = false;
                        }
                    }
                    return Boolean.valueOf(isUpdated);
                });
            }
        });
    }
    
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.fastPutOperationAsync(key, value, new MapFastPutOperation(this.map, key, value, this.transactionId, threadId));
    }
    
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value, final MapOperation operation) {
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(operation);
                this.state.put(keyHash, new MapEntry(key, value));
                if (this.deleted != null) {
                    this.deleted = false;
                }
                return CompletableFuture.completedFuture(entry == MapEntry.NULL);
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(operation);
                    this.state.put(keyHash, new MapEntry(key, value));
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    final boolean isNew = res == null;
                    return Boolean.valueOf(isNew);
                });
            }
        });
    }
    
    protected RFuture<Long> fastRemoveOperationAsync(final K... keys) {
        final long threadId = Thread.currentThread().getId();
        final List<RLock> locks = Arrays.stream(keys).map(k -> this.getLock(k)).collect((Collector<? super Object, ?, List<RLock>>)Collectors.toList());
        return this.executeLocked(this.timeout, () -> {
            final AtomicLong counter = new AtomicLong();
            final List<K> keyList = new ArrayList<K>((Collection<? extends K>)Arrays.asList(keys));
            final Iterator<K> iterator = keyList.iterator();
            while (iterator.hasNext()) {
                final K key = iterator.next();
                final HashValue keyHash = this.toKeyHash(key);
                final MapEntry currentValue = this.state.get(keyHash);
                if (currentValue != null && currentValue != MapEntry.NULL) {
                    this.operations.add(new MapFastRemoveOperation(this.map, key, this.transactionId, threadId));
                    this.state.put(keyHash, MapEntry.NULL);
                    counter.incrementAndGet();
                    iterator.remove();
                }
            }
            return ((RedissonMap)this.map).getAllAsync(new HashSet(keyList), Long.MIN_VALUE).thenApply(res -> {
                res.keySet().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final K key2 = iterator2.next();
                    final HashValue keyHash2 = this.toKeyHash(key2);
                    this.operations.add(new MapFastRemoveOperation(this.map, key2, this.transactionId, threadId));
                    counter.incrementAndGet();
                    this.state.put(keyHash2, MapEntry.NULL);
                }
                return Long.valueOf(counter.get());
            });
        }, locks);
    }
    
    public RFuture<Integer> valueSizeAsync(final K key) {
        final HashValue keyHash = this.toKeyHash(key);
        final MapEntry entry = this.state.get(keyHash);
        if (entry != null) {
            if (entry == MapEntry.NULL) {
                return new CompletableFutureWrapper<Integer>((Integer)null);
            }
            final ByteBuf valueState = ((RedissonObject)this.map).encodeMapValue(entry.getValue());
            try {
                return new CompletableFutureWrapper<Integer>(valueState.readableBytes());
            }
            finally {
                valueState.release();
            }
        }
        return this.map.valueSizeAsync(key);
    }
    
    protected RFuture<V> getOperationAsync(final K key) {
        final HashValue keyHash = this.toKeyHash(key);
        final MapEntry entry = this.state.get(keyHash);
        if (entry == null) {
            return ((RedissonMap)this.map).getOperationAsync(key);
        }
        if (entry == MapEntry.NULL) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        return new CompletableFutureWrapper<V>((V)entry.getValue());
    }
    
    public RFuture<Set<K>> readAllKeySetAsync() {
        final RFuture<Set<K>> future = this.map.readAllKeySetAsync();
        final CompletionStage<Set<K>> f = future.thenApply(res -> {
            final Map<HashValue, MapEntry> newstate = new HashMap<HashValue, MapEntry>(this.state);
            final Iterator<K> iterator = res.iterator();
            while (iterator.hasNext()) {
                final K key = iterator.next();
                final MapEntry value = newstate.remove(this.toKeyHash(key));
                if (value == MapEntry.NULL) {
                    iterator.remove();
                }
            }
            newstate.values().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final MapEntry entry = iterator2.next();
                if (entry == MapEntry.NULL) {
                    continue;
                }
                else {
                    res.add(entry.getKey());
                }
            }
            return res;
        });
        return new CompletableFutureWrapper<Set<K>>(f);
    }
    
    public RFuture<Set<Map.Entry<K, V>>> readAllEntrySetAsync() {
        final RFuture<Map<K, V>> future = this.readAllMapAsync();
        final CompletionStage<Set<Map.Entry<K, V>>> f = future.thenApply(res -> res.entrySet());
        return new CompletableFutureWrapper<Set<Map.Entry<K, V>>>(f);
    }
    
    public RFuture<Collection<V>> readAllValuesAsync() {
        final RFuture<Map<K, V>> future = this.readAllMapAsync();
        final CompletionStage<Collection<V>> f = future.thenApply(res -> res.values());
        return new CompletableFutureWrapper<Collection<V>>(f);
    }
    
    public RFuture<Map<K, V>> readAllMapAsync() {
        final RFuture<Map<K, V>> future = this.map.readAllMapAsync();
        final CompletionStage<Map<K, V>> f = future.thenApply(map -> {
            final Map<HashValue, MapEntry> newstate = new HashMap<HashValue, MapEntry>(this.state);
            final Iterator<K> iterator = map.keySet().iterator();
            while (iterator.hasNext()) {
                final K key = iterator.next();
                final MapEntry entry = newstate.remove(this.toKeyHash(key));
                if (entry == MapEntry.NULL) {
                    iterator.remove();
                }
                else if (entry != null) {
                    map.put(key, entry.getValue());
                }
                else {
                    continue;
                }
            }
            newstate.values().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final MapEntry entry2 = iterator2.next();
                if (entry2 == MapEntry.NULL) {
                    continue;
                }
                else {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
            return map;
        });
        return new CompletableFutureWrapper<Map<K, V>>(f);
    }
    
    protected RFuture<Map<K, V>> getAllOperationAsync(final Set<K> keys) {
        final Set<K> keysToLoad = new HashSet<K>();
        final Map<K, V> map = new HashMap<K, V>();
        for (final K key : keys) {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                if (entry == MapEntry.NULL) {
                    continue;
                }
                map.put(key, (V)entry.getValue());
            }
            else {
                keysToLoad.add(key);
            }
        }
        if (keysToLoad.isEmpty()) {
            return new CompletableFutureWrapper<Map<K, V>>(map);
        }
        final RFuture<Map<K, V>> future = ((RedissonMap)this.map).getAllOperationAsync(keysToLoad);
        final CompletionStage<Map<K, V>> f = future.thenApply(res -> {
            map.putAll(res);
            return map;
        });
        return new CompletableFutureWrapper<Map<K, V>>(f);
    }
    
    protected Set<K> keySet(final String pattern, final int count) {
        final Set<K> keys = this.map.keySet(pattern, count);
        return keys.stream().filter(k -> {
            final HashValue hash = this.toKeyHash(k);
            return this.state.get(hash) == null || this.state.get(hash) != MapEntry.NULL;
        }).collect((Collector<? super Object, ?, Set<K>>)Collectors.toSet());
    }
    
    protected RFuture<V> removeOperationAsync(final K key) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(new MapRemoveOperation(this.map, key, this.transactionId, threadId));
                if (entry == MapEntry.NULL) {
                    return CompletableFuture.completedFuture((Object)null);
                }
                else {
                    this.state.put(keyHash, MapEntry.NULL);
                    return CompletableFuture.completedFuture(entry.getValue());
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(new MapRemoveOperation(this.map, key, this.transactionId, threadId));
                    if (res != null) {
                        this.state.put(keyHash, MapEntry.NULL);
                    }
                    return res;
                });
            }
        });
    }
    
    protected RFuture<Boolean> removeOperationAsync(final Object key, final Object value) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                if (entry == MapEntry.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.operations.add(new MapRemoveOperation(this.map, key, value, this.transactionId, threadId));
                    if (this.isEqual(entry.getValue(), value)) {
                        this.state.put(keyHash, MapEntry.NULL);
                        return CompletableFuture.completedFuture(true);
                    }
                    else {
                        return CompletableFuture.completedFuture(false);
                    }
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(r -> {
                    this.operations.add(new MapRemoveOperation(this.map, key, value, this.transactionId, threadId));
                    final boolean res = this.isEqual(r, value);
                    if (res) {
                        this.state.put(keyHash, MapEntry.NULL);
                    }
                    return Boolean.valueOf(res);
                });
            }
        });
    }
    
    private boolean isEqual(final Object value, final Object oldValue) {
        final ByteBuf valueBuf = ((RedissonObject)this.map).encodeMapValue(value);
        final ByteBuf oldValueBuf = ((RedissonObject)this.map).encodeMapValue(oldValue);
        try {
            return valueBuf.equals((Object)oldValueBuf);
        }
        finally {
            valueBuf.readableBytes();
            oldValueBuf.readableBytes();
        }
    }
    
    protected RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> entries) {
        final long threadId = Thread.currentThread().getId();
        final List<RLock> list = entries.keySet().stream().map(k -> this.getLock(k)).collect((Collector<? super Object, ?, List<RLock>>)Collectors.toList());
        return this.executeLocked(this.timeout, () -> {
            entries.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<? extends K, ? extends V> entry = iterator.next();
                this.operations.add(new MapPutOperation(this.map, entry.getKey(), entry.getValue(), this.transactionId, threadId));
                final HashValue keyHash = this.toKeyHash(entry.getKey());
                this.state.put(keyHash, new MapEntry(entry.getKey(), entry.getValue()));
            }
            if (this.deleted != null) {
                this.deleted = false;
            }
            return CompletableFuture.completedFuture((Object)null);
        }, list);
    }
    
    protected RFuture<Boolean> replaceOperationAsync(final K key, final V oldValue, final V newValue) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            if (entry != null) {
                if (entry == MapEntry.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.operations.add(new MapReplaceOperation(this.map, key, newValue, oldValue, this.transactionId, threadId));
                    if (this.isEqual(entry.getValue(), oldValue)) {
                        this.state.put(keyHash, new MapEntry(key, newValue));
                        return CompletableFuture.completedFuture(true);
                    }
                    else {
                        return CompletableFuture.completedFuture(false);
                    }
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(r -> {
                    this.operations.add(new MapReplaceOperation(this.map, key, newValue, oldValue, this.transactionId, threadId));
                    final boolean res = this.isEqual(r, oldValue);
                    if (res) {
                        this.state.put(keyHash, new MapEntry(key, newValue));
                    }
                    return Boolean.valueOf(res);
                });
            }
        });
    }
    
    protected RFuture<V> replaceOperationAsync(final K key, final V value) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(key, () -> {
            final HashValue keyHash = this.toKeyHash(key);
            final MapEntry entry = this.state.get(keyHash);
            this.operations.add(new MapReplaceOperation(this.map, key, value, this.transactionId, threadId));
            if (entry != null) {
                if (entry == MapEntry.NULL) {
                    return CompletableFuture.completedFuture((Object)null);
                }
                else {
                    this.state.put(keyHash, new MapEntry(key, value));
                    return CompletableFuture.completedFuture(entry.getValue());
                }
            }
            else {
                return this.map.getAsync((K)key).thenApply(res -> {
                    this.operations.add(new MapReplaceOperation(this.map, key, value, this.transactionId, threadId));
                    if (res != null) {
                        this.state.put(keyHash, new MapEntry(key, value));
                    }
                    return res;
                });
            }
        });
    }
    
    protected <R> RFuture<R> executeLocked(final K key, final Supplier<CompletionStage<R>> runnable) {
        final RLock lock = this.getLock(key);
        return this.executeLocked(this.timeout, runnable, lock);
    }
    
    protected RLock getLock(final K key) {
        final String lockName = ((RedissonMap)this.map).getLockByMapKey(key, "lock");
        return new RedissonTransactionalLock(this.commandExecutor, lockName, this.transactionId);
    }
    
    private boolean isExists() {
        final boolean notExists = this.state.values().stream().noneMatch(v -> v != MapEntry.NULL);
        return !notExists;
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.isExists()) {
                this.operations.add(new ExpireOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        }, this.getWriteLock());
    }
    
    public RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.isExists()) {
                this.operations.add(new ExpireAtOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId, timestamp, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireAtOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId, timestamp, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        }, this.getWriteLock());
    }
    
    public RFuture<Boolean> clearExpireAsync() {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.hasExpiration) {
                this.operations.add(new ClearExpireOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId));
                this.hasExpiration = false;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.map.remainTimeToLiveAsync().thenApply(res -> {
                    this.operations.add(new ClearExpireOperation(this.map.getName(), null, this.lockName, currentThreadId, this.transactionId));
                    this.hasExpiration = false;
                    return Boolean.valueOf(res > 0L);
                });
            }
        }, this.getWriteLock());
    }
    
    public static class MapEntry
    {
        public static final MapEntry NULL;
        private final Object key;
        private final Object value;
        
        public MapEntry(final Object key, final Object value) {
            this.key = key;
            this.value = value;
        }
        
        public Object getKey() {
            return this.key;
        }
        
        public Object getValue() {
            return this.value;
        }
        
        static {
            NULL = new MapEntry(null, null);
        }
    }
}
