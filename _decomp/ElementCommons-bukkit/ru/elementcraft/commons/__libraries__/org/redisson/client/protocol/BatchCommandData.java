// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisRetryException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisRedirectException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.concurrent.atomic.AtomicReference;

public class BatchCommandData<T, R> extends CommandData<T, R> implements Comparable<BatchCommandData<T, R>>
{
    private final int index;
    private final AtomicReference<RedisException> retryError;
    
    public BatchCommandData(final RedisCommand<T> command, final Object[] params, final int index) {
        this((CompletableFuture)new CompletableFuture(), StringCodec.INSTANCE, command, params, index);
    }
    
    public BatchCommandData(final CompletableFuture<R> promise, final Codec codec, final RedisCommand<T> command, final Object[] params, final int index) {
        super(promise, codec, command, params);
        this.retryError = new AtomicReference<RedisException>();
        this.index = index;
    }
    
    @Override
    public boolean tryFailure(final Throwable cause) {
        if (this.retryError.get() != null) {
            return false;
        }
        if (cause instanceof RedisRedirectException || cause instanceof RedisRetryException) {
            return this.retryError.compareAndSet(null, (RedisException)cause);
        }
        return super.tryFailure(cause);
    }
    
    @Override
    public boolean isSuccess() {
        return this.retryError.get() == null && super.isSuccess();
    }
    
    @Override
    public Throwable cause() {
        if (this.retryError.get() != null) {
            return this.retryError.get();
        }
        return super.cause();
    }
    
    public void clearError() {
        this.retryError.set(null);
    }
    
    @Override
    public int compareTo(final BatchCommandData<T, R> o) {
        return this.index - o.index;
    }
    
    public void updateCommand(final RedisCommand command) {
        this.command = command;
    }
    
    public int getIndex() {
        return this.index;
    }
}
