// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.HostAndPort;
import java.util.List;

public class Slowlog
{
    private final long id;
    private final long timeStamp;
    private final long executionTime;
    private final List<String> args;
    private HostAndPort clientIpPort;
    private String clientName;
    private static final String COMMA = ",";
    
    private Slowlog(final List<Object> properties) {
        this.id = properties.get(0);
        this.timeStamp = properties.get(1);
        this.executionTime = properties.get(2);
        final List<byte[]> bargs = properties.get(3);
        this.args = new ArrayList<String>(bargs.size());
        for (final byte[] barg : bargs) {
            this.args.add(SafeEncoder.encode(barg));
        }
        if (properties.size() == 4) {
            return;
        }
        this.clientIpPort = HostAndPort.from(SafeEncoder.encode(properties.get(4)));
        this.clientName = SafeEncoder.encode(properties.get(5));
    }
    
    public static List<Slowlog> from(final List<Object> nestedMultiBulkReply) {
        final List<Slowlog> logs = new ArrayList<Slowlog>(nestedMultiBulkReply.size());
        for (final Object obj : nestedMultiBulkReply) {
            final List<Object> properties = (List<Object>)obj;
            logs.add(new Slowlog(properties));
        }
        return logs;
    }
    
    public long getId() {
        return this.id;
    }
    
    public long getTimeStamp() {
        return this.timeStamp;
    }
    
    public long getExecutionTime() {
        return this.executionTime;
    }
    
    public List<String> getArgs() {
        return this.args;
    }
    
    public HostAndPort getClientIpPort() {
        return this.clientIpPort;
    }
    
    public String getClientName() {
        return this.clientName;
    }
    
    @Override
    public String toString() {
        return this.id + "," + this.timeStamp + "," + this.executionTime + "," + this.args;
    }
}
