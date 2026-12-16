// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Iterator;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.LoggerFactory;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import java.util.Queue;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

public class ConnectionsHolder<T extends RedisConnection>
{
    final Logger log;
    private final Queue<T> allConnections;
    private final Queue<T> freeConnections;
    private final AsyncSemaphore freeConnectionsCounter;
    private final RedisClient client;
    private final Function<RedisClient, CompletionStage<T>> connectionCallback;
    private final ServiceManager serviceManager;
    private final boolean changeUsage;
    
    public ConnectionsHolder(final RedisClient client, final int poolMaxSize, final Function<RedisClient, CompletionStage<T>> connectionCallback, final ServiceManager serviceManager, final boolean changeUsage) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.allConnections = new ConcurrentLinkedQueue<T>();
        this.freeConnections = new ConcurrentLinkedQueue<T>();
        this.freeConnectionsCounter = new AsyncSemaphore(poolMaxSize, (ExecutorService)serviceManager.getGroup());
        this.client = client;
        this.connectionCallback = connectionCallback;
        this.serviceManager = serviceManager;
        this.changeUsage = changeUsage;
    }
    
    public <R extends RedisConnection> boolean remove(final R connection) {
        return this.freeConnections.remove(connection) && this.allConnections.remove(connection);
    }
    
    public Queue<T> getFreeConnections() {
        return this.freeConnections;
    }
    
    public AsyncSemaphore getFreeConnectionsCounter() {
        return this.freeConnectionsCounter;
    }
    
    protected CompletableFuture<Void> acquireConnection() {
        return this.freeConnectionsCounter.acquire();
    }
    
    private void releaseConnection() {
        this.freeConnectionsCounter.release();
    }
    
    private void addConnection(final T conn) {
        conn.setLastUsageTime(System.nanoTime());
        this.freeConnections.add(conn);
    }
    
    private T pollConnection(final RedisCommand<?> command) {
        final T c = this.freeConnections.poll();
        if (c != null && this.changeUsage) {
            c.incUsage();
        }
        return c;
    }
    
    private void releaseConnection(final T connection) {
        if (connection.isClosed()) {
            return;
        }
        if (this.client != null && this.client != connection.getRedisClient()) {
            connection.closeAsync();
            return;
        }
        connection.setLastUsageTime(System.nanoTime());
        this.freeConnections.add(connection);
        if (this.changeUsage) {
            connection.decUsage();
        }
    }
    
    public Queue<T> getAllConnections() {
        return this.allConnections;
    }
    
    public CompletableFuture<Void> initConnections(final int minimumIdleSize) {
        if (minimumIdleSize == 0) {
            return CompletableFuture.completedFuture((Void)null);
        }
        CompletableFuture<Void> f = this.createConnection(minimumIdleSize, 1);
        for (int i = 2; i <= minimumIdleSize; ++i) {
            final int k = i;
            f = f.thenCompose(r -> this.createConnection(minimumIdleSize, k));
        }
        return f.thenAccept(r -> this.log.info("{} connections initialized for {}", (Object)minimumIdleSize, (Object)this.client.getAddr()));
    }
    
    private CompletableFuture<Void> createConnection(final int minimumIdleSize, final int index) {
        final CompletableFuture<Void> f = this.acquireConnection();
        return f.thenCompose(r -> {
            final CompletableFuture<T> promise = new CompletableFuture<T>();
            this.createConnection(promise);
            return promise.handle((conn, e) -> {
                if (e == null) {
                    if (this.changeUsage) {
                        conn.decUsage();
                    }
                    this.addConnection(conn);
                }
                this.releaseConnection();
                if (e != null) {
                    this.getAllConnections().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final RedisConnection connection = iterator.next();
                        if (!connection.isClosed()) {
                            connection.closeAsync();
                        }
                    }
                    this.getAllConnections().clear();
                    final int totalInitializedConnections = index - 1;
                    String errorMsg;
                    if (totalInitializedConnections == 0) {
                        errorMsg = "Unable to connect to Redis server: " + this.client.getAddr();
                    }
                    else {
                        errorMsg = "Unable to init enough connections amount! Only " + totalInitializedConnections + " of " + minimumIdleSize + " were initialized. Redis server: " + this.client.getAddr();
                    }
                    final Exception cause = new RedisConnectionException(errorMsg, e);
                    throw new CompletionException(cause);
                }
                else {
                    return null;
                }
            });
        });
    }
    
    private void createConnection(final CompletableFuture<T> promise) {
        final CompletionStage<T> connFuture = this.connectionCallback.apply(this.client);
        connFuture.whenComplete((conn, e) -> {
            if (e != null) {
                this.releaseConnection();
                promise.completeExceptionally(e);
            }
            else {
                this.log.debug("new connection created: {}", (Object)conn);
                this.allConnections.add((T)conn);
                if (this.changeUsage) {
                    promise.thenApply(c -> c.incUsage());
                }
                this.connectedSuccessful(promise, conn);
            }
        });
    }
    
    private void connectedSuccessful(final CompletableFuture<T> promise, final T conn) {
        if (!promise.complete(conn)) {
            this.releaseConnection(conn);
            this.releaseConnection();
        }
    }
    
    public CompletableFuture<T> acquireConnection(final RedisCommand<?> command) {
        final CompletableFuture<T> result = new CompletableFuture<T>();
        final CompletableFuture<Void> f = this.acquireConnection();
        f.thenAccept(r -> this.connectTo(result, command));
        result.whenComplete((r, e) -> {
            if (e != null) {
                f.completeExceptionally(e);
            }
            return;
        });
        return result;
    }
    
    private void connectTo(final CompletableFuture<T> promise, final RedisCommand<?> command) {
        if (promise.isDone()) {
            this.releaseConnection();
            return;
        }
        final T conn = this.pollConnection(command);
        if (conn != null) {
            this.connectedSuccessful(promise, conn);
            return;
        }
        this.createConnection(promise);
    }
    
    @Override
    public String toString() {
        return "ConnectionsHolder{allConnections=" + this.allConnections.size() + ", freeConnections=" + this.freeConnections.size() + ", freeConnectionsCounter=" + this.freeConnectionsCounter + '}';
    }
    
    public void releaseConnection(final ClientConnectionsEntry entry, final T connection) {
        if (entry.isFreezed()) {
            connection.closeAsync();
            this.getAllConnections().remove(connection);
        }
        else {
            this.releaseConnection(connection);
        }
        this.releaseConnection();
    }
    
    public ServiceManager getServiceManager() {
        return this.serviceManager;
    }
}
