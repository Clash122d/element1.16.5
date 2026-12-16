// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonAtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;

public class LongGenerator implements RIdResolver<Long>
{
    public static final LongGenerator INSTANCE;
    
    @Override
    public Long resolve(final Class<?> value, final RId id, final String idFieldName, final CommandAsyncExecutor commandAsyncExecutor) {
        if (commandAsyncExecutor instanceof CommandBatchService) {
            throw new IllegalStateException("this generator couldn't be used in batch");
        }
        return new RedissonAtomicLong(commandAsyncExecutor, this.getClass().getCanonicalName() + "{" + value.getCanonicalName() + "}:" + idFieldName).incrementAndGet();
    }
    
    static {
        INSTANCE = new LongGenerator();
    }
}
