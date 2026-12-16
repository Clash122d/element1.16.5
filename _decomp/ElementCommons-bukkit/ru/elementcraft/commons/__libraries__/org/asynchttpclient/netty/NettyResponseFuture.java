// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.DateUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelState;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ConnectionSemaphore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPoolPartitioning;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout.TimeoutsHolder;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ListenableFuture;

public final class NettyResponseFuture<V> implements ListenableFuture<V>
{
    private static final Logger LOGGER;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> REDIRECT_COUNT_UPDATER;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> CURRENT_RETRY_UPDATER;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> IS_DONE_FIELD;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> IS_CANCELLED_FIELD;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> IN_AUTH_FIELD;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> IN_PROXY_AUTH_FIELD;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> CONTENT_PROCESSED_FIELD;
    private static final AtomicIntegerFieldUpdater<NettyResponseFuture> ON_THROWABLE_CALLED_FIELD;
    private static final AtomicReferenceFieldUpdater<NettyResponseFuture, TimeoutsHolder> TIMEOUTS_HOLDER_FIELD;
    private static final AtomicReferenceFieldUpdater<NettyResponseFuture, Object> PARTITION_KEY_LOCK_FIELD;
    private final long start;
    private final ChannelPoolPartitioning connectionPoolPartitioning;
    private final ConnectionSemaphore connectionSemaphore;
    private final ProxyServer proxyServer;
    private final int maxRetry;
    private final CompletableFuture<V> future;
    public Throwable pendingException;
    private volatile int isDone;
    private volatile int isCancelled;
    private volatile int inAuth;
    private volatile int inProxyAuth;
    private volatile int contentProcessed;
    private volatile int onThrowableCalled;
    private volatile TimeoutsHolder timeoutsHolder;
    private volatile Object partitionKeyLock;
    private volatile int redirectCount;
    private volatile int currentRetry;
    private volatile long touch;
    private volatile ChannelState channelState;
    private Channel channel;
    private boolean keepAlive;
    private Request targetRequest;
    private Request currentRequest;
    private NettyRequest nettyRequest;
    private AsyncHandler<V> asyncHandler;
    private boolean streamAlreadyConsumed;
    private boolean reuseChannel;
    private boolean headersAlreadyWrittenOnContinue;
    private boolean dontWriteBodyBecauseExpectContinue;
    private boolean allowConnect;
    private Realm realm;
    private Realm proxyRealm;
    
    public NettyResponseFuture(final Request originalRequest, final AsyncHandler<V> asyncHandler, final NettyRequest nettyRequest, final int maxRetry, final ChannelPoolPartitioning connectionPoolPartitioning, final ConnectionSemaphore connectionSemaphore, final ProxyServer proxyServer) {
        this.start = DateUtils.unpreciseMillisTime();
        this.future = new CompletableFuture<V>();
        this.isDone = 0;
        this.isCancelled = 0;
        this.inAuth = 0;
        this.inProxyAuth = 0;
        this.contentProcessed = 0;
        this.onThrowableCalled = 0;
        this.redirectCount = 0;
        this.currentRetry = 0;
        this.touch = DateUtils.unpreciseMillisTime();
        this.channelState = ChannelState.NEW;
        this.keepAlive = true;
        this.asyncHandler = asyncHandler;
        this.currentRequest = originalRequest;
        this.targetRequest = originalRequest;
        this.nettyRequest = nettyRequest;
        this.connectionPoolPartitioning = connectionPoolPartitioning;
        this.connectionSemaphore = connectionSemaphore;
        this.proxyServer = proxyServer;
        this.maxRetry = maxRetry;
    }
    
    private void releasePartitionKeyLock() {
        if (this.connectionSemaphore == null) {
            return;
        }
        final Object partitionKey = this.takePartitionKeyLock();
        if (partitionKey != null) {
            this.connectionSemaphore.releaseChannelLock(partitionKey);
        }
    }
    
    public Object takePartitionKeyLock() {
        if (this.partitionKeyLock == null) {
            return null;
        }
        return NettyResponseFuture.PARTITION_KEY_LOCK_FIELD.getAndSet(this, null);
    }
    
