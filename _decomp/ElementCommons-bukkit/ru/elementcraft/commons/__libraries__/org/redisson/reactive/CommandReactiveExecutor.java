// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public interface CommandReactiveExecutor extends CommandAsyncExecutor
{
     <R> Mono<R> reactive(final Callable<RFuture<R>> p0);
    
    CommandReactiveExecutor copy(final ObjectParams p0);
    
    default CommandReactiveExecutor create(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder) {
        return new CommandReactiveService(connectionManager, objectBuilder);
    }
}
