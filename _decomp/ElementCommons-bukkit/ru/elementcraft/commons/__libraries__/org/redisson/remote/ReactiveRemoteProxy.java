// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.CommandReactiveExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class ReactiveRemoteProxy extends AsyncRemoteProxy
{
    public ReactiveRemoteProxy(final CommandAsyncExecutor commandExecutor, final String name, final String responseQueueName, final Codec codec, final String executorId, final String cancelRequestMapName, final BaseRemoteService remoteService) {
        super(convert(commandExecutor), name, responseQueueName, codec, executorId, cancelRequestMapName, remoteService);
    }
    
    private static CommandAsyncExecutor convert(final CommandAsyncExecutor commandExecutor) {
        if (commandExecutor instanceof CommandReactiveExecutor) {
            return commandExecutor;
        }
        return CommandReactiveExecutor.create(commandExecutor.getConnectionManager(), commandExecutor.getObjectBuilder());
    }
    
    @Override
    protected List<Class<?>> permittedClasses() {
        return (List<Class<?>>)Arrays.asList(Mono.class);
    }
    
    @Override
    protected Object convertResult(final RemotePromise<Object> result, final Class<?> returnType) {
        return ((CommandReactiveExecutor)this.commandExecutor).reactive(() -> new CompletableFutureWrapper(result));
    }
}
