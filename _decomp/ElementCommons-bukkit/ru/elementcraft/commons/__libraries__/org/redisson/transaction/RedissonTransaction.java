// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimapCacheAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapDisable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import io.netty.buffer.ByteBufUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapDisabledKey;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLocalCachedMap;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapOperation;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBatch;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapEnable;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBuckets;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMessageCodec;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMap;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;

public class RedissonTransaction implements RTransaction
{
    private final CommandAsyncExecutor commandExecutor;
    private final AtomicBoolean executed;
    private final TransactionOptions options;
    private List<TransactionalOperation> operations;
    private Set<String> localCaches;
    private final Map<RLocalCachedMap<?, ?>, RLocalCachedMap<?, ?>> localCacheInstances;
    private final Map<String, Object> instances;
    private RedissonTransactionalBuckets bucketsInstance;
    private RedissonTransactionalBuckets bucketsCodecInstance;
    private final long startTime;
    private final CompositeCodec localCacheCodec;
    private final String id;
    
    public RedissonTransaction(final CommandAsyncExecutor commandExecutor, final TransactionOptions options) {
        this.executed = new AtomicBoolean();
        this.operations = new CopyOnWriteArrayList<TransactionalOperation>();
        this.localCaches = new HashSet<String>();
        this.localCacheInstances = new IdentityHashMap<RLocalCachedMap<?, ?>, RLocalCachedMap<?, ?>>();
        this.instances = new HashMap<String, Object>();
        this.startTime = System.currentTimeMillis();
        this.localCacheCodec = new CompositeCodec(LocalCachedMessageCodec.INSTANCE, StringCodec.INSTANCE, StringCodec.INSTANCE);
        this.options = options;
        this.commandExecutor = commandExecutor;
        this.id = commandExecutor.getServiceManager().generateId();
    }
    
    public RedissonTransaction(final CommandAsyncExecutor commandExecutor, final TransactionOptions options, final List<TransactionalOperation> operations, final Set<String> localCaches) {
        this.executed = new AtomicBoolean();
        this.operations = new CopyOnWriteArrayList<TransactionalOperation>();
        this.localCaches = new HashSet<String>();
        this.localCacheInstances = new IdentityHashMap<RLocalCachedMap<?, ?>, RLocalCachedMap<?, ?>>();
        this.instances = new HashMap<String, Object>();
        this.startTime = System.currentTimeMillis();
        this.localCacheCodec = new CompositeCodec(LocalCachedMessageCodec.INSTANCE, StringCodec.INSTANCE, StringCodec.INSTANCE);
        this.commandExecutor = commandExecutor;
        this.options = options;
        this.operations = operations;
        this.localCaches = localCaches;
        this.id = commandExecutor.getServiceManager().generateId();
    }
    
