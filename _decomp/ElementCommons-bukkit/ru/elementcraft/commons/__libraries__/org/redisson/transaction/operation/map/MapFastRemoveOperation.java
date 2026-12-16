// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class MapFastRemoveOperation extends MapOperation
{
    public MapFastRemoveOperation() {
    }
    
    public MapFastRemoveOperation(final RMap<?, ?> map, final Object key, final String transactionId, final long threadId) {
        super(map, key, null, transactionId, threadId);
    }
    
    public void commit(final RMap<Object, Object> map) {
        map.fastRemoveAsync(this.key);
    }
}
