// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.PubSubEntry;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonCountDownLatchEntry;

public class CountDownLatchPubSub extends PublishSubscribe<RedissonCountDownLatchEntry>
{
    public static final Long ZERO_COUNT_MESSAGE;
    public static final Long NEW_COUNT_MESSAGE;
    
    public CountDownLatchPubSub(final PublishSubscribeService service) {
        super(service);
    }
    
    @Override
    protected RedissonCountDownLatchEntry createEntry(final CompletableFuture<RedissonCountDownLatchEntry> newPromise) {
        return new RedissonCountDownLatchEntry(newPromise);
    }
    
    @Override
    protected void onMessage(final RedissonCountDownLatchEntry value, final Long message) {
        if (message.equals(CountDownLatchPubSub.ZERO_COUNT_MESSAGE)) {
            for (Runnable runnableToExecute = value.getListeners().poll(); runnableToExecute != null; runnableToExecute = value.getListeners().poll()) {
                runnableToExecute.run();
            }
            value.getLatch().open();
        }
        if (message.equals(CountDownLatchPubSub.NEW_COUNT_MESSAGE)) {
            value.getLatch().close();
        }
    }
    
    static {
        ZERO_COUNT_MESSAGE = 0L;
        NEW_COUNT_MESSAGE = 1L;
    }
}
