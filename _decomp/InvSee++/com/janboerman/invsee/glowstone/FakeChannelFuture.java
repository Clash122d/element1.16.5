// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;

class FakeChannelFuture implements ChannelFuture
{
    private final Channel channel;
    
    FakeChannelFuture(final Channel channel) {
        this.channel = channel;
    }
    
    public Channel channel() {
        return this.channel;
    }
    
    public boolean isSuccess() {
        return true;
    }
    
    public boolean isCancellable() {
        return true;
    }
    
    public Throwable cause() {
        return null;
    }
    
    public ChannelFuture addListener(final GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture addListeners(final GenericFutureListener<? extends Future<? super Void>>... genericFutureListeners) {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture removeListener(final GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture removeListeners(final GenericFutureListener<? extends Future<? super Void>>... genericFutureListeners) {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture sync() throws InterruptedException {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture syncUninterruptibly() {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture await() throws InterruptedException {
        return (ChannelFuture)this;
    }
    
    public ChannelFuture awaitUninterruptibly() {
        return (ChannelFuture)this;
    }
    
    public boolean await(final long l, final TimeUnit timeUnit) throws InterruptedException {
        return true;
    }
    
    public boolean await(final long l) throws InterruptedException {
        return true;
    }
    
    public boolean awaitUninterruptibly(final long l, final TimeUnit timeUnit) {
        return true;
    }
    
    public boolean awaitUninterruptibly(final long l) {
        return true;
    }
    
    public Void getNow() {
        return null;
    }
    
    public boolean cancel(final boolean b) {
        return true;
    }
    
    public boolean isCancelled() {
        return false;
    }
    
    public boolean isDone() {
        return true;
    }
    
    public Void get() throws InterruptedException, ExecutionException {
        return null;
    }
    
    public Void get(final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return null;
    }
    
    public boolean isVoid() {
        return true;
    }
}
