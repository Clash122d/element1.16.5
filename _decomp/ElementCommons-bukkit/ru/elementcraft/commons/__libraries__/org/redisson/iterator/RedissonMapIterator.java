// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;

public class RedissonMapIterator<M> extends RedissonBaseMapIterator<M>
{
    private final RedissonMap map;
    private final String pattern;
    private final int count;
    
    public RedissonMapIterator(final RedissonMap map, final String pattern, final int count) {
        this.map = map;
        this.pattern = pattern;
        this.count = count;
    }
    
    @Override
    protected Object put(final Map.Entry<Object, Object> entry, final Object value) {
        return this.map.put(entry.getKey(), value);
    }
    
    @Override
    protected ScanResult<Map.Entry<Object, Object>> iterator(final RedisClient client, final String nextIterPos) {
        return this.map.scanIterator(this.map.getRawName(), client, nextIterPos, this.pattern, this.count);
    }
    
    @Override
    protected void remove(final Map.Entry<Object, Object> value) {
        this.map.fastRemove(value.getKey());
    }
}
