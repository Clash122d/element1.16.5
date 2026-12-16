// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ContainsDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class ReadLockTask extends LockTask
{
    public ReadLockTask(final long internalLockLeaseTime, final CommandAsyncExecutor executor, final int chunkSize) {
        super(internalLockLeaseTime, executor, chunkSize);
    }
    
    @Override
    CompletionStage<Void> renew(final Iterator<String> iter, final int chunkSize) {
        if (!iter.hasNext()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final Map<String, Long> name2lockName = new HashMap<String, Long>();
        final List<Object> args = new ArrayList<Object>();
        args.add(this.internalLockLeaseTime);
        final List<Object> keys = new ArrayList<Object>(chunkSize);
        final List<Object> keysArgs = new ArrayList<Object>(chunkSize);
        while (iter.hasNext()) {
            final String key = iter.next();
            final ReadLockEntry entry = this.name2entry.get(key);
            if (entry == null) {
                continue;
            }
            final Long threadId = entry.getFirstThreadId();
            if (threadId == null) {
                continue;
            }
            keys.add(key);
            keysArgs.add(key);
            keysArgs.add(entry.getKeyPrefix(threadId));
            args.add(entry.getLockName(threadId));
            name2lockName.put(key, threadId);
            if (keys.size() == chunkSize) {
                break;
            }
        }
        if (keys.isEmpty()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final String firstName = keys.get(0).toString();
        final CompletionStage<List<Object>> f = (CompletionStage<List<Object>>)this.executor.syncedEval(firstName, LongCodec.INSTANCE, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ContainsDecoder(keys)), "local result = {} local j = 1 for i = 1, #KEYS, 2 do j = j + 1; local counter = redis.call('hget', KEYS[i], ARGV[j]); if (counter ~= false) then redis.call('pexpire', KEYS[i], ARGV[1]); if (redis.call('hlen', KEYS[i]) > 1) then local keys = redis.call('hkeys', KEYS[i]); for n, key in ipairs(keys) do counter = tonumber(redis.call('hget', KEYS[i], key)); if type(counter) == 'number' then for i=counter, 1, -1 do redis.call('pexpire', KEYS[i+1] .. ':' .. key .. ':rwlock_timeout:' .. i, ARGV[1]); end; end; end; end; table.insert(result, 1); else table.insert(result, 0); end; end; return result;", keysArgs, args.toArray());
        return f.thenCompose(existingNames -> {
            keys.removeAll(existingNames);
            keys.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Object k = iterator.next();
                final String key2 = k.toString();
                this.cancelExpirationRenewal(key2, name2lockName.get(key2));
            }
            return this.renew(iter, chunkSize);
        });
    }
    
    public void add(final String rawName, final String lockName, final long threadId, final String keyPrefix) {
        this.addSlotName(rawName);
        final ReadLockEntry entry = new ReadLockEntry();
        entry.addThreadId(threadId, lockName, keyPrefix);
        final ReadLockEntry oldEntry = this.name2entry.putIfAbsent(rawName, entry);
        if (oldEntry != null) {
            oldEntry.addThreadId(threadId, lockName, keyPrefix);
        }
        else if (this.tryRun()) {
            this.schedule();
        }
    }
}
