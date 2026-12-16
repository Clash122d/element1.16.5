// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisResponseTimeoutException;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.FailedNodeDetector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisReconnectedException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisReadonlyException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisRetryException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisLoadingException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisAskException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisMovedException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisWrongPasswordException;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Iterator;
import io.netty.util.concurrent.SingleThreadEventExecutor;
import io.netty.util.concurrent.EventExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.WriteRedisConnectionException;
import io.netty.util.ReferenceCountUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import io.netty.util.TimerTask;
import java.util.concurrent.TimeUnit;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShutdownException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import io.netty.channel.ChannelFuture;
import java.util.function.BiConsumer;
import io.netty.util.Timeout;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import org.slf4j.Logger;

public class RedisExecutor<V, R>
{
    static final Logger log;
    final boolean readOnlyMode;
    final RedisCommand<V> command;
    final Object[] params;
    final CompletableFuture<R> mainPromise;
    final boolean ignoreRedirect;
    final RedissonObjectBuilder objectBuilder;
    final ConnectionManager connectionManager;
    final RedissonObjectBuilder.ReferenceType referenceType;
    final boolean noRetry;
    final int attempts;
    final int retryInterval;
    final int responseTimeout;
    final boolean trackChanges;
    CompletableFuture<RedisConnection> connectionFuture;
    boolean reuseConnection;
    NodeSource source;
    MasterSlaveEntry entry;
    Codec codec;
    volatile int attempt;
    volatile Optional<Timeout> timeout;
    volatile BiConsumer<R, Throwable> mainPromiseListener;
    volatile ChannelFuture writeFuture;
    volatile RedisException exception;
    private static final Map<ClassLoader, Map<Codec, Codec>> CODECS;
    
    public RedisExecutor(final boolean readOnlyMode, final NodeSource source, final Codec codec, final RedisCommand<V> command, final Object[] params, final CompletableFuture<R> mainPromise, final boolean ignoreRedirect, final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final RedissonObjectBuilder.ReferenceType referenceType, final boolean noRetry, final int retryAttempts, final int retryInterval, final int responseTimeout, final boolean trackChanges) {
        this.timeout = Optional.empty();
        this.readOnlyMode = readOnlyMode;
        this.source = source;
        this.codec = codec;
        this.command = command;
        this.params = params;
        this.mainPromise = mainPromise;
        this.ignoreRedirect = ignoreRedirect;
        this.connectionManager = connectionManager;
        this.objectBuilder = objectBuilder;
        this.noRetry = noRetry;
        this.attempts = retryAttempts;
        this.retryInterval = retryInterval;
        this.responseTimeout = responseTimeout;
        this.referenceType = referenceType;
        this.trackChanges = trackChanges;
    }
    
