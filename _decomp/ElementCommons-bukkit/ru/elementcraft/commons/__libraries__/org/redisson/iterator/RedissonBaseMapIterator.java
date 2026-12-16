// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import java.util.AbstractMap;
import java.util.Map;

public abstract class RedissonBaseMapIterator<V> extends BaseIterator<V, Map.Entry<Object, Object>>
{
    @Override
    protected V getValue(final Map.Entry<Object, Object> entry) {
        return (V)new AbstractMap.SimpleEntry(entry.getKey(), entry.getValue()) {
            @Override
            public Object setValue(final Object value) {
                return RedissonBaseMapIterator.this.put(entry, value);
            }
        };
    }
    
    protected abstract Object put(final Map.Entry<Object, Object> p0, final Object p1);
}
