// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;

public class MapCacheKeyScanResult<K> implements ScanResult<K>
{
    private final List<K> idleKeys;
    private final String pos;
    private final List<K> keys;
    private RedisClient client;
    
    public MapCacheKeyScanResult(final String pos, final List<K> keys, final List<K> idleKeys) {
        this.pos = pos;
        this.keys = keys;
        this.idleKeys = idleKeys;
    }
    
    @Override
    public Collection<K> getValues() {
        return this.keys;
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
    
    public List<K> getIdleKeys() {
        return this.idleKeys;
    }
}
