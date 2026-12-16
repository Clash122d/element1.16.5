// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.SlotCallback;
import java.util.List;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;

public interface CommandAsyncExecutor
{
    CommandAsyncExecutor copy(final ObjectParams p0);
    
    CommandAsyncExecutor copy(final boolean p0);
    
    RedissonObjectBuilder getObjectBuilder();
    
    ConnectionManager getConnectionManager();
    
    ServiceManager getServiceManager();
    
    RedisException convertException(final ExecutionException p0);
    
     <V> void transfer(final CompletionStage<V> p0, final CompletableFuture<V> p1);
    
     <V> V getNow(final CompletableFuture<V> p0);
    
     <V> V get(final RFuture<V> p0);
    
     <V> V get(final CompletableFuture<V> p0);
    
     <V> V getInterrupted(final RFuture<V> p0) throws InterruptedException;
    
     <V> V getInterrupted(final CompletableFuture<V> p0) throws InterruptedException;
    
     <T, R> RFuture<R> writeAsync(final RedisClient p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> writeAsync(final MasterSlaveEntry p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> writeAsync(final byte[] p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> writeAsync(final ByteBuf p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> readAsync(final RedisClient p0, final MasterSlaveEntry p1, final Codec p2, final RedisCommand<T> p3, final Object... p4);
    
     <T, R> RFuture<R> readAsync(final RedisClient p0, final String p1, final Codec p2, final RedisCommand<T> p3, final Object... p4);
    
     <T, R> RFuture<R> readAsync(final RedisClient p0, final byte[] p1, final Codec p2, final RedisCommand<T> p3, final Object... p4);
    
     <T, R> RFuture<R> readAsync(final RedisClient p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <R> List<CompletableFuture<R>> executeAllAsync(final MasterSlaveEntry p0, final RedisCommand<?> p1, final Object... p2);
    
     <R> List<CompletableFuture<R>> executeAllAsync(final RedisCommand<?> p0, final Object... p1);
    
     <R> List<CompletableFuture<R>> writeAllAsync(final RedisCommand<?> p0, final Object... p1);
    
     <R> List<CompletableFuture<R>> writeAllAsync(final Codec p0, final RedisCommand<?> p1, final Object... p2);
    
     <R> List<CompletableFuture<R>> readAllAsync(final Codec p0, final RedisCommand<?> p1, final Object... p2);
    
     <R> List<CompletableFuture<R>> readAllAsync(final RedisCommand<?> p0, final Object... p1);
    
     <T, R> RFuture<R> evalReadAsync(final RedisClient p0, final String p1, final Codec p2, final RedisCommand<T> p3, final String p4, final List<Object> p5, final Object... p6);
    
     <T, R> RFuture<R> evalReadAsync(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalReadAsync(final MasterSlaveEntry p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalReadAsync(final RedisClient p0, final MasterSlaveEntry p1, final Codec p2, final RedisCommand<T> p3, final String p4, final List<Object> p5, final Object... p6);
    
     <T, R> RFuture<R> evalReadAsync(final ByteBuf p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalWriteAsync(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalWriteAsync(final ByteBuf p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalWriteNoRetryAsync(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> evalWriteAsync(final MasterSlaveEntry p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T, R> RFuture<R> readAsync(final byte[] p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> readAsync(final ByteBuf p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> readAsync(final String p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> writeAsync(final String p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T> RFuture<Void> writeAllVoidAsync(final RedisCommand<T> p0, final Object... p1);
    
     <T, R> RFuture<R> writeAsync(final String p0, final RedisCommand<T> p1, final Object... p2);
    
     <T, R> RFuture<R> readAsync(final String p0, final RedisCommand<T> p1, final Object... p2);
    
     <T, R> RFuture<R> readAsync(final MasterSlaveEntry p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <T, R> RFuture<R> readRandomAsync(final Codec p0, final RedisCommand<T> p1, final Object... p2);
    
     <T, R> RFuture<R> readRandomAsync(final RedisClient p0, final Codec p1, final RedisCommand<T> p2, final Object... p3);
    
     <V> RFuture<V> pollFromAnyAsync(final String p0, final Codec p1, final RedisCommand<?> p2, final long p3, final String... p4);
    
    ByteBuf encode(final Codec p0, final Object p1);
    
    ByteBuf encodeMapKey(final Codec p0, final Object p1);
    
    ByteBuf encodeMapValue(final Codec p0, final Object p1);
    
     <T, R> RFuture<R> readBatchedAsync(final Codec p0, final RedisCommand<T> p1, final SlotCallback<T, R> p2, final Object... p3);
    
     <T, R> RFuture<R> writeBatchedAsync(final Codec p0, final RedisCommand<T> p1, final SlotCallback<T, R> p2, final Object... p3);
    
     <T, R> RFuture<R> evalWriteBatchedAsync(final Codec p0, final RedisCommand<T> p1, final String p2, final List<Object> p3, final SlotCallback<T, R> p4);
    
     <T, R> RFuture<R> evalReadBatchedAsync(final Codec p0, final RedisCommand<T> p1, final String p2, final List<Object> p3, final SlotCallback<T, R> p4);
    
    boolean isEvalShaROSupported();
    
    void setEvalShaROSupported(final boolean p0);
    
     <T> RFuture<T> syncedEvalWithRetry(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T> RFuture<T> syncedEvalNoRetry(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T> RFuture<T> syncedEval(final String p0, final Codec p1, final RedisCommand<T> p2, final String p3, final List<Object> p4, final Object... p5);
    
     <T> CompletionStage<T> handleNoSync(final CompletionStage<T> p0, final Supplier<CompletionStage<?>> p1);
    
    boolean isTrackChanges();
    
    CommandBatchService createCommandBatchService(final BatchOptions p0);
    
    default CommandAsyncExecutor create(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final RedissonObjectBuilder.ReferenceType referenceType) {
        return new CommandAsyncService(connectionManager, objectBuilder, referenceType);
    }
}
