// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class FastMultilockTask extends LockTask
{
    public FastMultilockTask(final long internalLockLeaseTime, final CommandAsyncExecutor executor) {
        super(internalLockLeaseTime, executor, 1);
    }
    
    @Override
    CompletionStage<Void> renew(final Iterator<String> iter, final int chunkSize) {
        if (!iter.hasNext()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final Map<String, Long> name2lockName = new HashMap<String, Long>();
        final List<Object> args = new ArrayList<Object>();
        args.add(this.internalLockLeaseTime);
        args.add(System.currentTimeMillis());
        final List<String> keys = new ArrayList<String>(chunkSize);
        while (iter.hasNext()) {
            final String key = iter.next();
            final FastMultilockEntry entry = this.name2entry.get(key);
            if (entry == null) {
                continue;
            }
            final Long threadId = entry.getFirstThreadId();
            if (threadId == null) {
                continue;
            }
            keys.add(key);
            args.add(entry.getLockName(threadId));
            args.addAll(entry.getFields());
            name2lockName.put(key, threadId);
            if (keys.size() == chunkSize) {
                break;
            }
        }
        if (keys.isEmpty()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final String firstName = keys.get(0);
        final CompletionStage<Boolean> f = this.executor.syncedEval(firstName, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local leaseTime = tonumber(ARGV[1]);local currentTime = tonumber(ARGV[2]);local currentThread = ARGV[3];if (redis.call('exists',KEYS[1]) > 0) then   local newExpireTime = leaseTime + currentTime;   for i=4, #ARGV, 1 do        local lockThread = redis.call('hget', KEYS[1], ARGV[i]);       if(lockThread ~= false and lockThread == currentThread) then            local expireFieldName = ARGV[i]..':'..lockThread..':expire_time';           local expireTime = redis.call('hget', KEYS[1], expireFieldName);           if(tonumber(expireTime) < newExpireTime) then                redis.call('hset', KEYS[1],expireFieldName, newExpireTime);           end;       else           return 0;       end;   end;    local expireTime = redis.call('pttl',KEYS[1]);   if(tonumber(expireTime) < tonumber(leaseTime)) then        redis.call('pexpire',KEYS[1], leaseTime);   end;   return 1;end;return 0;", (List<Object>)Collections.singletonList(firstName), args.toArray());
        return f.thenCompose(exists -> {
            if (!exists) {
                this.cancelExpirationRenewal(firstName, name2lockName.get(firstName));
            }
            return this.renew(iter, chunkSize);
        });
    }
    
    public void add(final String rawName, final String lockName, final long threadId, final Collection<String> fields) {
        final FastMultilockEntry entry = new FastMultilockEntry(fields);
        entry.addThreadId(threadId, lockName);
        this.add(rawName, lockName, threadId, entry);
    }
}
