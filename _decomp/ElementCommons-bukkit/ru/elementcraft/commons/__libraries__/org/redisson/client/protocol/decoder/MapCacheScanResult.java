// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Map;
import java.util.List;

public class MapCacheScanResult<K, V> extends MapScanResult<K, V>
{
    private final List<K> idleKeys;
    
    public MapCacheScanResult(final String pos, final Map<K, V> values, final List<K> idleKeys) {
        super(pos, values);
        this.idleKeys = idleKeys;
    }
    
    public List<K> getIdleKeys() {
        return this.idleKeys;
    }
}
