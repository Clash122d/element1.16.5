// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;

public class MapReplaceOperation extends MapOperation
{
    public MapReplaceOperation() {
    }
    
    public MapReplaceOperation(final RMap<?, ?> map, final Object key, final Object value, final Object oldValue, final String transactionId, final long threadId) {
        super(map, key, value, oldValue, transactionId, threadId);
    }
    
    public MapReplaceOperation(final RMap<?, ?> map, final Object key, final Object value, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
    }
    
    public void commit(final RMap<Object, Object> map) {
        if (this.oldValue != null) {
            map.replaceAsync(this.key, this.oldValue, this.value);
        }
        else {
            map.replaceAsync(this.key, this.value);
        }
    }
}
