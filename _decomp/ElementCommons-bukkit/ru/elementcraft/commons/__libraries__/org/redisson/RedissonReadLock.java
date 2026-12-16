// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.locks.Condition;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.LockPubSub;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;

public class RedissonReadLock extends RedissonLock implements RLock
{
    protected RedissonReadLock(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    @Override
    String getChannelName() {
        return RedissonObject.prefixName("redisson_rwlock", this.getRawName());
    }
    
    String getWriteLockName(final long threadId) {
        return super.getLockName(threadId) + ":write";
    }
    
    String getReadWriteTimeoutNamePrefix(final long threadId) {
        return RedissonObject.suffixName(this.getRawName(), this.getLockName(threadId)) + ":rwlock_timeout";
    }
    
    @Override
     <T> RFuture<T> tryLockInnerAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId, final RedisStrictCommand<T> command) {
        return this.commandExecutor.syncedEvalNoRetry(this.getRawName(), LongCodec.INSTANCE, command, "local mode = redis.call('hget', KEYS[1], 'mode'); if (mode == false) then redis.call('hset', KEYS[1], 'mode', 'read'); redis.call('hset', KEYS[1], ARGV[2], 1); redis.call('set', KEYS[2] .. ':1', 1); redis.call('pexpire', KEYS[2] .. ':1', ARGV[1]); redis.call('pexpire', KEYS[1], ARGV[1]); return nil; end; if (mode == 'read') or (mode == 'write' and redis.call('hexists', KEYS[1], ARGV[3]) == 1) then local ind = redis.call('hincrby', KEYS[1], ARGV[2], 1); local key = KEYS[2] .. ':' .. ind;redis.call('set', key, 1); redis.call('pexpire', key, ARGV[1]); local remainTime = redis.call('pttl', KEYS[1]); redis.call('pexpire', KEYS[1], math.max(remainTime, ARGV[1])); return nil; end;return redis.call('pttl', KEYS[1]);", Arrays.asList(this.getRawName(), this.getReadWriteTimeoutNamePrefix(threadId)), unit.toMillis(leaseTime), this.getLockName(threadId), this.getWriteLockName(threadId));
    }
    
    @Override
    protected RFuture<Boolean> unlockInnerAsync(final long threadId, final String requestId, final int timeout) {
        final String timeoutPrefix = this.getReadWriteTimeoutNamePrefix(threadId);
        final String keyPrefix = this.getKeyPrefix(threadId, timeoutPrefix);
        return this.evalWriteSyncedNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local val = redis.call('get', KEYS[5]); if val ~= false then return tonumber(val);end; local mode = redis.call('hget', KEYS[1], 'mode'); if (mode == false) then redis.call(ARGV[3], KEYS[2], ARGV[1]); redis.call('set', KEYS[5], 1, 'px', ARGV[4]); return nil; end; local lockExists = redis.call('hexists', KEYS[1], ARGV[2]); if (lockExists == 0) then return nil;end; local counter = redis.call('hincrby', KEYS[1], ARGV[2], -1); if (counter == 0) then redis.call('hdel', KEYS[1], ARGV[2]); end;redis.call('del', KEYS[3] .. ':' .. (counter+1)); if (redis.call('hlen', KEYS[1]) > 1) then local maxRemainTime = -3; local keys = redis.call('hkeys', KEYS[1]); for n, key in ipairs(keys) do counter = tonumber(redis.call('hget', KEYS[1], key)); if type(counter) == 'number' then for i=counter, 1, -1 do local remainTime = redis.call('pttl', KEYS[4] .. ':' .. key .. ':rwlock_timeout:' .. i); maxRemainTime = math.max(remainTime, maxRemainTime);end; end; end; if maxRemainTime > 0 then redis.call('pexpire', KEYS[1], maxRemainTime); redis.call('set', KEYS[5], 0, 'px', ARGV[4]); return 0; end;if mode == 'write' then redis.call('set', KEYS[5], 0, 'px', ARGV[4]); return 0;end; end; redis.call('del', KEYS[1]); redis.call(ARGV[3], KEYS[2], ARGV[1]); redis.call('set', KEYS[5], 1, 'px', ARGV[4]); return 1; ", Arrays.asList(this.getRawName(), this.getChannelName(), timeoutPrefix, keyPrefix, this.getUnlockLatchName(requestId)), LockPubSub.UNLOCK_MESSAGE, this.getLockName(threadId), this.getSubscribeService().getPublishCommand(), timeout);
    }
    
    protected String getKeyPrefix(final long threadId, final String timeoutPrefix) {
        return timeoutPrefix.split(":" + this.getLockName(threadId))[0];
    }
    
    @Override
    protected void scheduleExpirationRenewal(final long threadId) {
        final String timeoutPrefix = this.getReadWriteTimeoutNamePrefix(threadId);
        final String keyPrefix = this.getKeyPrefix(threadId, timeoutPrefix);
        this.renewalScheduler.renewReadLock(this.getRawName(), threadId, this.getLockName(threadId), keyPrefix);
    }
    
    @Override
    protected void cancelExpirationRenewal(final Long threadId, final Boolean unlockResult) {
        super.cancelExpirationRenewal(threadId, unlockResult);
        this.renewalScheduler.cancelReadLockRenewal(this.getRawName(), threadId);
    }
    
    @Override
    public Condition newCondition() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> forceUnlockAsync() {
        this.cancelExpirationRenewal(null, null);
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if (redis.call('hget', KEYS[1], 'mode') == 'read') then redis.call('del', KEYS[1]); redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1; end; return 0; ", Arrays.asList(this.getRawName(), this.getChannelName()), LockPubSub.UNLOCK_MESSAGE, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public boolean isLocked() {
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local mode = redis.call('hget', KEYS[1], 'mode'); if (mode == 'read') or (mode == 'write' and redis.call('hlen', KEYS[1]) > 2) then return 1; end; return 0; ", Arrays.asList(this.getRawName()), new Object[0]);
        return this.get(future);
    }
}
