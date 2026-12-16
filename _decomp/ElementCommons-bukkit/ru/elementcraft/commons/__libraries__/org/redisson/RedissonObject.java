// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import ru.elementcraft.commons.__libraries__.org.redisson.api.DeletedObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ExpiredObjectListener;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import java.util.concurrent.CompletableFuture;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectEncoding;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayList;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.command.BatchService;
import java.util.function.Consumer;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;

public abstract class RedissonObject implements RObject
{
    protected CommandAsyncExecutor commandExecutor;
    protected String name;
    protected final Codec codec;
    private final Map<String, Collection<Integer>> listeners;
    
    public RedissonObject(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        this.listeners = new ConcurrentHashMap<String, Collection<Integer>>();
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.commandExecutor = commandExecutor;
        if (name == null) {
            throw new NullPointerException("name can't be null");
        }
        this.setName(name);
    }
    
    public RedissonObject(final CommandAsyncExecutor commandExecutor, final String name) {
        this(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor, name);
    }
    
    public static String prefixName(final String prefix, final String name) {
        if (name.contains("{")) {
            return prefix + ":" + name;
        }
        return prefix + ":{" + name + "}";
    }
    
    public ServiceManager getServiceManager() {
        return this.commandExecutor.getServiceManager();
    }
    
    public static String suffixName(final String name, final String suffix) {
        if (name.contains("{")) {
            return name + ":" + suffix;
        }
        return "{" + name + "}:" + suffix;
    }
    
    protected final <T> Stream<T> toStream(final Iterator<T> iterator) {
        final Spliterator<T> spliterator = Spliterators.spliteratorUnknownSize((Iterator<? extends T>)iterator, 256);
        return StreamSupport.stream(spliterator, false);
    }
    
    protected final <V> V get(final RFuture<V> future) {
        return this.commandExecutor.get(future);
    }
    
    protected final long toSeconds(final long timeout, final TimeUnit unit) {
        long seconds = unit.toSeconds(timeout);
        if (timeout != 0L && seconds == 0L) {
            seconds = 1L;
        }
        return seconds;
    }
    
    @Override
    public String getName() {
        return this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(this.name);
    }
    
    public final String getRawName() {
        return this.name;
    }
    
    protected String getRawName(final Object o) {
        return this.getRawName();
    }
    
    protected void setName(final String name) {
        this.name = this.mapName(name);
    }
    
