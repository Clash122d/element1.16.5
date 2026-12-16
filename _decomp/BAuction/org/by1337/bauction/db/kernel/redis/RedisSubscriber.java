// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel.redis;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import redis.clients.jedis.BinaryJedisPubSub;

public abstract class RedisSubscriber extends BinaryJedisPubSub
{
    private static final Logger LOGGER;
    
    public abstract void onMessage(final byte[] channel, final byte[] message);
    
    public void onSubscribe(final byte[] channel, final int subscribedChannels) {
        RedisSubscriber.LOGGER.info("subscribedChannels: {}", (Object)subscribedChannels);
    }
    
    public void onUnsubscribe(final byte[] channel, final int subscribedChannels) {
        RedisSubscriber.LOGGER.info("unsubscribedChannels: {}", (Object)subscribedChannels);
    }
    
    public void close() {
        this.unsubscribe();
    }
    
    static {
        LOGGER = LoggerFactory.getLogger("BAuction#RedisSubscriber");
    }
}
