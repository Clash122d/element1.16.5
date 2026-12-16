// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

class RedissonMultimapCache<K>
{
    private final CommandAsyncExecutor commandExecutor;
    private final RedissonObject object;
    private final String timeoutSetName;
    private final String prefix;
    private final EvictionScheduler evictionScheduler;
    
    RedissonMultimapCache(final CommandAsyncExecutor commandExecutor, final EvictionScheduler evictionScheduler, final RObject object, final String timeoutSetName, final String prefix) {
        this.commandExecutor = commandExecutor;
        this.object = (RedissonObject)object;
        this.timeoutSetName = timeoutSetName;
        this.prefix = prefix;
        this.evictionScheduler = evictionScheduler;
        if (evictionScheduler != null) {
            evictionScheduler.scheduleCleanMultimap(((RedissonObject)object).getRawName(), timeoutSetName);
        }
    }
    
    public RFuture<Boolean> expireKeyAsync(final K key, final long timeToLive, final TimeUnit timeUnit) {
        final long ttlTimeout = System.currentTimeMillis() + timeUnit.toMillis(timeToLive);
        return this.commandExecutor.evalWriteAsync(this.object.getRawName(), this.object.getCodec(), RedisCommands.EVAL_BOOLEAN, "if redis.call('hexists', KEYS[1], ARGV[2]) == 1 then if tonumber(ARGV[1]) > 0 then redis.call('zadd', KEYS[2], ARGV[1], ARGV[2]); else redis.call('zrem', KEYS[2], ARGV[2]); end; return 1; else return 0; end", Arrays.asList(this.object.getRawName(), this.timeoutSetName), ttlTimeout, this.object.encodeMapKey(key));
    }
    
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.object.getRawName(), this.timeoutSetName);
        return this.object.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.object.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN_AMOUNT, "local entries = redis.call('hgetall', KEYS[1]); local keys = {KEYS[1], KEYS[2]}; for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[1] .. v; table.insert(keys, name); end;end; local n = 0 for i=1, #keys,5000 do n = n + redis.call('del', unpack(keys, i, math.min(i+4999, table.getn(keys)))) end; return n;", Arrays.asList(this.object.getRawName(), this.timeoutSetName), this.prefix);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param) {
        return this.commandExecutor.evalWriteAsync(this.object.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('zadd', KEYS[2], 92233720368547758, 'redisson__expiretag'); local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[2] .. v; if ARGV[3] ~= '' then redis.call('pexpire', name, ARGV[1], ARGV[3]); else redis.call('pexpire', name, ARGV[1]); end; end;end; if ARGV[3] ~= '' then redis.call('pexpire', KEYS[2], ARGV[1], ARGV[3]); return redis.call('pexpire', KEYS[1], ARGV[1], ARGV[3]); end; redis.call('pexpire', KEYS[2], ARGV[1]); return redis.call('pexpire', KEYS[1], ARGV[1]); ", Arrays.asList(this.object.getRawName(), this.timeoutSetName), timeUnit.toMillis(timeToLive), this.prefix, param);
    }
    
    public RFuture<Boolean> expireAtAsync(final long timestamp, final String param) {
        return this.commandExecutor.evalWriteAsync(this.object.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('zadd', KEYS[2], 92233720368547758, 'redisson__expiretag');local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[2] .. v; if ARGV[3] ~= '' then redis.call('pexpireat', name, ARGV[1], ARGV[3]); else redis.call('pexpireat', name, ARGV[1]); end; end;end; if ARGV[3] ~= '' then redis.call('pexpireat', KEYS[2], ARGV[1], ARGV[3]); return redis.call('pexpireat', KEYS[1], ARGV[1], ARGV[3]); end; redis.call('pexpireat', KEYS[2], ARGV[1]); return redis.call('pexpireat', KEYS[1], ARGV[1]); ", Arrays.asList(this.object.getRawName(), this.timeoutSetName), timestamp, this.prefix, param);
    }
    
    public RFuture<Boolean> clearExpireAsync() {
        return this.commandExecutor.evalWriteAsync(this.object.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('zrem', KEYS[2], 'redisson__expiretag'); local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[1] .. v; redis.call('persist', name); end;end; redis.call('persist', KEYS[2]); return redis.call('persist', KEYS[1]); ", Arrays.asList(this.object.getRawName(), this.timeoutSetName), this.prefix);
    }
    
    public void destroy() {
        if (this.evictionScheduler != null) {
            this.evictionScheduler.remove(this.object.getRawName());
        }
        this.object.removeListeners();
    }
}