    @Override
    public void rename(final String newName) {
        this.get(this.renameAsync(newName));
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.MEMORY_USAGE, this.getRawName());
    }
    
    public final RFuture<Long> sizeInMemoryAsync(final List<Object> keys) {
        return this.sizeInMemoryAsync(this.commandExecutor, keys);
    }
    
    public final RFuture<Long> sizeInMemoryAsync(final CommandAsyncExecutor commandExecutor, final List<Object> keys) {
        return commandExecutor.evalWriteAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.EVAL_LONG, "local total = 0;for j = 1, #KEYS, 1 do local size = redis.call('memory', 'usage', KEYS[j]); if size ~= false then total = total + size;end; end; return total; ", keys, new Object[0]);
    }
    
    @Override
    public long sizeInMemory() {
        return this.get(this.sizeInMemoryAsync());
    }
    
    @Override
    public final RFuture<Boolean> copyAsync(final String destination) {
        return this.copyAsync(destination, -1);
    }
    
    @Override
    public final RFuture<Boolean> copyAsync(final String destination, final int database) {
        return this.copyAsync(Arrays.asList(this.getRawName(), this.mapName(destination)), database, false);
    }
    
    @Override
    public final RFuture<Boolean> copyAndReplaceAsync(final String destination) {
        return this.copyAndReplaceAsync(destination, -1);
    }
    
    @Override
    public final RFuture<Boolean> copyAndReplaceAsync(final String destination, final int database) {
        return this.copyAsync(Arrays.asList(this.getRawName(), this.mapName(destination)), database, true);
    }
    
    protected RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        return this.copyAsync(this.commandExecutor, keys, database, replace);
    }
    
    protected final RFuture<Void> renameAsync(final List<Object> keys) {
        return this.renameAsync(this.commandExecutor, keys, () -> {});
    }
    
    protected final RFuture<Void> renamenxAsync(final List<Object> keys) {
        return this.renameAsync(this.commandExecutor, keys, () -> {});
    }
    
    protected final RFuture<Boolean> copyAsync(final CommandAsyncExecutor commandExecutor, final List<Object> keys, final int database, final boolean replace) {
        if (keys.size() == 2) {
            final List<Object> args = new LinkedList<Object>();
            args.add(keys.get(0));
            args.add(keys.get(1));
            if (database >= 0) {
                args.add("DB");
                args.add(database);
            }
            if (replace) {
                args.add("REPLACE");
            }
            return commandExecutor.writeAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.COPY, args.toArray());
        }
        return commandExecutor.evalWriteAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local res = 0;local newKeysIndex = #KEYS/2; for j = 1, newKeysIndex, 1 do if tonumber(ARGV[1]) >= 0 then if ARGV[2] == '1' then res = res + redis.call('copy', KEYS[j], KEYS[newKeysIndex + j], 'db', ARGV[1], 'replace'); else res = res + redis.call('copy', KEYS[j], KEYS[newKeysIndex + j], 'db', ARGV[1]); end; else if ARGV[2] == '1' then res = res + redis.call('copy', KEYS[j], KEYS[newKeysIndex + j], 'replace'); else res = res + redis.call('copy', KEYS[j], KEYS[newKeysIndex + j]); end; end; end; return math.min(res, 1); ", keys, database, Boolean.compare(replace, false));
    }
    
    protected final RFuture<Void> renameAsync(final CommandAsyncExecutor commandExecutor, final List<Object> keys, final Runnable runnable) {
        if (keys.size() == 2) {
            final List<Object> args = new LinkedList<Object>();
            args.add(keys.get(0));
            args.add(keys.get(1));
            CompletionStage<Void> f = (CompletionStage<Void>)commandExecutor.writeAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.RENAME, args.toArray());
            f = f.thenAccept(r -> this.setName(keys.get(1)));
            return new CompletableFutureWrapper<Void>(f);
        }
        CompletionStage<Void> f2 = (CompletionStage<Void>)commandExecutor.evalWriteAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.EVAL_VOID, "local newKeysIndex = #KEYS/2; for j = 1, newKeysIndex, 1 do if redis.call('exists', KEYS[j]) == 1 then redis.call('rename', KEYS[j], KEYS[newKeysIndex + j]); end; end; ", keys, new Object[0]);
        f2 = f2.thenAccept(r -> runnable.run());
        return new CompletableFutureWrapper<Void>(f2);
    }
    
    protected final RFuture<Boolean> renamenxAsync(final CommandAsyncExecutor commandExecutor, final List<Object> keys, final Consumer<Boolean> callback) {
        if (keys.size() == 2) {
            final List<Object> args = new LinkedList<Object>();
            args.add(keys.get(0));
            args.add(keys.get(1));
            CompletionStage<Boolean> f = (CompletionStage<Boolean>)commandExecutor.writeAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.RENAMENX, args.toArray());
            f = f.thenApply(value -> {
                if (value) {
                    this.setName(keys.get(1));
                }
                return value;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        CompletionStage<Boolean> f2 = (CompletionStage<Boolean>)commandExecutor.evalWriteAsync(keys.get(0), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local newKeysIndex = #KEYS/2; for j = newKeysIndex+1, #KEYS, 1 do if redis.call('exists', KEYS[j]) == 1 then return 0; end; end; for j = 1, newKeysIndex, 1 do redis.call('renamenx', KEYS[j], KEYS[newKeysIndex + j]); end; return 1;", keys, new Object[0]);
        f2 = f2.thenApply(r -> {
            callback.accept(r);
            return r;
        });
        return new CompletableFutureWrapper<Boolean>(f2);
    }
    
    @Override
    public final boolean copy(final String destination) {
        return this.get(this.copyAsync(destination));
    }
    
    @Override
    public final boolean copy(final String destination, final int database) {
        return this.get(this.copyAsync(destination, database));
    }
    
    @Override
    public final boolean copyAndReplace(final String destination) {
        return this.get(this.copyAndReplaceAsync(destination));
    }
    
    @Override
    public final boolean copyAndReplace(final String destination, final int database) {
        return this.get(this.copyAndReplaceAsync(destination, database));
    }
    
    protected final String mapName(final String name) {
        return this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(name);
    }
    
    protected final void checkNotBatch() {
        if (this.commandExecutor instanceof BatchService) {
            throw new IllegalStateException("This method doesn't work in batch mode.");
        }
    }
    
    @Override
    public RFuture<Void> renameAsync(final String newName) {
        if (this.getServiceManager().getCfg().isClusterConfig()) {
            this.checkNotBatch();
            final String nn = this.mapName(newName);
            final String oldName = this.getRawName();
            final CompletionStage<Void> f = this.dumpAsync().thenCompose(val -> this.commandExecutor.writeAsync(nn, StringCodec.INSTANCE, RedisCommands.RESTORE, nn, 0, val, "REPLACE")).thenCompose(val -> {
                this.setName(newName);
                return this.deleteAsync(oldName).thenApply(r -> null);
            });
            return new CompletableFutureWrapper<Void>(f);
        }
        final RFuture<Void> future = this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.RENAME, this.getRawName(), this.mapName(newName));
        final CompletionStage<Void> f2 = future.thenAccept(r -> this.setName(newName));
        return new CompletableFutureWrapper<Void>(f2);
    }
    
    @Override
    public void migrate(final String host, final int port, final int database, final long timeout) {
        this.get(this.migrateAsync(host, port, database, timeout));
    }
    
    @Override
    public RFuture<Void> migrateAsync(final String host, final int port, final int database, final long timeout) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.MIGRATE, host, port, this.getRawName(), database, timeout);
    }
    
    @Override
    public void copy(final String host, final int port, final int database, final long timeout) {
        this.get(this.copyAsync(host, port, database, timeout));
    }
    
    @Override
    public RFuture<Void> copyAsync(final String host, final int port, final int database, final long timeout) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.MIGRATE, host, port, this.getRawName(), database, timeout, "COPY");
    }
    
    @Override
    public boolean move(final int database) {
        return this.get(this.moveAsync(database));
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final int database) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.MOVE, this.getRawName(), database);
    }
    
    @Override
    public boolean renamenx(final String newName) {
        return this.get(this.renamenxAsync(newName));
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String newName) {
        final RFuture<Boolean> future = this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.RENAMENX, this.getRawName(), newName);
        final CompletionStage<Boolean> f = future.thenApply(value -> {
            if (value) {
                this.setName(newName);
            }
            return value;
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public boolean delete() {
        return this.get(this.deleteAsync());
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.DEL_BOOL, this.getRawName());
    }
    
    protected final RFuture<Boolean> deleteAsync(final String... keys) {
        return this.commandExecutor.writeAsync(keys[0], StringCodec.INSTANCE, RedisCommands.DEL_OBJECTS, (Object[])keys);
    }
    
    @Override
    public boolean unlink() {
        return this.get(this.unlinkAsync());
    }
    
    @Override
    public RFuture<Boolean> unlinkAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.UNLINK_BOOL, this.getRawName());
    }
    
    @Override
    public boolean touch() {
        return this.get(this.touchAsync());
    }
    
    @Override
    public RFuture<Boolean> touchAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.TOUCH, this.getRawName());
    }
    
    @Override
    public boolean isExists() {
        return this.get(this.isExistsAsync());
    }
    
    @Override
    public RFuture<Boolean> isExistsAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EXISTS, this.getRawName());
    }
    
    @Override
    public Codec getCodec() {
        return this.codec;
    }
    
    protected List<ByteBuf> encode(final Collection<?> values) {
        final List<ByteBuf> result = new ArrayList<ByteBuf>(values.size());
        for (final Object object : values) {
            this.encode(result, object);
        }
        return result;
    }
    
    public void encode(final Collection<Object> params, final Collection<?> values) {
        try {
            for (final Object object : values) {
                params.add(this.encode(object));
            }
        }
        catch (final Exception e) {
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    public final String getLockByMapKey(final Object key, final String suffix) {
        final ByteBuf keyState = this.encodeMapKey(key);
        try {
            return suffixName(this.getRawName(key), Hash.hash128toBase64(keyState) + ":" + suffix);
        }
        finally {
            keyState.release();
        }
    }
    
    public final String getLockByValue(final Object key, final String suffix) {
        final ByteBuf keyState = this.encode(key);
        try {
            return suffixName(this.getRawName(key), Hash.hash128toBase64(keyState) + ":" + suffix);
        }
        finally {
            keyState.release();
        }
    }
    
    protected final void encodeMapKeys(final Collection<Object> params, final Collection<?> values) {
        try {
            for (final Object object : values) {
                params.add(this.encodeMapKey(object));
            }
        }
        catch (final Exception e) {
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    protected final void encode(final Collection<Object> params, final Consumer<Collection<Object>> func) {
        try {
            func.accept(params);
        }
        catch (final Exception e) {
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    protected final void encodeMapValues(final Collection<Object> params, final Collection<?> values) {
        try {
            for (final Object object : values) {
                params.add(this.encodeMapValue(object));
            }
        }
        catch (final Exception e) {
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    public ByteBuf encode(final Object value) {
        return this.commandExecutor.encode(this.codec, value);
    }
    
    public void encode(final Collection<?> params, final Object value) {
        try {
            final Object v = this.encode(value);
            params.add(v);
        }
        catch (final Exception e) {
            final Object v;
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    public final ByteBuf encodeMapKey(final Object value) {
        return this.commandExecutor.encodeMapKey(this.codec, value);
    }
    
    public final ByteBuf encodeMapKey(final Object value, final Collection<Object> params) {
        try {
            return this.encodeMapKey(value);
        }
        catch (final Exception e) {
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
    
    public final ByteBuf encodeMapValue(final Object value) {
        return this.commandExecutor.encodeMapValue(this.codec, value);
    }
    
    @Override
    public byte[] dump() {
        return this.get(this.dumpAsync());
    }
    
    @Override
    public RFuture<byte[]> dumpAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), ByteArrayCodec.INSTANCE, RedisCommands.DUMP, this.getRawName());
    }
    
    @Override
    public void restore(final byte[] state) {
        this.get(this.restoreAsync(state));
    }
    
    @Override
    public RFuture<Void> restoreAsync(final byte[] state) {
        return this.restoreAsync(state, 0L, null);
    }
    
    @Override
    public void restore(final byte[] state, final long timeToLive, final TimeUnit timeUnit) {
        this.get(this.restoreAsync(state, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Void> restoreAsync(final byte[] state, final long timeToLive, final TimeUnit timeUnit) {
        long ttl = 0L;
        if (timeToLive > 0L) {
            ttl = timeUnit.toMillis(timeToLive);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.RESTORE, this.getRawName(), ttl, state);
    }
    
    @Override
    public void restoreAndReplace(final byte[] state, final long timeToLive, final TimeUnit timeUnit) {
        this.get(this.restoreAndReplaceAsync(state, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Void> restoreAndReplaceAsync(final byte[] state, final long timeToLive, final TimeUnit timeUnit) {
        long ttl = 0L;
        if (timeToLive > 0L) {
            ttl = timeUnit.toMillis(timeToLive);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.RESTORE, this.getRawName(), ttl, state, "REPLACE");
    }
    
    @Override
    public void restoreAndReplace(final byte[] state) {
        this.get(this.restoreAndReplaceAsync(state));
    }
    
    @Override
    public RFuture<Void> restoreAndReplaceAsync(final byte[] state) {
        return this.restoreAndReplaceAsync(state, 0L, null);
    }
    
    @Override
    public Long getIdleTime() {
        return this.get(this.getIdleTimeAsync());
    }
    
    @Override
    public int getReferenceCount() {
        return this.get(this.getReferenceCountAsync());
    }
    
    @Override
    public int getAccessFrequency() {
        return this.get(this.getAccessFrequencyAsync());
    }
    
    @Override
    public ObjectEncoding getInternalEncoding() {
        return this.get(this.getInternalEncodingAsync());
    }
    
    @Override
    public RFuture<Long> getIdleTimeAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.OBJECT_IDLETIME, this.getRawName());
    }
    
    @Override
    public RFuture<Integer> getReferenceCountAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.OBJECT_REFCOUNT, this.getRawName());
    }
    
    @Override
    public RFuture<Integer> getAccessFrequencyAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.OBJECT_FREQ, this.getRawName());
    }
    
    @Override
    public RFuture<ObjectEncoding> getInternalEncodingAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.OBJECT_ENCODING, this.getRawName());
    }
    
    protected final void removeListener(final int listenerId, final String... names) {
        for (final String name : names) {
            final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
            topic.removeListener(listenerId);
            this.removeListenerId(name, listenerId);
        }
    }
    
    protected final Collection<Integer> getListenerIdsByName(final String name) {
        return this.listeners.getOrDefault(name, (Collection<Integer>)Collections.emptyList());
    }
    
    protected final String getNameByListenerId(final int listenerId) {
        for (final Map.Entry<String, Collection<Integer>> entry : this.listeners.entrySet()) {
            if (entry.getValue().contains(listenerId)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    protected final void removeListenerId(final String name, final int listenerId) {
        this.listeners.computeIfPresent(name, (k, ids) -> {
            ids.remove(listenerId);
            if (ids.isEmpty()) {
                return null;
            }
            else {
                return (Collection<Integer>)(Collection<Integer>)ids;
            }
        });
    }
    
    protected final RFuture<Void> removeListenerAsync(final RFuture<Void> future, final int listenerId, final String... names) {
        final List<CompletableFuture<Void>> futures = new ArrayList<CompletableFuture<Void>>(names.length + 1);
        if (future != null) {
            futures.add(future.toCompletableFuture());
        }
        for (final String name : names) {
            final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
            final RFuture<Void> f1 = topic.removeListenerAsync(listenerId);
            futures.add(f1.toCompletableFuture());
            this.removeListenerId(name, listenerId);
        }
        final CompletableFuture<Void> f2 = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return new CompletableFutureWrapper<Void>(f2);
    }
    
    protected final int addTrackingListener(final TrackingListener listener) {
        return this.addTrackingListenerAsync(listener).toCompletableFuture().join();
    }
    
    protected final RFuture<Integer> addTrackingListenerAsync(final TrackingListener listener) {
        if (!this.getServiceManager().isResp3()) {
            throw new IllegalStateException("`protocol` config setting should be set to RESP3 value");
        }
        this.commandExecutor = this.commandExecutor.copy(true);
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        final CompletableFuture<Integer> r = subscribeService.subscribe(this.getRawName(), StringCodec.INSTANCE, this.commandExecutor, listener);
        return new CompletableFutureWrapper<Integer>(r);
    }
    
    protected <T extends ObjectListener> int addListener(final String name, final T listener, final BiConsumer<T, String> consumer) {
        return this.addListener(name, listener, consumer, m -> m.equals(this.getRawName()));
    }
    
    protected final <T extends ObjectListener> int addListener(final String name, final T listener, final BiConsumer<T, String> consumer, final Function<String, Boolean> condition) {
        final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
        final int id = topic.addListener(String.class, (pattern, channel, msg) -> {
            if (condition.apply(msg)) {
                consumer.accept(listener, msg);
            }
            return;
        });
        this.addListenerId(name, id);
        return id;
    }
    
    protected <T extends ObjectListener> RFuture<Integer> addListenerAsync(final String name, final T listener, final BiConsumer<T, String> consumer) {
        return this.addListenerAsync(name, listener, consumer, m -> m.equals(this.getRawName()));
    }
    
    protected final <T extends ObjectListener> RFuture<Integer> addListenerAsync(final String name, final T listener, final BiConsumer<T, String> consumer, final Function<String, Boolean> condition) {
        final RPatternTopic topic = new RedissonPatternTopic(StringCodec.INSTANCE, this.commandExecutor, name);
        final RFuture<Integer> f = topic.addListenerAsync(String.class, (pattern, channel, msg) -> {
            if (condition.apply(msg)) {
                consumer.accept(listener, msg);
            }
            return;
        });
        final CompletionStage<Integer> r = f.thenApply(id -> {
            this.addListenerId(name, id);
            return id;
        });
        return new CompletableFutureWrapper<Integer>(r);
    }
    
    protected final void addListenerId(final String name, final Integer id) {
        final Collection<Integer> ids = this.listeners.computeIfAbsent(name, k -> Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
        ids.add(id);
    }
    
    protected final void removeListeners() {
        for (final Map.Entry<String, Collection<Integer>> entry : this.listeners.entrySet()) {
            for (final Integer id : entry.getValue()) {
                this.removeListener(id, entry.getKey());
            }
        }
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof ExpiredObjectListener) {
            return this.addListener("__keyevent@*:expired", (ExpiredObjectListener)listener, ExpiredObjectListener::onExpired);
        }
        if (listener instanceof DeletedObjectListener) {
            return this.addListener("__keyevent@*:del", (DeletedObjectListener)listener, DeletedObjectListener::onDeleted);
        }
        throw new IllegalArgumentException();
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof ExpiredObjectListener) {
            return this.addListenerAsync("__keyevent@*:expired", (ExpiredObjectListener)listener, ExpiredObjectListener::onExpired);
        }
        if (listener instanceof DeletedObjectListener) {
            return this.addListenerAsync("__keyevent@*:del", (DeletedObjectListener)listener, DeletedObjectListener::onDeleted);
        }
        throw new IllegalArgumentException("This type of listener can't be added to this object");
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:expired", "__keyevent@*:del");
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(null, listenerId, "__keyevent@*:expired", "__keyevent@*:del");
    }
    
    protected final RFuture<Void> removeListenerAsync(final int listenerId, final String... names) {
        final List<String> ns = new ArrayList<String>(Arrays.asList(names));
        ns.addAll(Arrays.asList("__keyevent@*:expired", "__keyevent@*:del"));
        return this.removeListenerAsync(null, listenerId, (String[])ns.toArray(new String[0]));
    }
    
    protected final void removeTrackingListener(final int listenerId) {
        this.removeTrackingListenerAsync(listenerId).toCompletableFuture().join();
    }
    
    protected final RFuture<Void> removeTrackingListenerAsync(final int listenerId) {
        final PublishSubscribeService subscribeService = this.commandExecutor.getConnectionManager().getSubscribeService();
        if (!subscribeService.hasEntry(ChannelName.TRACKING)) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        CompletableFuture<Void> f = subscribeService.removeListenerAsync(PubSubType.UNSUBSCRIBE, ChannelName.TRACKING, listenerId);
        f = f.whenComplete((r, e) -> {
            if (!this.commandExecutor.isTrackChanges()) {
                this.commandExecutor = this.commandExecutor.copy(false);
            }
            return;
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    protected final List<String> map(final String[] keys) {
        return Arrays.stream(keys).map(k -> this.mapName(k)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    protected final PublishSubscribeService getSubscribeService() {
        return this.commandExecutor.getConnectionManager().getSubscribeService();
    }
}
