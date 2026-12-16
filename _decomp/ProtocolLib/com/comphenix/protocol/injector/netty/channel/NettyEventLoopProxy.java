// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelFuture;
import io.netty.channel.Channel;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.Collection;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.concurrent.EventExecutor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ProgressivePromise;
import io.netty.util.concurrent.Promise;
import io.netty.channel.EventLoopGroup;
import java.util.concurrent.Callable;
import io.netty.channel.EventLoop;

final class NettyEventLoopProxy implements EventLoop
{
    private static final Callable<?> EMPTY_CALLABLE;
    private static final Runnable EMPTY_RUNNABLE;
    private final EventLoop delegate;
    private final NettyChannelInjector injector;
    
    public NettyEventLoopProxy(final EventLoop delegate, final NettyChannelInjector injector) {
        this.delegate = delegate;
        this.injector = injector;
    }
    
    private Runnable proxyRunnable(final Runnable original) {
        final Runnable proxied = this.injector.processOutbound(original);
        if (proxied != null && proxied == original) {
            return () -> {
                this.injector.processedPackets.set(Boolean.TRUE);
                original.run();
                return;
            };
        }
        return proxied;
    }
    
    private <T> Callable<T> proxyCallable(final Callable<T> original) {
        final Callable<T> proxied = this.injector.processOutbound(original);
        if (proxied != null && proxied == original) {
            return (Callable<T>)(() -> {
                this.injector.processedPackets.set(Boolean.TRUE);
                return proxied.call();
            });
        }
        return proxied;
    }
    
    public EventLoopGroup parent() {
        return this.delegate.parent();
    }
    
    public EventLoop next() {
        return this.delegate.next();
    }
    
    public boolean inEventLoop() {
        return this.delegate.inEventLoop();
    }
    
    public boolean inEventLoop(final Thread thread) {
        return this.delegate.inEventLoop(thread);
    }
    
    public <V> Promise<V> newPromise() {
        return (Promise<V>)this.delegate.newPromise();
    }
    
    public <V> ProgressivePromise<V> newProgressivePromise() {
        return (ProgressivePromise<V>)this.delegate.newProgressivePromise();
    }
    
    public <V> Future<V> newSucceededFuture(final V result) {
        return (Future<V>)this.delegate.newSucceededFuture((Object)result);
    }
    
    public <V> Future<V> newFailedFuture(final Throwable cause) {
        return (Future<V>)this.delegate.newFailedFuture(cause);
    }
    
    public boolean isShuttingDown() {
        return this.delegate.isShuttingDown();
    }
    
    public Future<?> shutdownGracefully() {
        return (Future<?>)this.delegate.shutdownGracefully();
    }
    
    public Future<?> shutdownGracefully(final long quietPeriod, final long timeout, final TimeUnit unit) {
        return (Future<?>)this.delegate.shutdownGracefully(quietPeriod, timeout, unit);
    }
    
    public Future<?> terminationFuture() {
        return (Future<?>)this.delegate.terminationFuture();
    }
    
    @Deprecated
    public void shutdown() {
        this.delegate.shutdown();
    }
    
    @Deprecated
    public List<Runnable> shutdownNow() {
        return this.delegate.shutdownNow();
    }
    
    public Iterator<EventExecutor> iterator() {
        return this.delegate.iterator();
    }
    
    public Future<?> submit(final Runnable task) {
        final Runnable proxied = this.proxyRunnable(task);
        return (Future<?>)this.delegate.submit((proxied == null) ? NettyEventLoopProxy.EMPTY_RUNNABLE : proxied);
    }
    
    public <T> Future<T> submit(final Runnable task, final T result) {
        final Runnable proxied = this.proxyRunnable(task);
        return (Future<T>)this.delegate.submit((proxied == null) ? NettyEventLoopProxy.EMPTY_RUNNABLE : proxied, (Object)result);
    }
    
    public <T> Future<T> submit(final Callable<T> task) {
        final Callable<T> proxied = this.proxyCallable(task);
        return (Future<T>)this.delegate.submit((Callable)((proxied == null) ? NettyEventLoopProxy.EMPTY_CALLABLE : proxied));
    }
    
    public ScheduledFuture<?> schedule(final Runnable command, final long delay, final TimeUnit unit) {
        final Runnable proxied = this.proxyRunnable(command);
        return (ScheduledFuture<?>)this.delegate.schedule((proxied == null) ? NettyEventLoopProxy.EMPTY_RUNNABLE : proxied, delay, unit);
    }
    
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long delay, final TimeUnit unit) {
        final Callable<V> proxied = this.proxyCallable(callable);
        return (ScheduledFuture<V>)this.delegate.schedule((Callable)((callable == null) ? NettyEventLoopProxy.EMPTY_CALLABLE : proxied), delay, unit);
    }
    
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable command, final long initialDelay, final long period, final TimeUnit unit) {
        final Runnable proxied = this.proxyRunnable(command);
        return (ScheduledFuture<?>)this.delegate.scheduleAtFixedRate((proxied == null) ? NettyEventLoopProxy.EMPTY_RUNNABLE : proxied, initialDelay, period, unit);
    }
    
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable command, final long initialDelay, final long delay, final TimeUnit unit) {
        final Runnable proxied = this.proxyRunnable(command);
        return (ScheduledFuture<?>)this.delegate.scheduleWithFixedDelay((proxied == null) ? NettyEventLoopProxy.EMPTY_RUNNABLE : proxied, initialDelay, delay, unit);
    }
    
    public boolean isShutdown() {
        return this.delegate.isShutdown();
    }
    
    public boolean isTerminated() {
        return this.delegate.isTerminated();
    }
    
    public boolean awaitTermination(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate.awaitTermination(timeout, unit);
    }
    
    public <T> List<java.util.concurrent.Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return this.delegate.invokeAll((Collection)tasks);
    }
    
    public <T> List<java.util.concurrent.Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate.invokeAll((Collection)tasks, timeout, unit);
    }
    
    public <T> T invokeAny(final Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        return (T)this.delegate.invokeAny((Collection)tasks);
    }
    
    public <T> T invokeAny(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T)this.delegate.invokeAny((Collection)tasks, timeout, unit);
    }
    
    public void execute(final Runnable command) {
        final Runnable proxied = this.proxyRunnable(command);
        if (proxied != null) {
            this.delegate.execute(proxied);
        }
    }
    
    public void forEach(final Consumer<? super EventExecutor> action) {
        this.delegate.forEach((Consumer)action);
    }
    
    public Spliterator<EventExecutor> spliterator() {
        return this.delegate.spliterator();
    }
    
    public ChannelFuture register(final Channel channel) {
        return this.delegate.register(channel);
    }
    
    public ChannelFuture register(final Channel channel, final ChannelPromise promise) {
        return this.delegate.register(channel, promise);
    }
    
    static {
        EMPTY_CALLABLE = (() -> null);
        EMPTY_RUNNABLE = (() -> {});
    }
}