    @Override
    public boolean isDone() {
        return this.isDone != 0 || this.isCancelled();
    }
    
    @Override
    public boolean isCancelled() {
        return this.isCancelled != 0;
    }
    
    @Override
    public boolean cancel(final boolean force) {
        this.releasePartitionKeyLock();
        this.cancelTimeouts();
        if (NettyResponseFuture.IS_CANCELLED_FIELD.getAndSet(this, 1) != 0) {
            return false;
        }
        if (this.channel != null) {
            Channels.setDiscard(this.channel);
            Channels.silentlyCloseChannel(this.channel);
        }
        if (NettyResponseFuture.ON_THROWABLE_CALLED_FIELD.getAndSet(this, 1) == 0) {
            try {
                this.asyncHandler.onThrowable(new CancellationException());
            }
            catch (final Throwable t) {
                NettyResponseFuture.LOGGER.warn("cancel", t);
            }
        }
        this.future.cancel(false);
        return true;
    }
    
    @Override
    public V get() throws InterruptedException, ExecutionException {
        return this.future.get();
    }
    
    @Override
    public V get(final long l, final TimeUnit tu) throws InterruptedException, TimeoutException, ExecutionException {
        return this.future.get(l, tu);
    }
    
    private void loadContent() throws ExecutionException {
        if (this.future.isDone()) {
            try {
                this.future.get();
            }
            catch (final InterruptedException e) {
                throw new RuntimeException("unreachable", e);
            }
        }
        NettyResponseFuture.CURRENT_RETRY_UPDATER.set(this, this.maxRetry);
        if (NettyResponseFuture.CONTENT_PROCESSED_FIELD.getAndSet(this, 1) == 0) {
            try {
                this.future.complete(this.asyncHandler.onCompleted());
            }
            catch (final Throwable ex) {
                if (NettyResponseFuture.ON_THROWABLE_CALLED_FIELD.getAndSet(this, 1) == 0) {
                    try {
                        this.asyncHandler.onThrowable(ex);
                    }
                    catch (final Throwable t) {
                        NettyResponseFuture.LOGGER.debug("asyncHandler.onThrowable", t);
                    }
                    finally {
                        this.cancelTimeouts();
                    }
                }
                this.future.completeExceptionally(ex);
            }
        }
        this.future.getNow(null);
    }
    
    private boolean terminateAndExit() {
        this.releasePartitionKeyLock();
        this.cancelTimeouts();
        this.channel = null;
        this.reuseChannel = false;
        return NettyResponseFuture.IS_DONE_FIELD.getAndSet(this, 1) != 0 || this.isCancelled != 0;
    }
    
    @Override
    public final void done() {
        if (this.terminateAndExit()) {
            return;
        }
        try {
            this.loadContent();
        }
        catch (final ExecutionException ex) {}
        catch (final RuntimeException t) {
            this.future.completeExceptionally(t);
        }
        catch (final Throwable t2) {
            this.future.completeExceptionally(t2);
            throw t2;
        }
    }
    
    @Override
    public final void abort(final Throwable t) {
        if (this.terminateAndExit()) {
            return;
        }
        this.future.completeExceptionally(t);
        if (NettyResponseFuture.ON_THROWABLE_CALLED_FIELD.compareAndSet(this, 0, 1)) {
            try {
                this.asyncHandler.onThrowable(t);
            }
            catch (final Throwable te) {
                NettyResponseFuture.LOGGER.debug("asyncHandler.onThrowable", te);
            }
        }
    }
    
    @Override
    public void touch() {
        this.touch = DateUtils.unpreciseMillisTime();
    }
    
    @Override
    public ListenableFuture<V> addListener(final Runnable listener, Executor exec) {
        if (exec == null) {
            exec = Runnable::run;
        }
        this.future.whenCompleteAsync((r, v) -> listener.run(), exec);
        return this;
    }
    
    @Override
    public CompletableFuture<V> toCompletableFuture() {
        return this.future;
    }
    
    public Uri getUri() {
        return this.targetRequest.getUri();
    }
    
    public ProxyServer getProxyServer() {
        return this.proxyServer;
    }
    
