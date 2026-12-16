// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;

public class UUIDGenerator implements RIdResolver<String>
{
    public static final UUIDGenerator INSTANCE;
    
    @Override
    public String resolve(final Class<?> value, final RId id, final String idFieldName, final CommandAsyncExecutor commandAsyncExecutor) {
        return UUID.randomUUID().toString();
    }
    
    static {
        INSTANCE = new UUIDGenerator();
    }
}
