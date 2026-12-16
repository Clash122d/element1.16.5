// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.netty;

import io.netty.util.ReferenceCountUtil;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.LinkedList;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Queue;
import io.netty.util.internal.TypeParameterMatcher;
import io.netty.util.concurrent.EventExecutor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import io.netty.channel.ChannelDuplexHandler;

public class HandlerPublisher<T> extends ChannelDuplexHandler implements Publisher<T>
{
    private final EventExecutor executor;
    private final TypeParameterMatcher matcher;
    private final Queue<Object> buffer;
    private final AtomicBoolean hasSubscriber;
    private State state;
    private volatile Subscriber<? super T> subscriber;
    private ChannelHandlerContext ctx;
    private long outstandingDemand;
    private Throwable noSubscriberError;
    private static final Object COMPLETE;
    
    public HandlerPublisher(final EventExecutor executor, final Class<? extends T> subscriberMessageType) {
        this.buffer = new LinkedList<Object>();
        this.hasSubscriber = new AtomicBoolean();
        this.state = State.NO_SUBSCRIBER_OR_CONTEXT;
        this.outstandingDemand = 0L;
        this.executor = executor;
        this.matcher = TypeParameterMatcher.get((Class)subscriberMessageType);
    }
    
    protected boolean acceptInboundMessage(final Object msg) throws Exception {
        return this.matcher.match(msg);
    }
    
    protected void cancelled() {
        this.ctx.close();
    }
    
    protected void requestDemand() {
        this.ctx.read();
    }
    
    public void subscribe(final Subscriber<? super T> subscriber) {
        if (subscriber == null) {
            throw new NullPointerException("Null subscriber");
        }
        if (!this.hasSubscriber.compareAndSet(false, true)) {
            subscriber.onSubscribe(new Subscription() {
                @Override
                public void request(final long n) {
                }
                
                @Override
                public void cancel() {
                }
            });
            subscriber.onError(new IllegalStateException("This publisher only supports one subscriber"));
        }
        else {
            this.executor.execute((Runnable)new Runnable() {
                @Override
                public void run() {
                    HandlerPublisher.this.provideSubscriber(subscriber);
                }
            });
        }
    }
    
    private void provideSubscriber(final Subscriber<? super T> subscriber) {
        this.subscriber = subscriber;
        switch (this.state) {
            case NO_SUBSCRIBER_OR_CONTEXT: {
                this.state = State.NO_CONTEXT;
                break;
            }
            case NO_SUBSCRIBER: {
                if (this.buffer.isEmpty()) {
                    this.state = State.IDLE;
                }
                else {
                    this.state = State.BUFFERING;
                }
                subscriber.onSubscribe(new ChannelSubscription());
                break;
            }
            case DRAINING: {
                subscriber.onSubscribe(new ChannelSubscription());
                break;
            }
            case NO_SUBSCRIBER_ERROR: {
                this.cleanup();
                this.state = State.DONE;
                subscriber.onSubscribe(new ChannelSubscription());
                subscriber.onError(this.noSubscriberError);
                break;
            }
        }
    }
    