    public void cancelTimeouts() {
        final TimeoutsHolder ref = NettyResponseFuture.TIMEOUTS_HOLDER_FIELD.getAndSet(this, null);
        if (ref != null) {
            ref.cancel();
        }
    }
    
    public final Request getTargetRequest() {
        return this.targetRequest;
    }
    
    public void setTargetRequest(final Request targetRequest) {
        this.targetRequest = targetRequest;
    }
    
    public final Request getCurrentRequest() {
        return this.currentRequest;
    }
    
    public void setCurrentRequest(final Request currentRequest) {
        this.currentRequest = currentRequest;
    }
    
    public final NettyRequest getNettyRequest() {
        return this.nettyRequest;
    }
    
    public final void setNettyRequest(final NettyRequest nettyRequest) {
        this.nettyRequest = nettyRequest;
    }
    
    public final AsyncHandler<V> getAsyncHandler() {
        return this.asyncHandler;
    }
    
    public void setAsyncHandler(final AsyncHandler<V> asyncHandler) {
        this.asyncHandler = asyncHandler;
    }
    
    public final boolean isKeepAlive() {
        return this.keepAlive;
    }
    
    public final void setKeepAlive(final boolean keepAlive) {
        this.keepAlive = keepAlive;
    }
    
    public int incrementAndGetCurrentRedirectCount() {
        return NettyResponseFuture.REDIRECT_COUNT_UPDATER.incrementAndGet(this);
    }
    
    public TimeoutsHolder getTimeoutsHolder() {
        return NettyResponseFuture.TIMEOUTS_HOLDER_FIELD.get(this);
    }
    
    public void setTimeoutsHolder(final TimeoutsHolder timeoutsHolder) {
        final TimeoutsHolder ref = NettyResponseFuture.TIMEOUTS_HOLDER_FIELD.getAndSet(this, timeoutsHolder);
        if (ref != null) {
            ref.cancel();
        }
    }
    
    public boolean isInAuth() {
        return this.inAuth != 0;
    }
    
    public void setInAuth(final boolean inAuth) {
        this.inAuth = (inAuth ? 1 : 0);
    }
    
    public boolean isAndSetInAuth(final boolean set) {
        return NettyResponseFuture.IN_AUTH_FIELD.getAndSet(this, set ? 1 : 0) != 0;
    }
    
    public boolean isInProxyAuth() {
        return this.inProxyAuth != 0;
    }
    
    public void setInProxyAuth(final boolean inProxyAuth) {
        this.inProxyAuth = (inProxyAuth ? 1 : 0);
    }
    
    public boolean isAndSetInProxyAuth(final boolean inProxyAuth) {
        return NettyResponseFuture.IN_PROXY_AUTH_FIELD.getAndSet(this, inProxyAuth ? 1 : 0) != 0;
    }
    
    public ChannelState getChannelState() {
        return this.channelState;
    }
    
    public void setChannelState(final ChannelState channelState) {
        this.channelState = channelState;
    }
    
    public boolean isStreamConsumed() {
        return this.streamAlreadyConsumed;
    }
    
    public void setStreamConsumed(final boolean streamConsumed) {
        this.streamAlreadyConsumed = streamConsumed;
    }
    
    public long getLastTouch() {
        return this.touch;
    }
    
    public boolean isHeadersAlreadyWrittenOnContinue() {
        return this.headersAlreadyWrittenOnContinue;
    }
    
    public void setHeadersAlreadyWrittenOnContinue(final boolean headersAlreadyWrittenOnContinue) {
        this.headersAlreadyWrittenOnContinue = headersAlreadyWrittenOnContinue;
    }
    
    public boolean isDontWriteBodyBecauseExpectContinue() {
        return this.dontWriteBodyBecauseExpectContinue;
    }
    
    public void setDontWriteBodyBecauseExpectContinue(final boolean dontWriteBodyBecauseExpectContinue) {
        this.dontWriteBodyBecauseExpectContinue = dontWriteBodyBecauseExpectContinue;
    }
    
    public boolean isConnectAllowed() {
        return this.allowConnect;
    }
    