    public void execute() {
        if (this.mainPromise.isCancelled()) {
            this.free();
            return;
        }
        if (this.getClass() == RedisExecutor.class) {
            this.connectionManager.getServiceManager().addFuture(this.mainPromise);
        }
        if (this.connectionManager.getServiceManager().isShuttingDown()) {
            this.free();
            this.mainPromise.completeExceptionally(new RedissonShutdownException("Redisson is shutdown"));
            return;
        }
        try {
            this.codec = this.getCodec(this.codec);
            final CompletableFuture<R> attemptPromise = new CompletableFuture<R>();
            final CompletableFuture<RedisConnection> connectionFuture = this.getConnection(attemptPromise);
            this.mainPromiseListener = ((r, e) -> {
                if (!this.mainPromise.isCompletedExceptionally()) {
                    return;
                }
                else if (connectionFuture.completeExceptionally(new CancellationException())) {
                    RedisExecutor.log.debug("Connection obtaining canceled for {}", (Object)this.command);
                    this.timeout.ifPresent(Timeout::cancel);
                    if (attemptPromise.completeExceptionally(new CancellationException())) {
                        this.free();
                    }
                    return;
                }
                else {
                    if (this.command.isBlockingCommand()) {
                        if (this.writeFuture.cancel(false)) {
                            attemptPromise.completeExceptionally(new CancellationException());
                        }
                        else {
                            final RedisConnection c = connectionFuture.getNow(null);
                            c.forceFastReconnectAsync().whenComplete((res, ex) -> attemptPromise.completeExceptionally(new CancellationException()));
                        }
                    }
                    return;
                }
            });
            final Exception e;
            if (this.attempt == 0) {
                this.mainPromise.whenComplete((r, e) -> {
                    if (this.mainPromiseListener != null) {
                        this.mainPromiseListener.accept((R)r, e);
                    }
                    return;
                });
            }
            this.scheduleRetryTimeout(connectionFuture, attemptPromise);
            this.scheduleConnectionTimeout(attemptPromise, connectionFuture);
            connectionFuture.whenComplete((connection, e) -> {
                if (connectionFuture.isCancelled()) {
                    return;
                }
                else if (this.connectionManager.getServiceManager().isShuttingDown()) {
                    this.tryComplete(attemptPromise, this.exception = new RedissonShutdownException("Redisson is shutdown"));
                    return;
                }
                else if (connectionFuture.isDone() && connectionFuture.isCompletedExceptionally()) {
                    this.tryComplete(attemptPromise, this.exception = this.convertException((CompletableFuture<Object>)connectionFuture));
                    return;
                }
                else {
                    try {
                        this.sendCommand(attemptPromise, connection);
                    }
                    catch (final Exception ex) {
                        this.free();
                        this.handleError(connectionFuture, e);
                        return;
                    }
                    this.scheduleWriteTimeout(attemptPromise);
                    this.writeFuture.addListener((GenericFutureListener)(future -> this.checkWriteFuture(this.writeFuture, attemptPromise, connection)));
                    return;
                }
            });
            attemptPromise.whenComplete((r, e) -> {
                this.releaseConnection(attemptPromise, connectionFuture);
                this.checkAttemptPromise(attemptPromise, connectionFuture);
            }).whenComplete((r, e) -> {
                if (e != null && !attemptPromise.isCompletedExceptionally()) {
                    RedisExecutor.log.error(e.getMessage(), e);
                }
            });
        }
        catch (final Exception e) {
            this.free();
            this.handleError(this.connectionFuture, e);
            throw e;
        }
    }
    
    private void scheduleConnectionTimeout(final CompletableFuture<R> attemptPromise, final CompletableFuture<RedisConnection> connectionFuture) {
        if (this.retryInterval > 0 && this.attempts > 0) {
            return;
        }
        this.timeout.ifPresent(Timeout::cancel);
        final TimerTask task = timeout -> {
            if (connectionFuture.completeExceptionally(new CancellationException())) {
                attemptPromise.completeExceptionally(this.exception = new RedisTimeoutException("Unable to acquire connection! " + this.connectionFuture + "Increase connection pool size or timeout. Node source: " + this.source + ", " + LogHelper.toString(this.command, this.params) + " after " + this.attempt + " of " + this.attempts + " retry attempts"));
            }
        };
        this.timeout = Optional.of(this.connectionManager.getServiceManager().newTimeout(task, this.responseTimeout, TimeUnit.MILLISECONDS));
    }
    
    private void scheduleWriteTimeout(final CompletableFuture<R> attemptPromise) {
        if (this.retryInterval > 0 && this.attempts > 0) {
            return;
        }
        this.timeout.ifPresent(Timeout::cancel);
        final TimerTask task = timeout -> {
            if (this.writeFuture.cancel(false)) {
                final int pendingTasks = this.countPendingTasks();
                attemptPromise.completeExceptionally(this.exception = new RedisTimeoutException("Command still hasn't been written into connection! Check CPU usage of the JVM. Check that there are no blocking invocations in async/reactive/rx listeners or subscribeOnElements method. Check connection with Redis node: " + this.connectionFuture.join().getRedisClient().getAddr() + " for TCP packet drops. Try to increase nettyThreads setting. Netty pending tasks: " + pendingTasks + ", Node source: " + this.source + ", connection: " + this.connectionFuture.join() + ", " + LogHelper.toString(this.command, this.params) + " after " + this.attempt + " of " + this.attempts + " retry attempts"));
            }
        };
        this.timeout = Optional.of(this.connectionManager.getServiceManager().newTimeout(task, this.responseTimeout, TimeUnit.MILLISECONDS));
    }
    
