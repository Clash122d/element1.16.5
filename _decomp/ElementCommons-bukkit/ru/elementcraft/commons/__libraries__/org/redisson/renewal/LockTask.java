// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import io.netty.util.Timeout;
import java.util.Map;
import java.util.List;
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

public class LockTask extends RenewalTask
{
    public LockTask(final long internalLockLeaseTime, final CommandAsyncExecutor executor, final int chunkSize) {
        super(internalLockLeaseTime, executor, chunkSize);
    }
    
    @Override
    CompletionStage<Void> renew(final Iterator<String> iter, final int chunkSize) {
        if (!iter.hasNext()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final Map<String, Long> name2threadId = new HashMap<String, Long>(chunkSize);
        final List<Object> args = new ArrayList<Object>(chunkSize + 1);
        args.add(this.internalLockLeaseTime);
        final List<String> keys = new ArrayList<String>(chunkSize);
        while (iter.hasNext()) {
            final String key = iter.next();
            final LockEntry entry = this.name2entry.get(key);
            if (entry == null) {
                continue;
            }
            final Long threadId = entry.getFirstThreadId();
            if (threadId == null) {
                continue;
            }
            keys.add(key);
            args.add(entry.getLockName(threadId));
            name2threadId.put(key, threadId);
            if (keys.size() == chunkSize) {
                break;
            }
        }
        final String firstName = keys.get(0);
        final CompletionStage<List<String>> f = (CompletionStage<List<String>>)this.executor.syncedEval(firstName, LongCodec.INSTANCE, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ContainsDecoder((Collection<Object>)keys)), "local result = {} for i = 1, #KEYS, 1 do if (redis.call('hexists', KEYS[i], ARGV[i + 1]) == 1) then redis.call('pexpire', KEYS[i], ARGV[1]); table.insert(result, 1); else table.insert(result, 0); end; end; return result;", new ArrayList<Object>(keys), args.toArray());
        return f.thenCompose(existingNames -> {
            keys.removeAll(existingNames);
            keys.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String key2 = iterator.next();
                this.cancelExpirationRenewal(key2, name2threadId.get(key2));
            }
            return this.renew(iter, chunkSize);
        });
    }
    
    public void add(final String rawName, final String lockName, final long threadId) {
        final LockEntry entry = new LockEntry();
        entry.addThreadId(threadId, lockName);
        this.add(rawName, lockName, threadId, entry);
    }
}
