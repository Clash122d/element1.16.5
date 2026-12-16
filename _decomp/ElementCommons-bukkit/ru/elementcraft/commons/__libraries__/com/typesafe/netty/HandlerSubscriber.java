// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.netty;

import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Future;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.util.concurrent.EventExecutor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import io.netty.channel.ChannelDuplexHandler;

public class HandlerSubscriber<T> extends ChannelDuplexHandler implements Subscriber<T>
{
    static final long DEFAULT_LOW_WATERMARK = 4L;
    static final long DEFAULT_HIGH_WATERMARK = 16L;
    private final EventExecutor executor;
    private final long demandLowWatermark;
    private final long demandHighWatermark;
    private final AtomicBoolean hasSubscription;
    private volatile Subscription subscription;
    private volatile ChannelHandlerContext ctx;
    private State state;
    private long outstandingDemand;
    private ChannelFuture lastWriteFuture;
    
    public HandlerSubscriber(final EventExecutor executor, final long demandLowWatermark, final long demandHighWatermark) {
        this.hasSubscription = new AtomicBoolean();
        this.state = State.NO_SUBSCRIPTION_OR_CONTEXT;
        this.outstandingDemand = 0L;
        this.executor = executor;
        this.demandLowWatermark = demandLowWatermark;
        this.demandHighWatermark = demandHighWatermark;
    }
    
    public HandlerSubscriber(final EventExecutor executor) {
        this(executor, 4L, 16L);
    }
    
    protected void error(final Throwable error) {
        this.doClose();
    }
    
    protected void complete() {
        this.doClose();
    }
    
    public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
        this.verifyRegisteredWithRightExecutor(ctx);
        switch (this.state) {
            case NO_SUBSCRIPTION_OR_CONTEXT: {
                this.ctx = ctx;
                this.state = State.NO_SUBSCRIPTION;
                break;
            }
            case NO_CONTEXT: {
                this.ctx = ctx;
                this.maybeStart();
                break;
            }
            case COMPLETE: {
                this.state = State.COMPLETE;
                ctx.close();
                break;
            }
            default: {
                throw new IllegalStateException("This handler must only be added to a pipeline once " + this.state);
            }
        }
    }
    
    public void channelRegistered(final ChannelHandlerContext ctx) throws Exception {
        this.verifyRegisteredWithRightExecutor(ctx);
        ctx.fireChannelRegistered();
    }
    
    private void verifyRegisteredWithRightExecutor(final ChannelHandlerContext ctx) {
        if (ctx.channel().isRegistered() && !this.executor.inEventLoop()) {
            throw new IllegalArgumentException("Channel handler MUST be registered with the same EventExecutor that it is created with.");
        }
    }
    
    public void channelWritabilityChanged(final ChannelHandlerContext ctx) throws Exception {
        this.maybeRequestMore();
        ctx.fireChannelWritabilityChanged();
    }
    
    public void channelActive(final ChannelHandlerContext ctx) throws Exception {
        if (this.state == State.INACTIVE) {
            this.state = State.RUNNING;
            this.maybeRequestMore();
        }
        ctx.fireChannelActive();
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
        this.cancel();
        ctx.fireChannelInactive();
    }
    
    public void handlerRemoved(final ChannelHandlerContext ctx) throws Exception {
        this.cancel();
    }
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) throws Exception {
        this.cancel();
        ctx.fireExceptionCaught(cause);
    }
    
    private void cancel() {
        switch (this.state) {
            case NO_SUBSCRIPTION: {
                this.state = State.CANCELLED;
                break;
            }
            case RUNNING:
            case INACTIVE: {
                this.subscription.cancel();
                this.state = State.CANCELLED;
                break;
            }
        }
    }
    
    public void onSubscribe(final Subscription subscription) {
        if (subscription == null) {
            throw new NullPointerException("Null subscription");
        }
        if (!this.hasSubscription.compareAndSet(false, true)) {
            subscription.cancel();
        }
        else {
            this.subscription = subscription;
            this.executor.execute((Runnable)new Runnable() {
                @Override
                public void run() {
                    HandlerSubscriber.this.provideSubscription();
                }
            });
        }
    }
    
    private void provideSubscription() {
        switch (this.state) {
            case NO_SUBSCRIPTION_OR_CONTEXT: {
                this.state = State.NO_CONTEXT;
                break;
            }
            case NO_SUBSCRIPTION: {
                this.maybeStart();
                break;
            }
            case CANCELLED: {
                this.subscription.cancel();
                break;
            }
        }
    }
    
    private void maybeStart() {
        if (this.ctx.channel().isActive()) {
            this.state = State.RUNNING;
            this.maybeRequestMore();
        }
        else {
            this.state = State.INACTIVE;
        }
    }
    
    public void onNext(final T t) {
        (this.lastWriteFuture = this.ctx.writeAndFlush((Object)t)).addListener((GenericFutureListener)new ChannelFutureListener() {
            public void operationComplete(final ChannelFuture future) throws Exception {
                HandlerSubscriber.this.outstandingDemand--;
                HandlerSubscriber.this.maybeRequestMore();
            }
        });
    }
    
    public void onError(final Throwable error) {
        if (error == null) {
            throw new NullPointerException("Null error published");
        }
        this.error(error);
    }
    
    public void onComplete() {
        if (this.lastWriteFuture == null) {
            this.complete();
        }
        else {
            this.lastWriteFuture.addListener((GenericFutureListener)new ChannelFutureListener() {
                public void operationComplete(final ChannelFuture channelFuture) throws Exception {
                    HandlerSubscriber.this.complete();
                }
            });
        }
    }
    
    private void doClose() {
        this.executor.execute((Runnable)new Runnable() {
            @Override
            public void run() {
                switch (HandlerSubscriber.this.state) {
                    case NO_SUBSCRIPTION:
                    case RUNNING:
                    case INACTIVE: {
                        HandlerSubscriber.this.ctx.close();
                        HandlerSubscriber.this.state = State.COMPLETE;
                        break;
                    }
                }
            }
        });
    }
    
    private void maybeRequestMore() {
        if (this.outstandingDemand <= this.demandLowWatermark && this.ctx.channel().isWritable()) {
            final long toRequest = this.demandHighWatermark - this.outstandingDemand;
            this.outstandingDemand = this.demandHighWatermark;
            this.subscription.request(toRequest);
        }
    }
    
    enum State
    {
        NO_SUBSCRIPTION_OR_CONTEXT, 
        NO_SUBSCRIPTION, 
        NO_CONTEXT, 
        INACTIVE, 
        RUNNING, 
        CANCELLED, 
        COMPLETE;
    }
}
