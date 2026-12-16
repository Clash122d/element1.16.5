// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.PubSubEntry;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLockEntry;

public class SemaphorePubSub extends PublishSubscribe<RedissonLockEntry>
{
    public SemaphorePubSub(final PublishSubscribeService service) {
        super(service);
    }
    
    @Override
    protected RedissonLockEntry createEntry(final CompletableFuture<RedissonLockEntry> newPromise) {
        return new RedissonLockEntry(newPromise);
    }
    
    @Override
    protected void onMessage(final RedissonLockEntry value, final Long message) {
        value.tryRunListener();
        value.getLatch().release(Math.min(value.acquired(), message.intValue()));
    }
}
