// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.JsonTypeConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.JsonType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StringListListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.NumberConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.LongNumberConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListFirstObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import java.util.Collections;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodecWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucket;

public class RedissonJsonBucket<V> extends RedissonExpirable implements RJsonBucket<V>
{
    public RedissonJsonBucket(final JsonCodec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(new JsonCodecWrapper(codec), connectionManager, name);
    }
    
    @Override
    public long size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<Long> stringSizeMulti(final String path) {
        return this.get(this.stringSizeMultiAsync(path));
    }
    
    @Override
    public RFuture<List<Long>> stringSizeMultiAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_STRLEN_LIST, this.getRawName(), path);
    }
    
    @Override
    public Long stringSize(final String path) {
        return this.get(this.stringSizeAsync(path));
    }
    
    @Override
    public RFuture<Long> stringSizeAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_STRLEN, this.getRawName(), path);
    }
    
    @Override
    public V get() {
        return this.get(this.getAsync());
    }
    
    @Override
    public RFuture<V> getAsync() {
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.JSON_GET, this.getRawName(), ".");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.JSON_GET, this.getRawName());
    }
    
    @Override
    public <T> T get(final JsonCodec codec, final String... paths) {
        return this.get(this.getAsync(codec, paths));
    }
    
    @Override
    public <T> RFuture<T> getAsync(final JsonCodec codec, String... paths) {
        if (this.getServiceManager().isResp3() && paths.length == 0) {
            paths = new String[] { "." };
        }
        final List<Object> args = new ArrayList<Object>();
        args.add(this.getRawName());
        args.addAll(Arrays.asList(paths));
        return this.commandExecutor.readAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_GET, args.toArray());
    }
    
    @Override
    public V getAndDelete() {
        return this.get(this.getAndDeleteAsync());
    }
    
    @Override
    public RFuture<V> getAndDeleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('del', KEYS[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public boolean setIfAbsent(final V value) {
        return this.get(this.setIfAbsentAsync(value));
    }
    
    @Override
    public boolean setIfAbsent(final V value, final Duration duration) {
        return this.get(this.setIfAbsentAsync(value, duration));
    }
    
    @Override
    public RFuture<Boolean> setIfAbsentAsync(final V value) {
        return this.setIfAbsentAsync("$", value);
    }
    
    @Override
    public RFuture<Boolean> setIfAbsentAsync(final V value, final Duration duration) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('json.set', KEYS[1], '$', ARGV[1], 'NX'); if currValue ~= false then redis.call('pexpire', KEYS[1], ARGV[2]); return 1;end;return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), duration.toMillis());
    }
    
    @Override
    public boolean trySet(final V value) {
        return this.get(this.trySetAsync(value));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V value) {
        return this.trySetAsync("$", value);
    }
    
    @Override
    public boolean setIfAbsent(final String path, final Object value) {
        return this.get(this.setIfAbsentAsync(path, value));
    }
    
    @Override
    public RFuture<Boolean> setIfAbsentAsync(final String path, final Object value) {
        if (value == null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.NOT_EXISTS, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.JSON_SET_BOOLEAN, this.getRawName(), path, this.encode(value), "NX");
    }
    
    @Override
    public boolean trySet(final String path, final Object value) {
        return this.get(this.trySetAsync(path, value));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final String path, final Object value) {
        if (value == null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.NOT_EXISTS, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.JSON_SET_BOOLEAN, this.getRawName(), path, this.encode(value), "NX");
    }
    
    @Override
    public boolean trySet(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.trySetAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('json.set', KEYS[1], '$', ARGV[1], 'NX'); if currValue ~= false then redis.call('pexpire', KEYS[1], ARGV[2]); return 1;end;return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public boolean setIfExists(final V value) {
        return this.get(this.setIfExistsAsync(value));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value) {
        return this.setIfExistsAsync("$", value);
    }
    
    @Override
    public boolean setIfExists(final String path, final Object value) {
        return this.get(this.setIfExistsAsync(path, value));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final String path, final Object value) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.JSON_SET_BOOLEAN, this.getRawName(), path, this.encode(value), "XX");
    }
    
    @Override
    public boolean setIfExists(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.setIfExistsAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('json.set', KEYS[1], '$', ARGV[1], 'XX'); if currValue ~= false then redis.call('pexpire', KEYS[1], ARGV[2]); return 1;end;return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public boolean setIfExists(final V value, final Duration duration) {
        return this.get(this.setIfExistsAsync(value, duration));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value, final Duration duration) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('json.set', KEYS[1], '$', ARGV[1], 'XX'); if currValue ~= false then redis.call('pexpire', KEYS[1], ARGV[2]); return 1;end;return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), duration.toMillis());
    }
    
    @Override
    public boolean compareAndSet(final V expect, final V update) {
        return this.get(this.compareAndSetAsync(expect, update));
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final V expect, final V update) {
        if (expect == null && update == null) {
            return this.trySetAsync(null);
        }
        if (expect == null) {
            return this.trySetAsync(update);
        }
        return this.compareAndSetUpdateAsync("$", expect, update);
    }
    
    @Override
    public boolean compareAndSet(final String path, final Object expect, final Object update) {
        return this.get(this.compareAndSetAsync(path, expect, update));
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final String path, Object expect, final Object update) {
        if (path == null) {
            throw new NullPointerException("path can't be null");
        }
        if (expect == null && update == null) {
            return this.trySetAsync(path, null);
        }
        if (expect == null) {
            return this.trySetAsync(path, update);
        }
        if (path.startsWith("$")) {
            expect = Arrays.asList(expect);
        }
        return this.compareAndSetUpdateAsync(path, expect, update);
    }
    
    protected RFuture<Boolean> compareAndSetUpdateAsync(final String path, final Object expect, final Object update) {
        if (update == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('json.get', KEYS[1], ARGV[1]) == ARGV[2] then redis.call('json.del', KEYS[1], ARGV[1]); return 1 else return 0 end;", (List<Object>)Collections.singletonList(this.getRawName()), path, this.encode(expect));
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('json.get', KEYS[1], ARGV[1]) == ARGV[2] then redis.call('json.set', KEYS[1], ARGV[1], ARGV[3]); return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), path, this.encode(expect), this.encode(update));
    }
    
    @Override
    public V getAndSet(final V newValue) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)newValue));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V newValue) {
        if (newValue == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('json.get', KEYS[1]); redis.call('json.del', KEYS[1]); return v", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('json.set', KEYS[1], '$', ARGV[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(newValue));
    }
    
    @Override
    public <T> T getAndSet(final JsonCodec codec, final String path, final Object newValue) {
        return this.get(this.getAndSetAsync(codec, path, newValue));
    }
    
    @Override
    public <T> RFuture<T> getAndSetAsync(final JsonCodec codec, final String path, final Object newValue) {
        if (newValue == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.EVAL_OBJECT, "local v = redis.call('json.get', KEYS[1], ARGV[1]); redis.call('json.del', KEYS[1]); return v", (List<Object>)Collections.singletonList(this.getRawName()), path);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1], ARGV[1]); redis.call('json.set', KEYS[1], ARGV[1], ARGV[2]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), path, this.encode(newValue));
    }
    
    @Override
    public V getAndSet(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        if (value == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('json.get', KEYS[1]); redis.call('json.del', KEYS[1]); return v", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('json.set', KEYS[1], '$', ARGV[1]); redis.call('pexpire', KEYS[1], ARGV[2]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public V getAndSet(final V value, final Duration duration) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)value, duration));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value, final Duration duration) {
        if (value == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('json.get', KEYS[1]); redis.call('json.del', KEYS[1]); return v", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('json.set', KEYS[1], '$', ARGV[1]); redis.call('pexpire', KEYS[1], ARGV[2]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), duration.toMillis());
    }
    
    @Override
    public V getAndExpire(final Duration duration) {
        return this.get(this.getAndExpireAsync(duration));
    }
    
    @Override
    public RFuture<V> getAndExpireAsync(final Duration duration) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('pexpire', KEYS[1], ARGV[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), duration.toMillis());
    }
    
    @Override
    public V getAndExpire(final Instant time) {
        return this.get(this.getAndExpireAsync(time));
    }
    
    @Override
    public RFuture<V> getAndExpireAsync(final Instant time) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('pexpireat', KEYS[1], ARGV[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), time.toEpochMilli());
    }
    
    @Override
    public V getAndClearExpire() {
        return this.get(this.getAndClearExpireAsync());
    }
    
    @Override
    public RFuture<V> getAndClearExpireAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('json.get', KEYS[1]); redis.call('persist', KEYS[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public void set(final V value) {
        this.get(this.setAsync(value));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value) {
        return this.setAsync("$", value);
    }
    
    @Override
    public void set(final String path, final Object value) {
        this.get(this.setAsync(path, value));
    }
    
    @Override
    public RFuture<Void> setAsync(final String path, final Object value) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.JSON_SET, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public void set(final V value, final long timeToLive, final TimeUnit timeUnit) {
        this.get(this.setAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "redis.call('json.set', KEYS[1], '$', ARGV[1]); redis.call('pexpire', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public void set(final V value, final Duration duration) {
        this.get(this.setAsync(value, duration));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final Duration duration) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "redis.call('json.set', KEYS[1], '$', ARGV[1]); redis.call('pexpire', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), duration.toMillis());
    }
    
    @Override
    public void setAndKeepTTL(final V value) {
        this.get(this.setAndKeepTTLAsync(value));
    }
    
    @Override
    public RFuture<Void> setAndKeepTTLAsync(final V value) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local ttl = redis.call('pttl', KEYS[1]);redis.call('json.set', KEYS[1], '$', ARGV[1]); if ttl > 0 thenredis.call('pexpire', KEYS[1], ttl); end;", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value));
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.JSON_DEL_BOOLEAN, this.getRawName());
    }
    
    @Override
    public long stringAppend(final String path, final Object value) {
        return this.get(this.stringAppendAsync(path, value));
    }
    
    @Override
    public RFuture<Long> stringAppendAsync(final String path, final Object value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_STRAPPEND, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public List<Long> stringAppendMulti(final String path, final Object value) {
        return this.get(this.stringAppendMultiAsync(path, value));
    }
    
    @Override
    public RFuture<List<Long>> stringAppendMultiAsync(final String path, final Object value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_STRAPPEND_LIST, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public long arrayAppend(final String path, final Object... values) {
        return this.get(this.arrayAppendAsync(path, values));
    }
    
    @Override
    public RFuture<Long> arrayAppendAsync(final String path, final Object... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 2);
        args.add(this.getRawName());
        args.add(path);
        this.encode(args, Arrays.asList(values));
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRAPPEND, args.toArray());
    }
    
    @Override
    public List<Long> arrayAppendMulti(final String path, final Object... values) {
        return this.get(this.arrayAppendMultiAsync(path, values));
    }
    
    @Override
    public RFuture<List<Long>> arrayAppendMultiAsync(final String path, final Object... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 2);
        args.add(this.getRawName());
        args.add(path);
        this.encode(args, Arrays.asList(values));
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRAPPEND_LIST, args.toArray());
    }
    
    @Override
    public long arrayIndex(final String path, final Object value) {
        return this.get(this.arrayIndexAsync(path, value));
    }
    
    @Override
    public RFuture<Long> arrayIndexAsync(final String path, final Object value) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINDEX, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public List<Long> arrayIndexMulti(final String path, final Object value) {
        return this.get(this.arrayIndexMultiAsync(path, value));
    }
    
    @Override
    public RFuture<List<Long>> arrayIndexMultiAsync(final String path, final Object value) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINDEX_LIST, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public long arrayIndex(final String path, final Object value, final long start, final long end) {
        return this.get(this.arrayIndexAsync(path, value, start, end));
    }
    
    @Override
    public RFuture<Long> arrayIndexAsync(final String path, final Object value, final long start, final long end) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINDEX, this.getRawName(), path, this.encode(value), start, end);
    }
    
    @Override
    public List<Long> arrayIndexMulti(final String path, final Object value, final long start, final long end) {
        return this.get(this.arrayIndexMultiAsync(path, value, start, end));
    }
    
    @Override
    public RFuture<List<Long>> arrayIndexMultiAsync(final String path, final Object value, final long start, final long end) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINDEX_LIST, this.getRawName(), path, this.encode(value), start, end);
    }
    
    @Override
    public long arrayInsert(final String path, final long index, final Object... values) {
        return this.get(this.arrayInsertAsync(path, index, values));
    }
    
    @Override
    public RFuture<Long> arrayInsertAsync(final String path, final long index, final Object... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 3);
        args.add(this.getRawName());
        args.add(path);
        args.add(index);
        this.encode(args, Arrays.asList(values));
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINSERT, args.toArray());
    }
    
    @Override
    public List<Long> arrayInsertMulti(final String path, final long index, final Object... values) {
        return this.get(this.arrayInsertMultiAsync(path, index, values));
    }
    
    @Override
    public RFuture<List<Long>> arrayInsertMultiAsync(final String path, final long index, final Object... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 3);
        args.add(this.getRawName());
        args.add(path);
        args.add(index);
        this.encode(args, Arrays.asList(values));
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRINSERT_LIST, args.toArray());
    }
    
    @Override
    public long arraySize(final String path) {
        return this.get(this.arraySizeAsync(path));
    }
    
    @Override
    public RFuture<Long> arraySizeAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRLEN, this.getRawName(), path);
    }
    
    @Override
    public List<Long> arraySizeMulti(final String path) {
        return this.get(this.arraySizeMultiAsync(path));
    }
    
    @Override
    public RFuture<List<Long>> arraySizeMultiAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRLEN_LIST, this.getRawName(), path);
    }
    
    @Override
    public <T> T arrayPollLast(final JsonCodec codec, final String path) {
        return this.get(this.arrayPollLastAsync(codec, path));
    }
    
    @Override
    public <T> RFuture<T> arrayPollLastAsync(final JsonCodec codec, final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP, this.getRawName(), path);
    }
    
    @Override
    public <T> List<T> arrayPollLastMulti(final JsonCodec codec, final String path) {
        return this.get(this.arrayPollLastMultiAsync(codec, path));
    }
    
    @Override
    public <T> RFuture<List<T>> arrayPollLastMultiAsync(final JsonCodec codec, final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP_LIST, this.getRawName(), path);
    }
    
    @Override
    public <T> T arrayPollFirst(final JsonCodec codec, final String path) {
        return this.get(this.arrayPollFirstAsync(codec, path));
    }
    
    @Override
    public <T> RFuture<T> arrayPollFirstAsync(final JsonCodec codec, final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP, this.getRawName(), path, 0);
    }
    
    @Override
    public <T> List<T> arrayPollFirstMulti(final JsonCodec codec, final String path) {
        return this.get(this.arrayPollFirstMultiAsync(codec, path));
    }
    
    @Override
    public <T> RFuture<List<T>> arrayPollFirstMultiAsync(final JsonCodec codec, final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP_LIST, this.getRawName(), path, 0);
    }
    
    @Override
    public <T> T arrayPop(final JsonCodec codec, final String path, final long index) {
        return this.get(this.arrayPopAsync(codec, path, index));
    }
    
    @Override
    public <T> RFuture<T> arrayPopAsync(final JsonCodec codec, final String path, final long index) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP, this.getRawName(), path, index);
    }
    
    @Override
    public <T> List<T> arrayPopMulti(final JsonCodec codec, final String path, final long index) {
        return this.get(this.arrayPopMultiAsync(codec, path, index));
    }
    
    @Override
    public <T> RFuture<List<T>> arrayPopMultiAsync(final JsonCodec codec, final String path, final long index) {
        return this.commandExecutor.writeAsync(this.getRawName(), new JsonCodecWrapper(codec), RedisCommands.JSON_ARRPOP_LIST, this.getRawName(), path, index);
    }
    
    @Override
    public long arrayTrim(final String path, final long start, final long end) {
        return this.get(this.arrayTrimAsync(path, start, end));
    }
    
    @Override
    public RFuture<Long> arrayTrimAsync(final String path, final long start, final long end) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRTRIM, this.getRawName(), path, start, end);
    }
    
    @Override
    public List<Long> arrayTrimMulti(final String path, final long start, final long end) {
        return this.get(this.arrayTrimMultiAsync(path, start, end));
    }
    
    @Override
    public RFuture<List<Long>> arrayTrimMultiAsync(final String path, final long start, final long end) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_ARRTRIM_LIST, this.getRawName(), path, start, end);
    }
    
    @Override
    public long clear() {
        return this.get(this.clearAsync());
    }
    
    @Override
    public RFuture<Long> clearAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_CLEAR, this.getRawName());
    }
    
    @Override
    public long clear(final String path) {
        return this.get(this.clearAsync(path));
    }
    
    @Override
    public RFuture<Long> clearAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_CLEAR, this.getRawName(), path);
    }
    
    @Override
    public <T extends Number> T incrementAndGet(final String path, final T delta) {
        return this.get((RFuture<T>)this.incrementAndGetAsync(path, (V)delta));
    }
    
    @Override
    public <T extends Number> RFuture<T> incrementAndGetAsync(final String path, final T delta) {
        RedisCommand command;
        if (this.getServiceManager().isResp3()) {
            command = new RedisCommand("JSON.NUMINCRBY", (MultiDecoder<R>)new ListFirstObjectDecoder(), (Convertor<R>)new LongNumberConvertor(delta.getClass()));
        }
        else {
            command = new RedisCommand("JSON.NUMINCRBY", (Convertor<R>)new NumberConvertor(delta.getClass()));
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, (RedisCommand<Object>)command, this.getRawName(), path, new BigDecimal(delta.toString()).toPlainString());
    }
    
    @Override
    public <T extends Number> List<T> incrementAndGetMulti(final String path, final T delta) {
        return this.get(this.incrementAndGetMultiAsync(path, delta));
    }
    
    @Override
    public <T extends Number> RFuture<List<T>> incrementAndGetMultiAsync(final String path, final T delta) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, new RedisCommand<Object>("JSON.NUMINCRBY", (MultiDecoder<Object>)new ObjectListReplayDecoder(), new NumberConvertor(delta.getClass())), this.getRawName(), path, new BigDecimal(delta.toString()).toPlainString());
    }
    
    @Override
    public long countKeys() {
        return this.get(this.countKeysAsync());
    }
    
    @Override
    public RFuture<Long> countKeysAsync() {
        RedisStrictCommand command = RedisCommands.JSON_OBJLEN;
        if (this.getServiceManager().isResp3()) {
            command = new RedisStrictCommand("JSON.OBJLEN", (MultiDecoder<T>)new ListFirstObjectDecoder());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, (RedisCommand<Object>)command, this.getRawName());
    }
    
    @Override
    public long countKeys(final String path) {
        return this.get(this.countKeysAsync(path));
    }
    
    @Override
    public RFuture<Long> countKeysAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_OBJLEN, this.getRawName(), path);
    }
    
    @Override
    public List<Long> countKeysMulti(final String path) {
        return this.get(this.countKeysMultiAsync(path));
    }
    
    @Override
    public RFuture<List<Long>> countKeysMultiAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_OBJLEN_LIST, this.getRawName(), path);
    }
    
    @Override
    public List<String> getKeys() {
        return this.get(this.getKeysAsync());
    }
    
    @Override
    public RFuture<List<String>> getKeysAsync() {
        RedisCommand command = RedisCommands.JSON_OBJKEYS;
        if (this.getServiceManager().isResp3()) {
            command = new RedisCommand("JSON.OBJKEYS", (MultiDecoder<R>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ListFirstObjectDecoder(), new StringListListReplayDecoder() }));
        }
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, (RedisCommand<Object>)command, this.getRawName());
    }
    
    @Override
    public List<String> getKeys(final String path) {
        return this.get(this.getKeysAsync(path));
    }
    
    @Override
    public RFuture<List<String>> getKeysAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_OBJKEYS, this.getRawName(), path);
    }
    
    @Override
    public List<List<String>> getKeysMulti(final String path) {
        return this.get(this.getKeysMultiAsync(path));
    }
    
    @Override
    public RFuture<List<List<String>>> getKeysMultiAsync(final String path) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_OBJKEYS_LIST, this.getRawName(), path);
    }
    
    @Override
    public boolean toggle(final String path) {
        return this.get(this.toggleAsync(path));
    }
    
    @Override
    public RFuture<Boolean> toggleAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_TOGGLE, this.getRawName(), path);
    }
    
    @Override
    public List<Boolean> toggleMulti(final String path) {
        return this.get(this.toggleMultiAsync(path));
    }
    
    @Override
    public RFuture<List<Boolean>> toggleMultiAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.JSON_TOGGLE_LIST, this.getRawName(), path);
    }
    
    @Override
    public JsonType getType() {
        return this.get(this.getTypeAsync());
    }
    
    @Override
    public RFuture<JsonType> getTypeAsync() {
        RedisCommand command = RedisCommands.JSON_TYPE;
        if (this.getServiceManager().isResp3()) {
            command = new RedisCommand("JSON.TYPE", (MultiDecoder<R>)new ListFirstObjectDecoder(), (Convertor<R>)new JsonTypeConvertor());
        }
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, (RedisCommand<Object>)command, this.getRawName());
    }
    
    @Override
    public JsonType getType(final String path) {
        return this.get(this.getTypeAsync(path));
    }
    
    @Override
    public RFuture<JsonType> getTypeAsync(final String path) {
        RedisCommand command = RedisCommands.JSON_TYPE;
        if (this.getServiceManager().isResp3()) {
            command = new RedisCommand("JSON.TYPE", (MultiDecoder<R>)new ListFirstObjectDecoder(), (Convertor<R>)new JsonTypeConvertor());
        }
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, (RedisCommand<Object>)command, this.getRawName(), path);
    }
    
    @Override
    public long delete(final String path) {
        return this.get(this.deleteAsync(path));
    }
    
    @Override
    public RFuture<Long> deleteAsync(final String path) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.JSON_DEL_LONG, this.getRawName(), path);
    }
    
    @Override
    public void merge(final String path, final Object value) {
        this.get(this.mergeAsync(path, value));
    }
    
    @Override
    public RFuture<Void> mergeAsync(final String path, final Object value) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.JSON_MERGE, this.getRawName(), path, this.encode(value));
    }
    
    @Override
    public V findCommon(final String name) {
        return this.get(this.findCommonAsync(name));
    }
    
    @Override
    public RFuture<V> findCommonAsync(final String name) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long findCommonLength(final String name) {
        return this.get(this.findCommonLengthAsync(name));
    }
    
    @Override
    public RFuture<Long> findCommonLengthAsync(final String name) {
        throw new UnsupportedOperationException();
    }
}
