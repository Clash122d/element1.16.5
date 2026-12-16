// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class MapRemoveOperation extends MapOperation
{
    public MapRemoveOperation() {
    }
    
    public MapRemoveOperation(final RMap<?, ?> map, final Object key, final String transactionId, final long threadId) {
        super(map, key, null, transactionId, threadId);
    }
    
    public MapRemoveOperation(final RMap<?, ?> map, final Object key, final Object value, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
    }
    
    public void commit(final RMap<Object, Object> map) {
        if (this.value != null) {
            map.removeAsync(this.key, this.value);
        }
        else {
            map.removeAsync(this.key);
        }
    }
}