    private void scheduleRetryTimeout(final CompletableFuture<RedisConnection> connectionFuture, final CompletableFuture<R> attemptPromise) {
        if (this.retryInterval == 0 || this.attempts == 0) {
            return;
        }
        final TimerTask retryTimerTask = (TimerTask)new TimerTask() {
            public void run(final Timeout t) throws Exception {
                if (attemptPromise.isDone()) {
                    return;
                }
                if (connectionFuture.completeExceptionally(new CancellationException())) {
                    RedisExecutor.this.exception = new RedisTimeoutException("Unable to acquire connection! " + connectionFuture + "Increase connection pool size. Node source: " + RedisExecutor.this.source + ", " + LogHelper.toString(RedisExecutor.this.command, RedisExecutor.this.params) + " after " + RedisExecutor.this.attempt + " of " + RedisExecutor.this.attempts + " retry attempts");
                }
                else if (connectionFuture.isDone() && !connectionFuture.isCompletedExceptionally()) {
                    if (RedisExecutor.this.writeFuture == null || !RedisExecutor.this.writeFuture.isDone()) {
                        if (RedisExecutor.this.attempt == RedisExecutor.this.attempts) {
                            if (RedisExecutor.this.writeFuture != null && RedisExecutor.this.writeFuture.cancel(false)) {
                                if (RedisExecutor.this.exception == null) {
                                    final int pendingTasks = RedisExecutor.this.countPendingTasks();
                                    RedisExecutor.this.exception = new RedisTimeoutException("Command still hasn't been written into connection! Check CPU usage of the JVM. Check that there are no blocking invocations in async/reactive/rx listeners or subscribeOnElements method. Check connection with Redis node: " + RedisExecutor.this.getNow(connectionFuture).getRedisClient().getAddr() + " for TCP packet drops. Try to increase nettyThreads setting. Netty pending tasks: " + pendingTasks + ", Node source: " + RedisExecutor.this.source + ", connection: " + RedisExecutor.this.getNow(connectionFuture) + ", " + LogHelper.toString(RedisExecutor.this.command, RedisExecutor.this.params) + " after " + RedisExecutor.this.attempt + " of " + RedisExecutor.this.attempts + " retry attempts");
                                }
                                attemptPromise.completeExceptionally(RedisExecutor.this.exception);
                            }
                            return;
                        }
                        final RedisExecutor this$0 = RedisExecutor.this;
                        ++this$0.attempt;
                        RedisExecutor.this.scheduleRetryTimeout(connectionFuture, attemptPromise);
                        return;
                    }
                    else if (RedisExecutor.this.writeFuture.isSuccess()) {
                        return;
                    }
                }
                if (RedisExecutor.this.mainPromise.isCompletedExceptionally()) {
                    final Throwable c = RedisExecutor.this.cause(RedisExecutor.this.mainPromise);
                    if ((c instanceof CancellationException || c instanceof RedissonShutdownException) && attemptPromise.completeExceptionally(new CancellationException())) {
                        RedisExecutor.this.free();
                    }
                    return;
                }
                if (RedisExecutor.this.attempt == RedisExecutor.this.attempts) {
                    if (RedisExecutor.this.exception != null) {
                        attemptPromise.completeExceptionally(RedisExecutor.this.exception);
                    }
                    return;
                }
                if (!attemptPromise.completeExceptionally(new CancellationException())) {
                    return;
                }
                final RedisExecutor this$2 = RedisExecutor.this;
                ++this$2.attempt;
                if (RedisExecutor.log.isDebugEnabled()) {
                    RedisExecutor.log.debug("attempt {} for {} to {}", new Object[] { RedisExecutor.this.attempt, LogHelper.toString(RedisExecutor.this.command, RedisExecutor.this.params), RedisExecutor.this.source });
                }
                RedisExecutor.this.mainPromiseListener = null;
                RedisExecutor.this.execute();
            }
        };
        this.timeout = Optional.of(this.connectionManager.getServiceManager().newTimeout(retryTimerTask, this.retryInterval, TimeUnit.MILLISECONDS));
    }
    
