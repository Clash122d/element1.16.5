// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.CompletableFuture;

public class CommandData<T, R> implements QueueCommand
{
    final CompletableFuture<R> promise;
    RedisCommand<T> command;
    final Object[] params;
    final Codec codec;
    final MultiDecoder<Object> messageDecoder;
    
    public CommandData(final CompletableFuture<R> promise, final Codec codec, final RedisCommand<T> command, final Object[] params) {
        this(promise, null, codec, command, params);
    }
    
    public CommandData(final CompletableFuture<R> promise, final MultiDecoder<Object> messageDecoder, final Codec codec, final RedisCommand<T> command, final Object[] params) {
        this.promise = promise;
        this.command = command;
        this.params = params;
        this.codec = codec;
        this.messageDecoder = messageDecoder;
    }
    
    public RedisCommand<T> getCommand() {
        return this.command;
    }
    
    public Object[] getParams() {
        return this.params;
    }
    
    public MultiDecoder<Object> getMessageDecoder() {
        return this.messageDecoder;
    }
    
    public CompletableFuture<R> getPromise() {
        return this.promise;
    }
    
    public Throwable cause() {
        try {
            this.promise.getNow(null);
            return null;
        }
        catch (final CompletionException e) {
            return e.getCause();
        }
        catch (final CancellationException e2) {
            return e2;
        }
    }
    
    public boolean isSuccess() {
        return this.promise.isDone() && !this.promise.isCompletedExceptionally();
    }
    
    @Override
    public boolean tryFailure(final Throwable cause) {
        return this.promise.completeExceptionally(cause);
    }
    
    public Codec getCodec() {
        return this.codec;
    }
    
    @Override
    public String toString() {
        return "CommandData [command=" + LogHelper.toString(this) + ", codec=" + this.codec + "]";
    }
    
    @Override
    public List<CommandData<Object, Object>> getPubSubOperations() {
        if (RedisCommands.PUBSUB_COMMANDS.contains(this.getCommand().getName())) {
            return Collections.singletonList(this);
        }
        return Collections.emptyList();
    }
    
    @Override
    public boolean isBlockingCommand() {
        return this.command.isBlockingCommand();
    }
    
    @Override
    public boolean isExecuted() {
        return this.promise.isDone();
    }
}
