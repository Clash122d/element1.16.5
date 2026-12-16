// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

public abstract class JedisMonitor
{
    protected Connection client;
    
    public void proceed(final Connection client) {
        (this.client = client).setTimeoutInfinite();
        do {
            final String command = client.getBulkReply();
            this.onCommand(command);
        } while (client.isConnected());
    }
    
    public abstract void onCommand(final String p0);
}
