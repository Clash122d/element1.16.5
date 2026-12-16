// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.List;

public interface SlotCallback<T, R>
{
    default RedisCommand<T> createCommand(final List<Object> params) {
        return null;
    }
    
    default Object[] createKeys(final MasterSlaveEntry entry, final List<Object> params) {
        return params.toArray();
    }
    
    default Object[] createParams(final List<Object> params) {
        return params.toArray();
    }
    
    R onResult(final Collection<T> p0);
}
