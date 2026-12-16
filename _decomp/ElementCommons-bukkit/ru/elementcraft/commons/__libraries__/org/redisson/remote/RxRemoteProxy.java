// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.CommandRxExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class RxRemoteProxy extends AsyncRemoteProxy
{
    public RxRemoteProxy(final CommandAsyncExecutor commandExecutor, final String name, final String responseQueueName, final Codec codec, final String executorId, final String cancelRequestMapName, final BaseRemoteService remoteService) {
        super(convert(commandExecutor), name, responseQueueName, codec, executorId, cancelRequestMapName, remoteService);
    }
    
    private static CommandAsyncExecutor convert(final CommandAsyncExecutor commandExecutor) {
        if (commandExecutor instanceof CommandRxExecutor) {
            return commandExecutor;
        }
        return CommandRxExecutor.create(commandExecutor.getConnectionManager(), commandExecutor.getObjectBuilder());
    }
    
    @Override
    protected List<Class<?>> permittedClasses() {
        return (List<Class<?>>)Arrays.asList(Completable.class, Single.class, Maybe.class);
    }
    
    @Override
    protected Object convertResult(final RemotePromise<Object> result, final Class<?> returnType) {
        final Flowable<Object> flowable = ((CommandRxExecutor)this.commandExecutor).flowable(() -> new CompletableFutureWrapper(result));
        if (returnType == Completable.class) {
            return flowable.ignoreElements();
        }
        if (returnType == Single.class) {
            return flowable.singleOrError();
        }
        return flowable.singleElement();
    }
}