    public void setConnectAllowed(final boolean allowConnect) {
        this.allowConnect = allowConnect;
    }
    
    public void attachChannel(final Channel channel, final boolean reuseChannel) {
        if (this.isDone()) {
            Channels.silentlyCloseChannel(channel);
        }
        this.channel = channel;
        this.reuseChannel = reuseChannel;
    }
    
    public Channel channel() {
        return this.channel;
    }
    
    public boolean isReuseChannel() {
        return this.reuseChannel;
    }
    
    public void setReuseChannel(final boolean reuseChannel) {
        this.reuseChannel = reuseChannel;
    }
    
    public boolean incrementRetryAndCheck() {
        return this.maxRetry > 0 && NettyResponseFuture.CURRENT_RETRY_UPDATER.incrementAndGet(this) <= this.maxRetry;
    }
    
    public boolean isReplayPossible() {
        return !this.isDone() && (!Channels.isChannelActive(this.channel) || this.getUri().getScheme().equalsIgnoreCase("https")) && this.inAuth == 0 && this.inProxyAuth == 0;
    }
    
    public long getStart() {
        return this.start;
    }
    
    public Object getPartitionKey() {
        return this.connectionPoolPartitioning.getPartitionKey(this.targetRequest.getUri(), this.targetRequest.getVirtualHost(), this.proxyServer);
    }
    
    public void acquirePartitionLockLazily() throws IOException {
        if (this.connectionSemaphore == null || this.partitionKeyLock != null) {
            return;
        }
        final Object partitionKey = this.getPartitionKey();
        this.connectionSemaphore.acquireChannelLock(partitionKey);
        final Object prevKey = NettyResponseFuture.PARTITION_KEY_LOCK_FIELD.getAndSet(this, partitionKey);
        if (prevKey != null) {
            this.connectionSemaphore.releaseChannelLock(prevKey);
            this.releasePartitionKeyLock();
            throw new IllegalStateException("Trying to acquire partition lock concurrently. Please report.");
        }
        if (this.isDone()) {
            this.releasePartitionKeyLock();
        }
    }
    
    public Realm getRealm() {
        return this.realm;
    }
    
    public void setRealm(final Realm realm) {
        this.realm = realm;
    }
    
    public Realm getProxyRealm() {
        return this.proxyRealm;
    }
    
    public void setProxyRealm(final Realm proxyRealm) {
        this.proxyRealm = proxyRealm;
    }
    
    @Override
    public String toString() {
        return "NettyResponseFuture{currentRetry=" + this.currentRetry + ",\n\tisDone=" + this.isDone + ",\n\tisCancelled=" + this.isCancelled + ",\n\tasyncHandler=" + this.asyncHandler + ",\n\tnettyRequest=" + this.nettyRequest + ",\n\tfuture=" + this.future + ",\n\turi=" + this.getUri() + ",\n\tkeepAlive=" + this.keepAlive + ",\n\tredirectCount=" + this.redirectCount + ",\n\ttimeoutsHolder=" + NettyResponseFuture.TIMEOUTS_HOLDER_FIELD.get(this) + ",\n\tinAuth=" + this.inAuth + ",\n\ttouch=" + this.touch + '}';
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyResponseFuture.class);
        REDIRECT_COUNT_UPDATER = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "redirectCount");
        CURRENT_RETRY_UPDATER = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "currentRetry");
        IS_DONE_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "isDone");
        IS_CANCELLED_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "isCancelled");
        IN_AUTH_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "inAuth");
        IN_PROXY_AUTH_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "inProxyAuth");
        CONTENT_PROCESSED_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "contentProcessed");
        ON_THROWABLE_CALLED_FIELD = AtomicIntegerFieldUpdater.newUpdater(NettyResponseFuture.class, "onThrowableCalled");
        TIMEOUTS_HOLDER_FIELD = AtomicReferenceFieldUpdater.newUpdater(NettyResponseFuture.class, TimeoutsHolder.class, "timeoutsHolder");
        PARTITION_KEY_LOCK_FIELD = AtomicReferenceFieldUpdater.newUpdater(NettyResponseFuture.class, Object.class, "partitionKeyLock");
    }
}
