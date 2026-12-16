// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Protocol;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.FlushListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.DeletedObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ExpiredObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.NewObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.concurrent.TimeUnit;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.function.Function;
import java.util.Collections;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.CommandRxBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.CommandReactiveBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompositeAsyncIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.BaseAsyncIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.AsyncIterator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompositeIterable;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;

public final class RedissonKeys implements RKeys
{
    private final CommandAsyncExecutor commandExecutor;
    private final RedisCommand<ListScanResult<String>> scan;
    private final RedisStrictCommand<String> randomKey;
    
    public RedissonKeys(final CommandAsyncExecutor commandExecutor) {
        this.scan = new RedisCommand<ListScanResult<String>>("SCAN", (MultiDecoder<ListScanResult<String>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListScanResultReplayDecoder() {
                @Override
                public ListScanResult<Object> decode(final List<Object> parts, final State state) {
                    return new ListScanResult<Object>(parts.get(0), RedissonKeys.this.unmap(parts.get(1)));
                }
            }, new ObjectListReplayDecoder() }));
        this.randomKey = new RedisStrictCommand<String>("RANDOMKEY", new Convertor<String>() {
            @Override
            public String convert(final Object obj) {
                if (obj == null) {
                    return null;
                }
                return RedissonKeys.this.unmap((String)obj);
            }
        });
        this.commandExecutor = commandExecutor;
    }
    
    public CommandAsyncExecutor getCommandExecutor() {
        return this.commandExecutor;
    }
    
    public ConnectionManager getConnectionManager() {
        return this.commandExecutor.getConnectionManager();
    }
    
    @Override
    public RType getType(final String key) {
        return this.commandExecutor.get(this.getTypeAsync(key));
    }
    
    @Override
    public RFuture<RType> getTypeAsync(final String key) {
        return this.commandExecutor.readAsync(this.map(key), RedisCommands.TYPE, this.map(key));
    }
    
    @Override
    public int getSlot(final String key) {
        return this.commandExecutor.get(this.getSlotAsync(key));
    }
    
    @Override
    public RFuture<Integer> getSlotAsync(final String key) {
        return this.commandExecutor.readAsync(null, RedisCommands.KEYSLOT, this.map(key));
    }
    
    @Override
    public Iterable<String> getKeysByPattern(final String pattern) {
        return this.getKeysByPattern(pattern, 10);
    }
    
    @Override
    public Iterable<String> getKeysByPattern(final String pattern, final int count) {
        return this.getKeys(KeysScanOptions.defaults().pattern(pattern).chunkSize(count));
    }
    
    public <T> Iterable<T> getKeysByPattern(final RedisCommand<?> command, final String pattern, final int limit, final int count, final RType type) {
        final List<Iterable<T>> iterables = new ArrayList<Iterable<T>>();
        for (final MasterSlaveEntry entry : this.commandExecutor.getConnectionManager().getEntrySet()) {
            final Iterable<T> iterable = () -> this.createKeysIterator(entry, command, pattern, count, type);
            iterables.add(iterable);
        }
        return new CompositeIterable<T>(iterables, limit);
    }
    
    @Override
    public Iterable<String> getKeysWithLimit(final int limit) {
        return this.getKeysWithLimit(null, limit);
    }
    
    @Override
    public Iterable<String> getKeysWithLimit(final String pattern, final int limit) {
        return this.getKeys(KeysScanOptions.defaults().pattern(pattern).limit(limit));
    }
    
    @Override
    public Iterable<String> getKeys() {
        return this.getKeys(KeysScanOptions.defaults());
    }
    
    @Override
    public AsyncIterator<String> getKeysAsync() {
        return this.getKeysAsync(KeysScanOptions.defaults());
    }
    
    @Override
    public Iterable<String> getKeys(final KeysScanOptions options) {
        final KeysScanParams params = (KeysScanParams)options;
        return this.getKeysByPattern(this.scan, params.getPattern(), params.getLimit(), params.getChunkSize(), params.getType());
    }
    
    @Override
    public AsyncIterator<String> getKeysAsync(final KeysScanOptions options) {
        final KeysScanParams params = (KeysScanParams)options;
        final List<AsyncIterator<String>> asyncIterators = new ArrayList<AsyncIterator<String>>();
        for (final MasterSlaveEntry entry : this.commandExecutor.getConnectionManager().getEntrySet()) {
            final AsyncIterator<String> asyncIterator = new BaseAsyncIterator<String, Object>() {
                @Override
                protected RFuture<ScanResult<Object>> iterator(final RedisClient client, final String nextItPos) {
                    return RedissonKeys.this.scanIteratorAsync(client, entry, RedissonKeys.this.scan, nextItPos, params.getPattern(), params.getChunkSize(), params.getType());
                }
            };
            asyncIterators.add(asyncIterator);
        }
        return new CompositeAsyncIterator<String>(asyncIterators, params.getLimit());
    }
    
    @Override
    public Iterable<String> getKeys(final int count) {
        return this.getKeysByPattern(null, count);
    }
    
    private RFuture<ScanResult<Object>> scanIteratorAsync(final RedisClient client, final MasterSlaveEntry entry, final RedisCommand<?> command, final String startPos, String pattern, final int count, final RType type) {
        final List<Object> args = new ArrayList<Object>();
        args.add(startPos);
        if (pattern != null) {
            pattern = this.map(pattern);
            args.add("MATCH");
            args.add(pattern);
        }
        if (count > 0) {
            args.add("COUNT");
            args.add(count);
        }
        if (type != null) {
            args.add("TYPE");
            args.add(type.getValue());
        }
        return this.commandExecutor.readAsync(client, entry, StringCodec.INSTANCE, command, args.toArray());
    }
    
    public RFuture<ScanResult<Object>> scanIteratorAsync(final RedisClient client, final MasterSlaveEntry entry, final String startPos, final String pattern, final int count, final RType type) {
        return this.scanIteratorAsync(client, entry, this.scan, startPos, pattern, count, type);
    }
    
    private <T> Iterator<T> createKeysIterator(final MasterSlaveEntry entry, final RedisCommand<?> command, final String pattern, final int count, final RType type) {
        return (Iterator<T>)new RedissonBaseIterator<T>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonKeys.this.commandExecutor.get(RedissonKeys.this.scanIteratorAsync(client, entry, command, nextIterPos, pattern, count, type));
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonKeys.this.delete((String)value);
            }
        };
    }
    
    @Override
    public long touch(final String... names) {
        return this.commandExecutor.get(this.touchAsync(names));
    }
    
    @Override
    public RFuture<Long> touchAsync(final String... names) {
        if (names.length == 0) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        return this.commandExecutor.writeBatchedAsync(null, RedisCommands.TOUCH_LONG, (SlotCallback<Long, Long>)new LongSlotCallback(), (Object[])this.map(names));
    }
    
    @Override
    public long countExists(final String... names) {
        return this.commandExecutor.get(this.countExistsAsync(names));
    }
    
    @Override
    public RFuture<Long> countExistsAsync(final String... names) {
        if (names.length == 0) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        return this.commandExecutor.readBatchedAsync(StringCodec.INSTANCE, RedisCommands.EXISTS_LONG, (SlotCallback<Long, Long>)new LongSlotCallback(), (Object[])this.map(names));
    }
    
    @Override
    public String randomKey() {
        return this.commandExecutor.get(this.randomKeyAsync());
    }
    
    @Override
    public RFuture<String> randomKeyAsync() {
        return this.commandExecutor.readRandomAsync(StringCodec.INSTANCE, this.randomKey, new Object[0]);
    }
    
    @Override
    public long deleteByPattern(final String pattern) {
        return this.commandExecutor.get(this.deleteByPatternAsync(pattern));
    }
    
    @Override
    public RFuture<Long> deleteByPatternAsync(final String pattern) {
        return this.eraseByPatternAsync(false, pattern);
    }
    
    @Override
    public long unlinkByPattern(final String pattern) {
        return this.commandExecutor.get(this.unlinkByPatternAsync(pattern));
    }
    
    @Override
    public RFuture<Long> unlinkByPatternAsync(final String pattern) {
        return this.eraseByPatternAsync(true, pattern);
    }
    
    private RFuture<Long> eraseByPatternAsync(final boolean unlinkMode, final String pattern) {
        String commandName;
        Function<String[], Long> delegate;
        if (unlinkMode) {
            commandName = RedisCommands.UNLINK.getName();
            delegate = this::unlink;
        }
        else {
            commandName = RedisCommands.DEL.getName();
            delegate = this::delete;
        }
        if (!(this.commandExecutor instanceof CommandBatchService) && !(this.commandExecutor instanceof CommandReactiveBatchService) && !(this.commandExecutor instanceof CommandRxBatchService)) {
            final int batchSize = 500;
            final List<CompletableFuture<Long>> futures = new ArrayList<CompletableFuture<Long>>();
            for (final MasterSlaveEntry entry : this.commandExecutor.getConnectionManager().getEntrySet()) {
                final CompletableFuture<Long> future = new CompletableFuture<Long>();
                futures.add(future);
                this.commandExecutor.getServiceManager().getExecutor().execute(() -> {
                    long count = 0L;
                    try {
                        final Iterator<String> keysIterator = this.createKeysIterator(entry, this.scan, pattern, batchSize, null);
                        final List<String> keys = new ArrayList<String>();
                        while (keysIterator.hasNext()) {
                            final String key = keysIterator.next();
                            keys.add(key);
                            if (keys.size() % batchSize == 0) {
                                count += delegate.apply(keys.toArray(new String[0]));
                                keys.clear();
                            }
                        }
                        if (!keys.isEmpty()) {
                            count += delegate.apply(keys.toArray(new String[0]));
                            keys.clear();
                        }
                        future.complete(count);
                    }
                    catch (final Exception e) {
                        future.completeExceptionally(e);
                    }
                    return;
                });
            }
            final CompletableFuture<Void> future2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            final CompletableFuture<Long> res = future2.handle((r, e) -> {
                final long cc = futures.stream().filter(f -> f.isDone()).mapToLong(f -> f.getNow(0L)).sum();
                if (e != null) {
                    if (cc > 0L) {
                        new RedisException(cc + " keys have been deleted. But one or more nodes has an error", e);
                        final RedisException ex2;
                        final RedisException ex = ex2;
                        throw new CompletionException(ex);
                    }
                    else {
                        throw new CompletionException(e);
                    }
                }
                else {
                    return Long.valueOf(cc);
                }
            });
            return new CompletableFutureWrapper<Long>(res);
        }
        if (this.commandExecutor.getServiceManager().getCfg().isClusterConfig()) {
            throw new IllegalStateException("This method doesn't work in batch for Redis cluster mode. For Redis cluster execute it as non-batch method");
        }
        return this.commandExecutor.evalWriteAsync((String)null, null, RedisCommands.EVAL_LONG, "local keys = redis.call('keys', ARGV[1]) local n = 0 for i=1, #keys,5000 do n = n + redis.call(ARGV[2], unpack(keys, i, math.min(i+4999, table.getn(keys)))) end return n;", Collections.emptyList(), pattern, commandName);
    }
    
    @Override
    public long delete(final String... keys) {
        return this.commandExecutor.get(this.deleteAsync(keys));
    }
    
    @Override
    public long delete(final RObject... objects) {
        return this.commandExecutor.get(this.deleteAsync(objects));
    }
    
    @Override
    public RFuture<Long> deleteAsync(final RObject... objects) {
        final List<String> keys = new ArrayList<String>();
        for (final RObject obj : objects) {
            keys.add(obj.getName());
        }
        return this.deleteAsync((String[])keys.toArray(new String[0]));
    }
    
    @Override
    public long unlink(final String... keys) {
        return this.commandExecutor.get(this.unlinkAsync(keys));
    }
    
    @Override
    public RFuture<Long> unlinkAsync(final String... keys) {
        if (keys.length == 0) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        return this.commandExecutor.writeBatchedAsync(null, RedisCommands.UNLINK, (SlotCallback<Long, Long>)new LongSlotCallback(), (Object[])this.map(keys));
    }
    
    @Override
    public RFuture<Long> deleteAsync(final String... keys) {
        if (keys.length == 0) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        return this.commandExecutor.writeBatchedAsync(null, RedisCommands.DEL, (SlotCallback<Long, Long>)new LongSlotCallback(), (Object[])this.map(keys));
    }
    
    private String map(final String key) {
        return this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(key);
    }
    
    private String unmap(final String key) {
        return this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(key);
    }
    
    private List<String> unmap(final List<String> keys) {
        return keys.stream().map(k -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(k)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private String[] map(final String[] keys) {
        return Arrays.stream(keys).map(k -> this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k)).toArray(String[]::new);
    }
    
    @Override
    public long count() {
        return this.commandExecutor.get(this.countAsync());
    }
    
    @Override
    public RFuture<Long> countAsync() {
        final List<CompletableFuture<Long>> futures = this.commandExecutor.readAllAsync(RedisCommands.DBSIZE, new Object[0]);
        final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        final CompletableFuture<Long> s = f.thenApply(r -> futures.stream().mapToLong(v -> v.getNow(0L)).sum());
        return new CompletableFutureWrapper<Long>(s);
    }
    
    @Override
    public void flushdbParallel() {
        this.commandExecutor.get(this.flushdbParallelAsync());
    }
    
    @Override
    public RFuture<Void> flushdbParallelAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FLUSHDB_ASYNC, new Object[0]);
    }
    
    @Override
    public void flushallParallel() {
        this.commandExecutor.get(this.flushallParallelAsync());
    }
    
    @Override
    public RFuture<Void> flushallParallelAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FLUSHALL_ASYNC, new Object[0]);
    }
    
    @Override
    public void flushdb() {
        this.commandExecutor.get(this.flushdbAsync());
    }
    
    @Override
    public RFuture<Void> flushdbAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FLUSHDB, new Object[0]);
    }
    
    @Override
    public void flushall() {
        this.commandExecutor.get(this.flushallAsync());
    }
    
    @Override
    public RFuture<Void> flushallAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FLUSHALL, new Object[0]);
    }
    
    @Override
    public long remainTimeToLive(final String name) {
        return this.commandExecutor.get(this.remainTimeToLiveAsync(name));
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync(final String name) {
        return this.commandExecutor.readAsync(this.map(name), StringCodec.INSTANCE, RedisCommands.PTTL, this.map(name));
    }
    
    @Override
    public void rename(final String currentName, final String newName) {
        this.commandExecutor.get(this.renameAsync(currentName, newName));
    }
    
    @Override
    public RFuture<Void> renameAsync(final String currentName, final String newName) {
        return this.commandExecutor.writeAsync(this.map(currentName), RedisCommands.RENAME, this.map(currentName), this.map(newName));
    }
    
    @Override
    public boolean renamenx(final String oldName, final String newName) {
        return this.commandExecutor.get(this.renamenxAsync(oldName, newName));
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String oldName, final String newName) {
        return this.commandExecutor.writeAsync(this.map(oldName), RedisCommands.RENAMENX, this.map(oldName), this.map(newName));
    }
    
    @Override
    public boolean clearExpire(final String name) {
        return this.commandExecutor.get(this.clearExpireAsync(name));
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync(final String name) {
        return this.commandExecutor.writeAsync(this.map(name), StringCodec.INSTANCE, RedisCommands.PERSIST, this.map(name));
    }
    
    @Override
    public boolean expireAt(final String name, final long timestamp) {
        return this.commandExecutor.get(this.expireAtAsync(name, timestamp));
    }
    
    @Override
    public RFuture<Boolean> expireAtAsync(final String name, final long timestamp) {
        return this.commandExecutor.writeAsync(this.map(name), StringCodec.INSTANCE, RedisCommands.PEXPIREAT, this.map(name), timestamp);
    }
    
    @Override
    public boolean expire(final String name, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.get(this.expireAsync(name, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> expireAsync(final String name, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.writeAsync(this.map(name), StringCodec.INSTANCE, RedisCommands.PEXPIRE, this.map(name), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public void migrate(final String name, final String host, final int port, final int database, final long timeout) {
        this.commandExecutor.get(this.migrateAsync(name, host, port, database, timeout));
    }
    
    @Override
    public RFuture<Void> migrateAsync(final String name, final String host, final int port, final int database, final long timeout) {
        return this.commandExecutor.writeAsync(this.map(name), RedisCommands.MIGRATE, host, port, this.map(name), database, timeout);
    }
    
    @Override
    public void copy(final String name, final String host, final int port, final int database, final long timeout) {
        this.commandExecutor.get(this.copyAsync(name, host, port, database, timeout));
    }
    
    @Override
    public RFuture<Void> copyAsync(final String name, final String host, final int port, final int database, final long timeout) {
        return this.commandExecutor.writeAsync(this.map(name), RedisCommands.MIGRATE, host, port, this.map(name), database, timeout, "COPY");
    }
    
    @Override
    public boolean move(final String name, final int database) {
        return this.commandExecutor.get(this.moveAsync(name, database));
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final String name, final int database) {
        return this.commandExecutor.writeAsync(this.map(name), RedisCommands.MOVE, this.map(name), database);
    }
    
    @Override
    public Stream<String> getKeysStreamByPattern(final String pattern) {
        return this.toStream(this.getKeysByPattern(pattern).iterator());
    }
    
    protected <T> Stream<T> toStream(final Iterator<T> iterator) {
        final Spliterator<T> spliterator = Spliterators.spliteratorUnknownSize((Iterator<? extends T>)iterator, 256);
        return StreamSupport.stream(spliterator, false);
    }
    
    @Override
    public Stream<String> getKeysStreamByPattern(final String pattern, final int count) {
        return this.toStream(this.getKeysByPattern(pattern, count).iterator());
    }
    
    @Override
    public Stream<String> getKeysStream() {
        return this.toStream(this.getKeys().iterator());
    }
    
    @Override
    public Stream<String> getKeysStream(final KeysScanOptions options) {
        return this.toStream(this.getKeys(options).iterator());
    }
    
    @Override
    public Stream<String> getKeysStream(final int count) {
        return this.toStream(this.getKeys(count).iterator());
    }
    
    @Override
    public void swapdb(final int db1, final int db2) {
        this.commandExecutor.get(this.swapdbAsync(db1, db2));
    }
    
    @Override
    public RFuture<Void> swapdbAsync(final int db1, final int db2) {
        return this.commandExecutor.writeAsync(null, RedisCommands.SWAPDB, db1, db2);
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        return this.commandExecutor.get(this.addListenerAsync(listener));
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof NewObjectListener) {
            return this.addListenerAsync("__keyevent@*:new", (NewObjectListener)listener, NewObjectListener::onNew);
        }
        if (listener instanceof SetObjectListener) {
            return this.addListenerAsync("__keyevent@*:set", (SetObjectListener)listener, SetObjectListener::onSet);
        }
        if (listener instanceof ExpiredObjectListener) {
            return this.addListenerAsync("__keyevent@*:expired", (ExpiredObjectListener)listener, ExpiredObjectListener::onExpired);
        }
        if (listener instanceof DeletedObjectListener) {
            return this.addListenerAsync("__keyevent@*:del", (DeletedObjectListener)listener, DeletedObjectListener::onDeleted);
        }
        if (!(listener instanceof FlushListener)) {
            throw new IllegalArgumentException();
        }
        if (this.commandExecutor.getServiceManager().getCfg().getProtocol() != Protocol.RESP3) {
            throw new IllegalStateException("`protocol` config setting should be set to RESP3 value");
        }
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        final CompletableFuture<Integer> r = subscribeService.subscribe(this.commandExecutor, (FlushListener)listener);
        return new CompletableFutureWrapper<Integer>(r);
    }
    
    private <T extends ObjectListener> RFuture<Integer> addListenerAsync(final String name, final T listener, final BiConsumer<T, String> consumer) {
        final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
        return topic.addListenerAsync(String.class, (pattern, channel, msg) -> consumer.accept(listener, msg));
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.commandExecutor.get(this.removeListenerAsync(listenerId));
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        CompletableFuture<Void> f = subscribeService.removeFlushListenerAsync(listenerId);
        f = f.thenCompose(r -> this.removeListenerAsync(null, listenerId, "__keyevent@*:expired", "__keyevent@*:del", "__keyevent@*:set", "__keyevent@*:new"));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    private RFuture<Void> removeListenerAsync(final RFuture<Void> future, final int listenerId, final String... names) {
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>(names.length + 1);
        if (future != null) {
            futures.add(future.toCompletableFuture());
        }
        for (final String name : names) {
            final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
            final RFuture<Void> f1 = topic.removeListenerAsync(listenerId);
            futures.add(f1.toCompletableFuture());
        }
        final CompletableFuture<Void> f2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return new CompletableFutureWrapper<Void>(f2);
    }
}
