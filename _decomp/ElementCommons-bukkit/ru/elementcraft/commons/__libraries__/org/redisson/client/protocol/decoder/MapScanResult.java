// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;

public class MapScanResult<K, V> implements ScanResult<Map.Entry<K, V>>
{
    private final String pos;
    private final Map<K, V> values;
    private RedisClient client;
    
    public MapScanResult(final String pos, final Map<K, V> values) {
        this.pos = pos;
        this.values = values;
    }
    
    @Override
    public Collection<Map.Entry<K, V>> getValues() {
        return this.values.entrySet();
    }
    
    public Map<K, V> getMap() {
        return this.values;
    }
    
    @Override
    public String getPos() {
        return this.pos;
    }
    
    @Override
    public void setRedisClient(final RedisClient client) {
        this.client = client;
    }
    
    @Override
    public RedisClient getRedisClient() {
        return this.client;
    }
}