    protected void free() {
        this.free(this.params);
    }
    
    protected void free(final Object[] params) {
        for (final Object obj : params) {
            ReferenceCountUtil.safeRelease(obj);
        }
    }
    
    private void checkWriteFuture(final ChannelFuture future, final CompletableFuture<R> attemptPromise, final RedisConnection connection) {
        if (future.isCancelled() || attemptPromise.isDone()) {
            return;
        }
        if (!future.isSuccess()) {
            final int pendingTasks = this.countPendingTasks();
            this.tryComplete(attemptPromise, this.exception = new WriteRedisConnectionException("Unable to write command into connection! Check CPU usage of the JVM. Try to increase nettyThreads setting. Netty pending tasks: " + pendingTasks + ", Node source: " + this.source + ", connection: " + connection + ", " + LogHelper.toString(this.command, this.params) + " after " + this.attempt + " of " + this.attempts + " retry attempts", future.cause()));
            return;
        }
        this.scheduleResponseTimeout(attemptPromise, connection);
    }
    
    private int countPendingTasks() {
        int pendingTasks = 0;
        for (final EventExecutor eventExecutor : this.connectionManager.getServiceManager().getGroup()) {
            if (eventExecutor instanceof SingleThreadEventExecutor) {
                final SingleThreadEventExecutor singleThreadEventExecutor = (SingleThreadEventExecutor)eventExecutor;
                pendingTasks += singleThreadEventExecutor.pendingTasks();
            }
        }
        return pendingTasks;
    }
    
    private void tryComplete(final CompletableFuture<R> attemptPromise, final RedisException exception) {
        if (this.attempt == this.attempts) {
            attemptPromise.completeExceptionally(exception);
        }
        else if (this.retryInterval == 0) {
            ++this.attempt;
            if (RedisExecutor.log.isDebugEnabled()) {
                RedisExecutor.log.debug("attempt {} for {} to {}", new Object[] { this.attempt, LogHelper.toString(this.command, this.params), this.source });
            }
            this.mainPromiseListener = null;
            this.execute();
        }
    }
    
    private void scheduleResponseTimeout(final CompletableFuture<R> attemptPromise, final RedisConnection connection) {
        this.timeout.ifPresent(Timeout::cancel);
        long timeoutTime = this.responseTimeout;
        if (this.command != null && this.command.isBlockingCommand()) {
            long popTimeout = 0L;
            if (RedisCommands.BLOCKING_COMMANDS.contains(this.command)) {
                for (int i = 0; i < this.params.length - 1; ++i) {
                    if ("BLOCK".equals(this.params[i])) {
                        popTimeout = Long.valueOf(this.params[i + 1].toString());
                        break;
                    }
                }
            }
            else if (RedisCommands.BZMPOP.getName().equals(this.command.getName())) {
                popTimeout = Long.valueOf(this.params[0].toString()) * 1000L;
            }
            else {
                popTimeout = Long.valueOf(this.params[this.params.length - 1].toString()) * 1000L;
            }
            this.handleBlockingOperations(attemptPromise, connection, popTimeout);
            if (popTimeout == 0L) {
                return;
            }
            timeoutTime += popTimeout;
            timeoutTime += 1000L;
        }
        final long timeoutAmount = timeoutTime;
        final TimerTask timeoutResponseTask = timeout -> {
            if (!this.isResendAllowed(this.attempt, this.attempts)) {
                final int pendingTasks = this.countPendingTasks();
                attemptPromise.completeExceptionally(new RedisResponseTimeoutException("Redis server response timeout (" + timeoutAmount + " ms) occured after " + this.attempt + " of " + this.attempts + " retry attempts, is non-idempotent command: " + (this.command != null && this.command.isNoRetry()) + " Check connection with Redis node: " + connection.getRedisClient().getAddr() + " for TCP packet drops or bandwidth limits.  Try to increase nettyThreads and/or timeout settings. Netty pending tasks: " + pendingTasks + ", " + LogHelper.toString(this.command, this.params) + ", channel: " + connection.getChannel()));
                return;
            }
            if (!attemptPromise.completeExceptionally(new CancellationException())) {
                return;
            }
            this.connectionManager.getServiceManager().newTimeout(t -> {
                ++this.attempt;
                if (RedisExecutor.log.isDebugEnabled()) {
                    RedisExecutor.log.debug("response timeout. new attempt {} for {} node {}", new Object[] { this.attempt, LogHelper.toString(this.command, this.params), this.source });
                }
                this.mainPromiseListener = null;
                this.execute();
            }, this.retryInterval, TimeUnit.MILLISECONDS);
        };
        this.timeout = Optional.of(this.connectionManager.getServiceManager().newTimeout(timeoutResponseTask, timeoutTime, TimeUnit.MILLISECONDS));
    }
    
