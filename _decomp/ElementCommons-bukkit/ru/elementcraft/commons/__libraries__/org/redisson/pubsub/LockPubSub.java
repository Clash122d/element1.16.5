// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.PubSubEntry;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLockEntry;

public class LockPubSub extends PublishSubscribe<RedissonLockEntry>
{
    public static final Long UNLOCK_MESSAGE;
    public static final Long READ_UNLOCK_MESSAGE;
    
    public LockPubSub(final PublishSubscribeService service) {
        super(service);
    }
    
    @Override
    protected RedissonLockEntry createEntry(final CompletableFuture<RedissonLockEntry> newPromise) {
        return new RedissonLockEntry(newPromise);
    }
    
    @Override
    protected void onMessage(final RedissonLockEntry value, final Long message) {
        if (message.equals(LockPubSub.UNLOCK_MESSAGE)) {
            value.tryRunListener();
            value.getLatch().release();
        }
        else if (message.equals(LockPubSub.READ_UNLOCK_MESSAGE)) {
            value.tryRunAllListeners();
            value.getLatch().release(value.getLatch().getQueueLength());
        }
    }
    
    static {
        UNLOCK_MESSAGE = 0L;
        READ_UNLOCK_MESSAGE = 1L;
    }
}