    @Override
    public <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final RLocalCachedMap<K, V> fromInstance) {
        this.checkState();
        this.localCaches.add(fromInstance.getName());
        return (RLocalCachedMap)this.localCacheInstances.computeIfAbsent(fromInstance, k -> new RedissonTransactionalLocalCachedMap(this.commandExecutor, this.operations, this.options.getTimeout(), this.executed, fromInstance, this.id));
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalBucket(this.commandExecutor, this.options.getTimeout(), name, this.operations, this.executed, this.id));
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name, final Codec codec) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalBucket(codec, this.commandExecutor, this.options.getTimeout(), name, this.operations, this.executed, this.id));
    }
    
    @Override
    public RBuckets getBuckets() {
        this.checkState();
        if (this.bucketsInstance == null) {
            this.bucketsInstance = new RedissonTransactionalBuckets(this.commandExecutor, this.options.getTimeout(), this.operations, this.executed, this.id);
        }
        return this.bucketsInstance;
    }
    
    @Override
    public RBuckets getBuckets(final Codec codec) {
        this.checkState();
        if (this.bucketsCodecInstance == null) {
            this.bucketsCodecInstance = new RedissonTransactionalBuckets(codec, this.commandExecutor, this.options.getTimeout(), this.operations, this.executed, this.id);
        }
        return this.bucketsCodecInstance;
    }
    
    @Override
    public <V> RSet<V> getSet(final String name) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalSet(this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <V> RSet<V> getSet(final String name, final Codec codec) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalSet(codec, this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <V> RSetCache<V> getSetCache(final String name) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalSetCache(this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <V> RSetCache<V> getSetCache(final String name, final Codec codec) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalSetCache(codec, this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalMap(this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name, final Codec codec) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalMap(codec, this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalMapCache(this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name, final Codec codec) {
        this.checkState();
        return this.instances.computeIfAbsent(name, k -> new RedissonTransactionalMapCache(codec, this.commandExecutor, name, this.operations, this.options.getTimeout(), this.executed, this.id));
    }
    
    @Override
    public RFuture<Void> commitAsync() {
        this.checkState();
        this.checkTimeout();
        final BatchOptions batchOptions = this.createOptions();
        final CommandBatchService transactionExecutor = this.commandExecutor.createCommandBatchService(batchOptions);
        for (final TransactionalOperation transactionalOperation : this.operations) {
            transactionalOperation.commit(transactionExecutor);
        }
        final String id = this.commandExecutor.getServiceManager().generateId();
        final CompletionStage<Map<HashKey, HashValue>> future = this.disableLocalCacheAsync(id, this.localCaches, this.operations);
        final CompletionStage<Void> ff = future.handle((hashes, ex) -> {
            if (ex != null) {
                new CompletionException(new TransactionException("Unable to execute transaction", ex));
                throw;
            }
            else {
                try {
                    this.checkTimeout();
                }
                catch (final TransactionTimeoutException e) {
                    this.enableLocalCacheAsync(id, hashes);
                    final CompletableFuture<Map<HashKey, HashValue>> f = new CompletableFuture<Map<HashKey, HashValue>>();
                    f.completeExceptionally(e);
                    return f;
                }
                return hashes;
            }
        }).thenCompose(hashes -> {
            final RFuture<BatchResult<?>> transactionFuture = transactionExecutor.executeAsync();
            return transactionFuture.handle((r, exc) -> {
                if (exc != null) {
                    new CompletionException(new TransactionException("Unable to execute transaction", exc));
                    throw;
                }
                else {
                    this.enableLocalCacheAsync(id, (Map<HashKey, HashValue>)hashes);
                    this.executed.set(true);
                    return null;
                }
            });
        });
        return new CompletableFutureWrapper<Void>(ff);
    }
    
    private BatchOptions createOptions() {
        final MasterSlaveEntry entry = this.commandExecutor.getConnectionManager().getEntrySet().iterator().next();
        int syncSlaves = entry.getAvailableSlaves();
        if (this.options.getSyncSlaves() == -1) {
            syncSlaves = 0;
        }
        else if (this.options.getSyncSlaves() > 0) {
            syncSlaves = this.options.getSyncSlaves();
        }
        final BatchOptions batchOptions = BatchOptions.defaults().syncSlaves(syncSlaves, this.options.getSyncTimeout(), TimeUnit.MILLISECONDS).responseTimeout(this.options.getResponseTimeout(), TimeUnit.MILLISECONDS).retryAttempts(this.options.getRetryAttempts()).retryInterval(this.options.getRetryInterval(), TimeUnit.MILLISECONDS).executionMode(BatchOptions.ExecutionMode.IN_MEMORY_ATOMIC);
        return batchOptions;
    }
    
    @Override
    public void commit() {
        this.commit(this.localCaches, this.operations);
    }
    
    public void commit(final Set<String> localCaches, final List<TransactionalOperation> operations) {
        this.checkState();
        this.checkTimeout();
        final BatchOptions batchOptions = this.createOptions();
        final CommandBatchService transactionExecutor = this.commandExecutor.createCommandBatchService(batchOptions);
        for (final TransactionalOperation transactionalOperation : operations) {
            transactionalOperation.commit(transactionExecutor);
        }
        final String id = this.commandExecutor.getServiceManager().generateId();
        final Map<HashKey, HashValue> hashes = this.disableLocalCache(id, localCaches, operations);
        try {
            this.checkTimeout();
        }
        catch (final TransactionTimeoutException e) {
            this.enableLocalCache(id, hashes);
            throw e;
        }
        try {
            transactionExecutor.execute();
        }
        catch (final Exception e2) {
            throw new TransactionException("Unable to execute transaction", e2);
        }
        this.enableLocalCache(id, hashes);
        this.executed.set(true);
    }
    
    private void checkTimeout() {
        if (this.options.getTimeout() != -1L && System.currentTimeMillis() - this.startTime > this.options.getTimeout()) {
            this.rollbackAsync();
            throw new TransactionTimeoutException("Transaction was discarded due to timeout " + this.options.getTimeout() + " milliseconds");
        }
    }
    
    private RFuture<BatchResult<?>> enableLocalCacheAsync(final String requestId, final Map<HashKey, HashValue> hashes) {
        if (hashes.isEmpty()) {
            return new CompletableFutureWrapper<BatchResult<?>>((BatchResult<?>)null);
        }
        final RedissonBatch publishBatch = this.createBatch();
        for (final Map.Entry<HashKey, HashValue> entry : hashes.entrySet()) {
            final String name = RedissonObject.suffixName(entry.getKey().getName(), "topic");
            final RTopicAsync topic = publishBatch.getTopic(name, LocalCachedMessageCodec.INSTANCE);
            final LocalCachedMapEnable msg = new LocalCachedMapEnable(requestId, entry.getValue().getKeyIds().toArray(new byte[entry.getValue().getKeyIds().size()][]));
            topic.publishAsync(msg);
        }
        return publishBatch.executeAsync();
    }
    
    private void enableLocalCache(final String requestId, final Map<HashKey, HashValue> hashes) {
        if (hashes.isEmpty()) {
            return;
        }
        final RedissonBatch publishBatch = this.createBatch();
        for (final Map.Entry<HashKey, HashValue> entry : hashes.entrySet()) {
            final String name = RedissonObject.suffixName(entry.getKey().getName(), "topic");
            final RTopicAsync topic = publishBatch.getTopic(name, LocalCachedMessageCodec.INSTANCE);
            final LocalCachedMapEnable msg = new LocalCachedMapEnable(requestId, entry.getValue().getKeyIds().toArray(new byte[entry.getValue().getKeyIds().size()][]));
            topic.publishAsync(msg);
        }
        try {
            publishBatch.execute();
        }
        catch (final Exception ex) {}
    }
    
    private Map<HashKey, HashValue> disableLocalCache(final String requestId, final Set<String> localCaches, final List<TransactionalOperation> operations) {
        if (localCaches.isEmpty()) {
            return Collections.emptyMap();
        }
        final Map<HashKey, HashValue> hashes = new HashMap<HashKey, HashValue>(localCaches.size());
        final RedissonBatch batch = this.createBatch();
        for (final TransactionalOperation transactionalOperation : operations) {
            if (localCaches.contains(transactionalOperation.getName())) {
                final MapOperation mapOperation = (MapOperation)transactionalOperation;
                final RedissonLocalCachedMap<?, ?> map = (RedissonLocalCachedMap)mapOperation.getMap();
                final HashKey hashKey = new HashKey(transactionalOperation.getName(), transactionalOperation.getCodec());
                final byte[] key = map.getLocalCacheView().toCacheKey(mapOperation.getKey()).getKeyHash();
                HashValue value = hashes.get(hashKey);
                if (value == null) {
                    value = new HashValue();
                    hashes.put(hashKey, value);
                }
                value.getKeyIds().add(key);
                final String disabledKeysName = RedissonObject.suffixName(transactionalOperation.getName(), "disabled-keys");
                final RMultimapCacheAsync<LocalCachedMapDisabledKey, String> multimap = batch.getListMultimapCache(disabledKeysName, this.localCacheCodec);
                final LocalCachedMapDisabledKey localCacheKey = new LocalCachedMapDisabledKey(requestId, this.options.getResponseTimeout());
                multimap.putAsync(localCacheKey, ByteBufUtil.hexDump(key));
                multimap.expireKeyAsync(localCacheKey, this.options.getResponseTimeout(), TimeUnit.MILLISECONDS);
            }
        }
        try {
            batch.execute();
        }
        catch (final Exception e) {
            throw new TransactionException("Unable to execute transaction over local cached map objects: " + localCaches, e);
        }
        final CountDownLatch latch = new CountDownLatch(hashes.size());
        final List<RTopic> topics = new ArrayList<RTopic>();
        final Iterator<Map.Entry<HashKey, HashValue>> iterator2 = hashes.entrySet().iterator();
        Map.Entry<HashKey, HashValue> entry = null;
        while (iterator2.hasNext()) {
            entry = iterator2.next();
            final RTopic topic = RedissonTopic.createRaw(LocalCachedMessageCodec.INSTANCE, this.commandExecutor, RedissonObject.suffixName(entry.getKey().getName(), requestId + ":topic"));
            topics.add(topic);
            topic.addListener(Object.class, new MessageListener<Object>() {
                @Override
                public void onMessage(final CharSequence channel, final Object msg) {
                    final AtomicInteger counter = entry.getValue().getCounter();
                    if (counter.decrementAndGet() == 0) {
                        latch.countDown();
                    }
                }
            });
        }
        final RedissonBatch publishBatch = this.createBatch();
        for (final Map.Entry<HashKey, HashValue> entry2 : hashes.entrySet()) {
            final String disabledKeysName2 = RedissonObject.suffixName(entry2.getKey().getName(), "disabled-keys");
            final RMultimapCacheAsync<LocalCachedMapDisabledKey, String> multimap2 = publishBatch.getListMultimapCache(disabledKeysName2, this.localCacheCodec);
            final LocalCachedMapDisabledKey localCacheKey2 = new LocalCachedMapDisabledKey(requestId, this.options.getResponseTimeout());
            multimap2.removeAllAsync(localCacheKey2);
            final RTopicAsync topic2 = publishBatch.getTopic(RedissonObject.suffixName(entry2.getKey().getName(), "topic"), LocalCachedMessageCodec.INSTANCE);
            final RFuture<Long> future = topic2.publishAsync(new LocalCachedMapDisable(requestId, entry2.getValue().getKeyIds().toArray(new byte[entry2.getValue().getKeyIds().size()][]), this.options.getResponseTimeout()));
            future.thenAccept(res -> {
                final int receivers = res.intValue();
                final AtomicInteger counter = entry.getValue().getCounter();
                if (counter.addAndGet(receivers) == 0) {
                    latch.countDown();
                }
                return;
            });
        }
        try {
            publishBatch.execute();
        }
        catch (final Exception e2) {
            throw new TransactionException("Unable to execute transaction over local cached map objects: " + localCaches, e2);
        }
        final Iterator<RTopic> iterator4 = topics.iterator();
        while (iterator4.hasNext()) {
            final RTopic topic = iterator4.next();
            topic.removeAllListeners();
        }
        try {
            latch.await(this.options.getResponseTimeout(), TimeUnit.MILLISECONDS);
        }
        catch (final InterruptedException e3) {
            Thread.currentThread().interrupt();
        }
        return hashes;
    }
    
    private CompletionStage<Map<HashKey, HashValue>> disableLocalCacheAsync(final String requestId, final Set<String> localCaches, final List<TransactionalOperation> operations) {
        if (localCaches.isEmpty()) {
            return (CompletionStage<Map<HashKey, HashValue>>)CompletableFuture.completedFuture(Collections.emptyMap());
        }
        final Map<HashKey, HashValue> hashes = new HashMap<HashKey, HashValue>(localCaches.size());
        final RedissonBatch batch = this.createBatch();
        for (final TransactionalOperation transactionalOperation : operations) {
            if (localCaches.contains(transactionalOperation.getName())) {
                final MapOperation mapOperation = (MapOperation)transactionalOperation;
                final RedissonLocalCachedMap<?, ?> map = (RedissonLocalCachedMap)mapOperation.getMap();
                final HashKey hashKey = new HashKey(transactionalOperation.getName(), transactionalOperation.getCodec());
                final byte[] key = map.getLocalCacheView().toCacheKey(mapOperation.getKey()).getKeyHash();
                HashValue value = hashes.get(hashKey);
                if (value == null) {
                    value = new HashValue();
                    hashes.put(hashKey, value);
                }
                value.getKeyIds().add(key);
                final String disabledKeysName = RedissonObject.suffixName(transactionalOperation.getName(), "disabled-keys");
                final RMultimapCacheAsync<LocalCachedMapDisabledKey, String> multimap = batch.getListMultimapCache(disabledKeysName, transactionalOperation.getCodec());
                final LocalCachedMapDisabledKey localCacheKey = new LocalCachedMapDisabledKey(requestId, this.options.getResponseTimeout());
                multimap.putAsync(localCacheKey, ByteBufUtil.hexDump(key));
                multimap.expireKeyAsync(localCacheKey, this.options.getResponseTimeout(), TimeUnit.MILLISECONDS);
            }
        }
        final CompletableFuture<Map<HashKey, HashValue>> result = new CompletableFuture<Map<HashKey, HashValue>>();
        final RFuture<BatchResult<?>> batchListener = batch.executeAsync();
        batchListener.thenAccept(res -> {
            final List<CompletableFuture<?>> subscriptionFutures = new ArrayList<CompletableFuture<?>>();
            final List<RTopic> topics = new ArrayList<RTopic>();
            final AsyncCountDownLatch latch = new AsyncCountDownLatch();
            latch.latch(() -> {
                topics.iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final RTopic t2 = iterator3.next();
                    t2.removeAllListenersAsync();
                }
                result.complete(hashes);
                return;
            }, hashes.size());
            hashes.entrySet().iterator();
            final Iterator iterator2;
            Map.Entry<HashKey, HashValue> entry = null;
            while (iterator2.hasNext()) {
                entry = iterator2.next();
                final String disabledAckName = RedissonObject.suffixName(entry.getKey().getName(), requestId + ":topic");
                final RTopic topic = RedissonTopic.createRaw(LocalCachedMessageCodec.INSTANCE, this.commandExecutor, disabledAckName);
                topics.add(topic);
                final RFuture<Integer> topicFuture = topic.addListenerAsync(Object.class, (channel, msg) -> {
                    final AtomicInteger counter = entry.getValue().getCounter();
                    if (counter.decrementAndGet() == 0) {
                        latch.countDown();
                    }
                    return;
                });
                subscriptionFutures.add(topicFuture.toCompletableFuture());
            }
            final CompletableFuture<Void> subscriptionFuture = CompletableFuture.allOf((CompletableFuture<?>[])subscriptionFutures.toArray(new CompletableFuture[0]));
            subscriptionFuture.thenAccept(r -> {
                final RedissonBatch publishBatch = this.createBatch();
                hashes.entrySet().iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    final Map.Entry<HashKey, HashValue> entry2 = iterator4.next();
                    final String disabledKeysName2 = RedissonObject.suffixName(entry2.getKey().getName(), "disabled-keys");
                    final RMultimapCacheAsync<LocalCachedMapDisabledKey, String> multimap2 = publishBatch.getListMultimapCache(disabledKeysName2, this.localCacheCodec);
                    final LocalCachedMapDisabledKey localCacheKey2 = new LocalCachedMapDisabledKey(requestId, this.options.getResponseTimeout());
                    multimap2.removeAllAsync(localCacheKey2);
                    final RTopicAsync topic2 = publishBatch.getTopic(RedissonObject.suffixName(entry2.getKey().getName(), "topic"), LocalCachedMessageCodec.INSTANCE);
                    final RFuture<Long> publishFuture = topic2.publishAsync(new LocalCachedMapDisable(requestId, entry2.getValue().getKeyIds().toArray(new byte[entry2.getValue().getKeyIds().size()][]), this.options.getResponseTimeout()));
                    publishFuture.thenAccept(receivers -> {
                        final AtomicInteger counter2 = entry.getValue().getCounter();
                        if (counter2.addAndGet(receivers.intValue()) == 0) {
                            latch.countDown();
                        }
                        return;
                    });
                }
                final RFuture<BatchResult<?>> publishFuture2 = publishBatch.executeAsync();
                publishFuture2.thenAccept(res2 -> this.commandExecutor.getServiceManager().newTimeout(timeout -> result.completeExceptionally(new TransactionTimeoutException("Unable to execute transaction within " + this.options.getResponseTimeout() + "ms")), this.options.getResponseTimeout(), TimeUnit.MILLISECONDS));
            });
            return;
        });
        return result;
    }
    
    private RedissonBatch createBatch() {
        return new RedissonBatch(null, this.commandExecutor, BatchOptions.defaults().executionMode(BatchOptions.ExecutionMode.IN_MEMORY_ATOMIC));
    }
    
    @Override
    public void rollback() {
        this.rollback(this.operations);
    }
    
    public void rollback(final List<TransactionalOperation> operations) {
        this.checkState();
        final CommandBatchService executorService = new CommandBatchService(this.commandExecutor);
        for (final TransactionalOperation transactionalOperation : operations) {
            transactionalOperation.rollback(executorService);
        }
        try {
            executorService.execute();
        }
        catch (final Exception e) {
            throw new TransactionException("Unable to rollback transaction", e);
        }
        operations.clear();
        this.executed.set(true);
    }
    
    @Override
    public RFuture<Void> rollbackAsync() {
        this.checkState();
        final CommandBatchService executorService = new CommandBatchService(this.commandExecutor);
        for (final TransactionalOperation transactionalOperation : this.operations) {
            transactionalOperation.rollback(executorService);
        }
        final RFuture<BatchResult<?>> future = executorService.executeAsync();
        final CompletionStage<Void> f = future.handle((res, e) -> {
            if (e != null) {
                new CompletionException(new TransactionException("Unable to rollback transaction", e));
                throw;
            }
            else {
                this.operations.clear();
                this.executed.set(true);
                return null;
            }
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    public Set<String> getLocalCaches() {
        return this.localCaches;
    }
    
    public List<TransactionalOperation> getOperations() {
        return this.operations;
    }
    
    protected void checkState() {
        if (this.executed.get()) {
            throw new IllegalStateException("Unable to execute operation. Transaction was finished!");
        }
    }
}