    private boolean isResendAllowed(final int attempt, final int attempts) {
        return attempt < attempts && !this.noRetry && (this.command == null || (!this.command.isBlockingCommand() && !this.command.isNoRetry()));
    }
    
    private void handleBlockingOperations(final CompletableFuture<R> attemptPromise, final RedisConnection connection, final long popTimeout) {
        Timeout scheduledFuture;
        if (popTimeout != 0L) {
            scheduledFuture = this.connectionManager.getServiceManager().newTimeout(timeout -> {
                R res = null;
                if (this.command.getReplayMultiDecoder() instanceof ObjectListReplayDecoder || this.command.getReplayMultiDecoder() instanceof ListMultiDecoder2) {
                    res = (R)Collections.emptyList();
                }
                if (attemptPromise.complete(res)) {
                    connection.forceFastReconnectAsync();
                }
            }, popTimeout + 3000L, TimeUnit.MILLISECONDS);
        }
        else {
            scheduledFuture = null;
        }
        this.mainPromise.whenComplete((res, e) -> {
            if (scheduledFuture != null) {
                scheduledFuture.cancel();
            }
            if ((this.mainPromise.isCancelled() || e instanceof InterruptedException) && !attemptPromise.isDone()) {
                RedisExecutor.log.debug("Canceled blocking operation {} used {}", (Object)this.command, (Object)connection);
                connection.forceFastReconnectAsync().whenComplete((r, ex) -> attemptPromise.completeExceptionally(new CancellationException()));
            }
            else if (this.connectionManager.getServiceManager().isShuttingDown(e)) {
                attemptPromise.completeExceptionally(e);
            }
        });
    }
    
    protected final Throwable cause(final CompletableFuture<?> future) {
        try {
            future.getNow(null);
            return null;
        }
        catch (final CompletionException ex2) {
            return ex2.getCause();
        }
        catch (final CancellationException ex3) {
            return ex3;
        }
    }
    
