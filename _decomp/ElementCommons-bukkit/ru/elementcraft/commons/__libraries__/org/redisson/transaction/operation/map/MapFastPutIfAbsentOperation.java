// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class MapFastPutIfAbsentOperation extends MapOperation
{
    public MapFastPutIfAbsentOperation() {
    }
    
    public MapFastPutIfAbsentOperation(final RMap<?, ?> map, final Object key, final Object value, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
    }
    
    public void commit(final RMap<Object, Object> map) {
        map.fastPutIfAbsentAsync(this.key, this.value);
    }
}
