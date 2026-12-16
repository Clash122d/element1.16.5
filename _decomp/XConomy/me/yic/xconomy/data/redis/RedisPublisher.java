// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.redis;

import me.yic.xc_libs.redis.jedis.Jedis;
import me.yic.xconomy.utils.RedisConnection;

public class RedisPublisher
{
    public static void publishmessage(final byte[] data) {
        final Jedis jedis = RedisConnection.getResource();
        jedis.publish(RedisConnection.channelname, data);
        RedisConnection.returnResource(jedis);
    }
}
