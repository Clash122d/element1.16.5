// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;

public class ListScanResult<V> implements ScanResult<V>
{
    private final String pos;
    private final List<V> values;
    private RedisClient client;
    
    public ListScanResult(final String pos, final List<V> values) {
        this.pos = pos;
        this.values = values;
    }
    
    @Override
    public String getPos() {
        return this.pos;
    }
    
    @Override
    public List<V> getValues() {
        return this.values;
    }
    
    @Override
    public void setRedisClient(final RedisClient client) {
        this.client = client;
    }
    
    @Override
    public RedisClient getRedisClient() {
        return this.client;
    }
    
    @Override
    public String toString() {
        return "ListScanResult{pos=" + this.pos + ", values=" + this.values + ", client=" + this.client + '}';
    }
}