    public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
        if (ctx.channel().isRegistered()) {
            this.provideChannelContext(ctx);
        }
    }
    
    public void channelRegistered(final ChannelHandlerContext ctx) throws Exception {
        this.provideChannelContext(ctx);
        ctx.fireChannelRegistered();
    }
    
    private void provideChannelContext(final ChannelHandlerContext ctx) {
        switch (this.state) {
            case NO_SUBSCRIBER_OR_CONTEXT: {
                this.verifyRegisteredWithRightExecutor(ctx);
                this.ctx = ctx;
                this.state = State.NO_SUBSCRIBER;
                break;
            }
            case NO_CONTEXT: {
                this.verifyRegisteredWithRightExecutor(ctx);
                this.ctx = ctx;
                this.state = State.IDLE;
                this.subscriber.onSubscribe(new ChannelSubscription());
                break;
            }
        }
    }
    
    private void verifyRegisteredWithRightExecutor(final ChannelHandlerContext ctx) {
        if (!this.executor.inEventLoop()) {
            throw new IllegalArgumentException("Channel handler MUST be registered with the same EventExecutor that it is created with.");
        }
    }
    
    public void channelActive(final ChannelHandlerContext ctx) throws Exception {
        if (this.state == State.DEMANDING) {
            this.requestDemand();
        }
        ctx.fireChannelActive();
    }
    
    private void receivedDemand(final long demand) {
        switch (this.state) {
            case DRAINING:
            case BUFFERING: {
                if (this.addDemand(demand)) {
                    this.flushBuffer();
                    break;
                }
                break;
            }
            case DEMANDING: {
                this.addDemand(demand);
                break;
            }
            case IDLE: {
                if (this.addDemand(demand)) {
                    this.state = State.DEMANDING;
                    this.requestDemand();
                    break;
                }
                break;
            }
        }
    }
    
    private boolean addDemand(final long demand) {
        if (demand <= 0L) {
            this.illegalDemand();
            return false;
        }
        if (this.outstandingDemand < Long.MAX_VALUE) {
            this.outstandingDemand += demand;
            if (this.outstandingDemand < 0L) {
                this.outstandingDemand = Long.MAX_VALUE;
            }
        }
        return true;
    }
    
    private void illegalDemand() {
        this.cleanup();
        this.subscriber.onError(new IllegalArgumentException("Request for 0 or negative elements in violation of Section 3.9 of the Reactive Streams specification"));
        this.ctx.close();
        this.state = State.DONE;
    }
    
    private void flushBuffer() {
        while (!this.buffer.isEmpty() && (this.outstandingDemand > 0L || this.outstandingDemand == Long.MAX_VALUE)) {
            this.publishMessage(this.buffer.remove());
        }
        if (this.buffer.isEmpty()) {
            if (this.outstandingDemand > 0L) {
                if (this.state == State.BUFFERING) {
                    this.state = State.DEMANDING;
                }
                this.requestDemand();
            }
            else if (this.state == State.BUFFERING) {
                this.state = State.IDLE;
            }
        }
    }
    
    private void receivedCancel() {
        switch (this.state) {
            case BUFFERING:
            case DEMANDING:
            case IDLE: {
                this.cancelled();
            }
            case DRAINING: {
                this.state = State.DONE;
                break;
            }
        }
        this.cleanup();
        this.subscriber = null;
    }
    
    public void channelRead(final ChannelHandlerContext ctx, final Object message) throws Exception {
        if (this.acceptInboundMessage(message)) {
            switch (this.state) {
                case IDLE: {
                    this.buffer.add(message);
                    this.state = State.BUFFERING;
                    break;
                }
                case NO_SUBSCRIBER:
                case BUFFERING: {
                    this.buffer.add(message);
                    break;
                }
                case DEMANDING: {
                    this.publishMessage(message);
                    break;
                }
                case DRAINING:
                case DONE: {
                    ReferenceCountUtil.release(message);
                    break;
                }
                case NO_SUBSCRIBER_OR_CONTEXT:
                case NO_CONTEXT: {
                    throw new IllegalStateException("Message received before added to the channel context");
                }
            }
        }
        else {
            ctx.fireChannelRead(message);
        }
    }
    
    private void publishMessage(final Object message) {
        if (HandlerPublisher.COMPLETE.equals(message)) {
            this.subscriber.onComplete();
            this.state = State.DONE;
        }
        else {
            final T next = (T)message;
            this.subscriber.onNext(next);
            if (this.outstandingDemand < Long.MAX_VALUE) {
                --this.outstandingDemand;
                if (this.outstandingDemand == 0L && this.state != State.DRAINING) {
                    if (this.buffer.isEmpty()) {
                        this.state = State.IDLE;
                    }
                    else {
                        this.state = State.BUFFERING;
                    }
                }
            }
        }
    }
    
    public void channelReadComplete(final ChannelHandlerContext ctx) throws Exception {
        if (this.state == State.DEMANDING) {
            this.requestDemand();
        }
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
        this.complete();
    }
    
    public void handlerRemoved(final ChannelHandlerContext ctx) throws Exception {
        this.complete();
    }
    
    private void complete() {
        switch (this.state) {
            case NO_SUBSCRIBER:
            case BUFFERING: {
                this.buffer.add(HandlerPublisher.COMPLETE);
                this.state = State.DRAINING;
                break;
            }
            case DEMANDING:
            case IDLE: {
                this.subscriber.onComplete();
                this.state = State.DONE;
                break;
            }
        }
    }
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) throws Exception {
        switch (this.state) {
            case NO_SUBSCRIBER: {
                this.noSubscriberError = cause;
                this.state = State.NO_SUBSCRIBER_ERROR;
                this.cleanup();
                break;
            }
            case DRAINING:
            case BUFFERING:
            case DEMANDING:
            case IDLE: {
                this.state = State.DONE;
                this.cleanup();
                this.subscriber.onError(cause);
                break;
            }
        }
    }
    
    private void cleanup() {
        while (!this.buffer.isEmpty()) {
            ReferenceCountUtil.release(this.buffer.remove());
        }
    }
    
    static {
        COMPLETE = new Object() {
            @Override
            public String toString() {
                return "COMPLETE";
            }
        };
    }
    
    enum State
    {
        NO_SUBSCRIBER_OR_CONTEXT, 
        NO_CONTEXT, 
        NO_SUBSCRIBER, 
        NO_SUBSCRIBER_ERROR, 
        IDLE, 
        BUFFERING, 
        DEMANDING, 
        DRAINING, 
        DONE;
    }
    
    private class ChannelSubscription implements Subscription
    {
        @Override
        public void request(final long demand) {
            HandlerPublisher.this.executor.execute((Runnable)new Runnable() {
                @Override
                public void run() {
                    HandlerPublisher.this.receivedDemand(demand);
                }
            });
        }
        
        @Override
        public void cancel() {
            HandlerPublisher.this.executor.execute((Runnable)new Runnable() {
                @Override
                public void run() {
                    HandlerPublisher.this.receivedCancel();
                }
            });
        }
    }
}
