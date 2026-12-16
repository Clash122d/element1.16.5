// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import java.util.Queue;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

public class TrackedConnectionsHolder extends ConnectionsHolder<RedisConnection>
{
    private final ConnectionsHolder<RedisConnection> holder;
    private final AtomicReference<CompletableFuture<RedisConnection>> connectionFuture;
    private volatile ClientConnectionsEntry entry;
    private final AtomicInteger usage;
    
    public TrackedConnectionsHolder(final ConnectionsHolder<RedisConnection> holder) {
        super(null, 0, null, holder.getServiceManager(), false);
        this.connectionFuture = new AtomicReference<CompletableFuture<RedisConnection>>();
        this.usage = new AtomicInteger();
        this.holder = holder;
    }
    
    @Override
    public <R extends RedisConnection> boolean remove(final R connection) {
        return this.holder.remove(connection);
    }
    
    @Override
    public Queue<RedisConnection> getFreeConnections() {
        return this.holder.getFreeConnections();
    }
    
    @Override
    public AsyncSemaphore getFreeConnectionsCounter() {
        return this.holder.getFreeConnectionsCounter();
    }
    
    @Override
    public Queue<RedisConnection> getAllConnections() {
        return this.holder.getAllConnections();
    }
    
    @Override
    public CompletableFuture<Void> initConnections(final int minimumIdleSize) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public CompletableFuture<RedisConnection> acquireConnection(final RedisCommand<?> command) {
        final CompletableFuture<RedisConnection> newFuture = new CompletableFuture<RedisConnection>();
        if (!this.connectionFuture.compareAndSet(null, newFuture)) {
            return this.connectionFuture.get();
        }
        final CompletableFuture<RedisConnection> f = this.holder.acquireConnection(command);
        newFuture.whenComplete((r, e) -> {
            if (e != null) {
                f.completeExceptionally(e);
                this.connectionFuture.set(null);
            }
            return;
        });
        f.whenComplete((r, e) -> {
            if (e != null) {
                newFuture.completeExceptionally(e);
                this.connectionFuture.set(null);
                return;
            }
            else {
                newFuture.complete(r);
                return;
            }
        });
        return newFuture;
    }
    
    @Override
    public void releaseConnection(final ClientConnectionsEntry entry, final RedisConnection connection) {
        this.entry = entry;
    }
    
    public void reset() {
        if (this.connectionFuture.get() != null && this.connectionFuture.get().getNow((Object)null) != null) {
            final RedisConnection c = this.connectionFuture.get().getNow(null);
            final RFuture<Void> f = c.async(RedisCommands.CLIENT_TRACKING, "OFF");
            f.whenComplete((res, ex) -> this.holder.releaseConnection(this.entry, this.connectionFuture.get().getNow(null)));
        }
    }
    
    public void incUsage() {
        this.usage.incrementAndGet();
    }
    
    public int decUsage() {
        return this.usage.decrementAndGet();
    }
}
