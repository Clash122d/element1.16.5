// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.redis;

import me.yic.xconomy.XConomy;
import me.yic.xconomy.data.ProcessSyncData;
import me.yic.xc_libs.redis.jedis.BinaryJedisPubSub;

public class RedisSubscriber extends BinaryJedisPubSub
{
    @Override
    public void onMessage(final byte[] channel, final byte[] message) {
        ProcessSyncData.process(message);
    }
    
    @Override
    public void onSubscribe(final byte[] channel, final int subscribedChannels) {
        XConomy.getInstance().logger("\u8ba2\u9605Redis\u9891\u9053\u6210\u529f, channel ", 0, new String(channel));
    }
    
    @Override
    public void onUnsubscribe(final byte[] channel, final int subscribedChannels) {
        XConomy.getInstance().logger("\u53d6\u6d88\u8ba2\u9605Redis\u9891\u9053", 0, null);
    }
    
    public void close() {
        this.unsubscribe();
    }
}