    protected void checkAttemptPromise(final CompletableFuture<R> attemptFuture, final CompletableFuture<RedisConnection> connectionFuture) {
        this.timeout.ifPresent(Timeout::cancel);
        if (attemptFuture.isCancelled()) {
            return;
        }
        try {
            this.mainPromiseListener = null;
            final Throwable cause = this.cause(attemptFuture);
            if (cause instanceof RedisWrongPasswordException && this.attempt < this.attempts) {
                this.onException();
                this.reuseConnection = true;
                final CompletionStage<Void> f = connectionFuture.join().forceFastReconnectAsync();
                f.thenAccept(v -> {
                    ++this.attempt;
                    this.execute();
                });
                return;
            }
            if (cause instanceof RedisMovedException && !this.ignoreRedirect) {
                final RedisMovedException ex = (RedisMovedException)cause;
                if (this.source.getRedirect() == NodeSource.Redirect.MOVED && this.source.getAddr().equals(ex.getUrl())) {
                    this.mainPromise.completeExceptionally(new RedisException("MOVED redirection loop detected. Node " + this.source.getAddr() + " has further redirect to " + ex.getUrl()));
                    return;
                }
                this.onException();
                final CompletableFuture<RedisURI> ipAddrFuture = this.connectionManager.getServiceManager().resolveIP(ex.getUrl());
                final Exception e;
                ipAddrFuture.whenComplete((ip, e) -> {
                    if (e != null) {
                        this.free();
                        this.handleError(connectionFuture, e);
                    }
                    else {
                        this.source = new NodeSource(ex.getSlot(), ip, NodeSource.Redirect.MOVED);
                        this.execute();
                    }
                });
            }
            else {
                if (cause instanceof RedisAskException && !this.ignoreRedirect) {
                    final RedisAskException ex2 = (RedisAskException)cause;
                    this.onException();
                    final CompletableFuture<RedisURI> ipAddrFuture = this.connectionManager.getServiceManager().resolveIP(ex2.getUrl());
                    final RedisMovedException ex;
                    final Exception e;
                    ipAddrFuture.whenComplete((ip, e) -> {
                        if (e != null) {
                            this.free();
                            this.handleError(connectionFuture, e);
                        }
                        else {
                            this.source = new NodeSource(ex.getSlot(), ip, NodeSource.Redirect.ASK);
                            this.execute();
                        }
                    });
                    return;
                }
                if (cause instanceof RedisLoadingException) {
                    final RedisConnection connection = connectionFuture.getNow(null);
                    if (connection != null) {
                        final ClientConnectionsEntry ce = this.entry.getEntry(connection.getRedisClient());
                        if (ce != null && ce.getNodeType() == NodeType.SLAVE) {
                            this.source = new NodeSource(this.entry.getClient());
                            this.execute();
                            return;
                        }
                    }
                }
                if ((cause instanceof RedisRetryException || cause instanceof RedisReadonlyException || (cause instanceof RedisReconnectedException && (this.writeFuture.cancel(false) || this.isResendAllowed(this.attempt, this.attempts)))) && this.attempt < this.attempts) {
                    this.onException();
                    this.connectionManager.getServiceManager().newTimeout(timeout -> {
                        ++this.attempt;
                        this.execute();
                    }, this.retryInterval, TimeUnit.MILLISECONDS);
                    return;
                }
                this.free();
                this.handleResult(attemptFuture, connectionFuture);
            }
        }
        catch (final Exception e) {
            this.handleError(connectionFuture, e);
        }
    }
    
    protected void handleResult(final CompletableFuture<R> attemptPromise, final CompletableFuture<RedisConnection> connectionFuture) throws ReflectiveOperationException {
        R res;
        try {
            res = attemptPromise.getNow(null);
        }
        catch (final CompletionException e) {
            this.handleError(connectionFuture, e.getCause());
            return;
        }
        catch (final CancellationException e2) {
            this.handleError(connectionFuture, e2);
            return;
        }
        if (res instanceof ScanResult) {
            ((ScanResult)res).setRedisClient(this.getNow(connectionFuture).getRedisClient());
        }
        this.handleSuccess(this.mainPromise, connectionFuture, res);
    }
    
    protected void onException() {
    }
    
    protected void handleError(final CompletableFuture<RedisConnection> connectionFuture, final Throwable cause) {
        this.mainPromise.completeExceptionally(cause);
        if (connectionFuture == null) {
            return;
        }
        final RedisClient client = connectionFuture.join().getRedisClient();
        final FailedNodeDetector detector = client.getConfig().getFailedNodeDetector();
        detector.onCommandFailed(cause);
        if (detector.isNodeFailed()) {
            RedisExecutor.log.error("Redis node {} has been marked as failed according to the detection logic defined in {}", (Object)this.entry.getClient().getAddr(), (Object)detector);
            this.entry.shutdownAndReconnectAsync(client, cause);
        }
    }
    
