// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.redis;

import me.yic.xc_libs.redis.jedis.Jedis;
import me.yic.xc_libs.redis.jedis.BinaryJedisPubSub;
import me.yic.xconomy.utils.RedisConnection;
import me.yic.xconomy.XConomy;

public class RedisThread extends Thread
{
    public RedisThread() {
        super("XConomyRedisSub");
    }
    
    @Override
    public void run() {
        XConomy.getInstance().logger("Redis\u76d1\u542c\u7ebf\u7a0b\u521b\u5efa\u4e2d", 0, null);
        try (final Jedis jedis = RedisConnection.getResource()) {
            jedis.subscribe(RedisConnection.subscriber, new byte[][] { RedisConnection.channelname });
        }
        catch (final Exception e) {
            XConomy.getInstance().logger(null, 1, "Error during creation");
            e.printStackTrace();
        }
    }
}
