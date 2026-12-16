// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public interface CommandRxExecutor extends CommandAsyncExecutor
{
     <R> Flowable<R> flowable(final Callable<RFuture<R>> p0);
    
    CommandRxExecutor copy(final ObjectParams p0);
    
    default CommandRxExecutor create(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder) {
        return new CommandRxService(connectionManager, objectBuilder);
    }
}