    protected void handleSuccess(final CompletableFuture<R> promise, final CompletableFuture<RedisConnection> connectionFuture, final R res) throws ReflectiveOperationException {
        if (this.objectBuilder != null) {
            promise.complete((R)this.objectBuilder.tryHandleReference(res, this.referenceType));
        }
        else {
            promise.complete(res);
        }
        connectionFuture.join().getRedisClient().getConfig().getFailedNodeDetector().onCommandSuccessful();
    }
    
    protected void sendCommand(final CompletableFuture<R> attemptPromise, final RedisConnection connection) {
        if (this.source.getRedirect() == NodeSource.Redirect.ASK) {
            final List<CommandData<?, ?>> list = new ArrayList<CommandData<?, ?>>(2);
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            list.add(new CommandData<Object, Object>((CompletableFuture<Object>)promise, this.codec, (RedisCommand<Object>)RedisCommands.ASKING, new Object[0]));
            list.add(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
            final CompletableFuture<Void> main = new CompletableFuture<Void>();
            this.writeFuture = connection.send(new CommandsData(main, list, false, false));
        }
        else {
            if (RedisExecutor.log.isDebugEnabled()) {
                String connectionType = " ";
                if (connection instanceof RedisPubSubConnection) {
                    connectionType = " pubsub ";
                }
                RedisExecutor.log.debug("acquired{}connection for {} from slot {} using node {}... {}", new Object[] { connectionType, LogHelper.toString(this.command, this.params), this.source, connection.getRedisClient().getAddr(), connection });
            }
            this.writeFuture = connection.send(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
            if (this.connectionManager.getServiceManager().getConfig().getMasterConnectionPoolSize() < 10 && !this.command.isBlockingCommand()) {
                this.release(connection);
            }
        }
    }
    
    protected void releaseConnection(final CompletableFuture<R> attemptPromise, final CompletableFuture<RedisConnection> connectionFuture) {
        if (connectionFuture.isDone() && connectionFuture.isCompletedExceptionally()) {
            return;
        }
        final Throwable cause = this.cause(attemptPromise);
        if (cause instanceof RedisWrongPasswordException && this.attempt < this.attempts) {
            return;
        }
        final RedisConnection connection = this.getNow(connectionFuture);
        if (this.connectionManager.getServiceManager().getConfig().getMasterConnectionPoolSize() < 10) {
            if (this.source.getRedirect() == NodeSource.Redirect.ASK || this.getClass() != RedisExecutor.class || (this.command != null && this.command.isBlockingCommand())) {
                this.release(connection);
            }
        }
        else {
            this.release(connection);
        }
        if (RedisExecutor.log.isDebugEnabled()) {
            String connectionType = " ";
            if (connection instanceof RedisPubSubConnection) {
                connectionType = " pubsub ";
            }
            RedisExecutor.log.debug("connection{}released for {} from slot {} using connection {}", new Object[] { connectionType, LogHelper.toString(this.command, this.params), this.source, connection });
        }
    }
    
    private void release(final RedisConnection connection) {
        if (this.readOnlyMode) {
            this.entry.releaseRead(connection);
        }
        else {
            this.entry.releaseWrite(connection);
        }
    }
    
    public RedisClient getRedisClient() {
        return this.getNow(this.connectionFuture).getRedisClient();
    }
    
    protected CompletableFuture<RedisConnection> getConnection(final CompletableFuture<R> attemptPromise) {
        if (this.reuseConnection) {
            this.reuseConnection = false;
            return this.connectionFuture;
        }
        if (this.readOnlyMode) {
            this.connectionFuture = this.connectionReadOp(this.command, attemptPromise);
        }
        else {
            this.connectionFuture = this.connectionWriteOp(this.command, attemptPromise);
        }
        return this.connectionFuture;
    }
    
    protected final Codec getCodec(final Codec codec) {
        if (codec == null) {
            return null;
        }
        if (!this.connectionManager.getServiceManager().getCfg().isUseThreadClassLoader()) {
            return codec;
        }
        for (final Class<?> clazz : BaseCodec.SKIPPED_CODECS) {
            if (clazz.isAssignableFrom(codec.getClass())) {
                return codec;
            }
        }
        Codec codecToUse = codec;
        final ClassLoader threadClassLoader = Thread.currentThread().getContextClassLoader();
        if (threadClassLoader != null) {
            final Map<Codec, Codec> map = RedisExecutor.CODECS.computeIfAbsent(threadClassLoader, k -> new LRUCacheMap(200, 0L, 0L));
            codecToUse = map.get(codec);
            if (codecToUse == null) {
                try {
                    codecToUse = (Codec)codec.getClass().getConstructor(ClassLoader.class, codec.getClass()).newInstance(threadClassLoader, codec);
                }
                catch (final NoSuchMethodException e) {
                    codecToUse = codec;
                }
                catch (final Exception e2) {
                    throw new IllegalStateException(e2);
                }
                map.put(codec, codecToUse);
            }
        }
        return codecToUse;
    }
    
    protected final <T> T getNow(final CompletableFuture<T> future) {
        try {
            return future.getNow(null);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    private <T> RedisException convertException(final CompletableFuture<T> future) {
        final Throwable cause = this.cause(future);
        if (cause instanceof RedisException) {
            return (RedisException)cause;
        }
        return new RedisException("Unexpected exception while processing command", cause);
    }
    
    final CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final CompletableFuture<R> attemptPromise) {
        try {
            this.entry = this.getEntry(true);
        }
        catch (final Exception e) {
            attemptPromise.completeExceptionally(e);
            final CompletableFuture<RedisConnection> f = new CompletableFuture<RedisConnection>();
            f.completeExceptionally(e);
            return f;
        }
        if (this.entry == null) {
            final CompletableFuture<RedisConnection> f2 = new CompletableFuture<RedisConnection>();
            f2.completeExceptionally(this.connectionManager.getServiceManager().createNodeNotFoundException(this.source));
            return f2;
        }
        if (this.source.getRedirect() != null) {
            return this.entry.connectionReadOp(command, this.source.getAddr());
        }
        if (this.source.getRedisClient() != null) {
            return this.entry.connectionReadOp(command, this.source.getRedisClient(), this.trackChanges);
        }
        return this.entry.connectionReadOp(command, this.trackChanges);
    }
    
    final CompletableFuture<RedisConnection> connectionWriteOp(final RedisCommand<?> command, final CompletableFuture<R> attemptPromise) {
        try {
            this.entry = this.getEntry(false);
        }
        catch (final Exception e) {
            attemptPromise.completeExceptionally(e);
            final CompletableFuture<RedisConnection> f = new CompletableFuture<RedisConnection>();
            f.completeExceptionally(e);
            return f;
        }
        if (this.entry == null) {
            final CompletableFuture<RedisConnection> f2 = new CompletableFuture<RedisConnection>();
            f2.completeExceptionally(this.connectionManager.getServiceManager().createNodeNotFoundException(this.source));
            return f2;
        }
        if (this.source.getRedirect() != null && !this.source.getAddr().equals(this.entry.getClient().getAddr()) && this.entry.hasSlave(this.source.getAddr())) {
            return this.entry.redirectedConnectionWriteOp(command, this.source.getAddr());
        }
        return this.entry.connectionWriteOp(command);
    }
    
    private MasterSlaveEntry getEntry(final boolean read) {
        if (this.source.getRedirect() != null) {
            return this.connectionManager.getEntry(this.source.getAddr());
        }
        MasterSlaveEntry entry = this.source.getEntry();
        if (this.source.getRedisClient() != null) {
            entry = this.connectionManager.getEntry(this.source.getRedisClient());
        }
        if (entry == null && this.source.getSlot() != null) {
            if (read) {
                entry = this.connectionManager.getReadEntry(this.source.getSlot());
            }
            else {
                entry = this.connectionManager.getWriteEntry(this.source.getSlot());
            }
        }
        return entry;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedisExecutor.class);
        CODECS = new LRUCacheMap<ClassLoader, Map<Codec, Codec>>(100, 0L, 0L);
    }
}
