// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;

public class RedissonMapKeyIterator<M> extends BaseIterator<M, M>
{
    private final RedissonMap map;
    private final String pattern;
    private final int count;
    
    public RedissonMapKeyIterator(final RedissonMap map, final String pattern, final int count) {
        this.map = map;
        this.pattern = pattern;
        this.count = count;
    }
    
    @Override
    protected ScanResult<M> iterator(final RedisClient client, final String nextIterPos) {
        return this.map.scanKeyIterator(this.map.getRawName(), client, nextIterPos, this.pattern, this.count);
    }
    
    @Override
    protected M getValue(final Object entry) {
        return (M)entry;
    }
    
    @Override
    protected void remove(final Object value) {
        this.map.fastRemove(value);
    }
}
