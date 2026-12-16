// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import io.netty.channel.ChannelInboundInvoker;
import java.util.Iterator;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelOutboundInvoker;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;
import java.util.Map;
import java.util.Collections;
import java.util.List;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPipeline;

class FakePipeline implements ChannelPipeline
{
    static ChannelPipeline INSTANCE;
    private static ChannelFuture FUTURE;
    
    private FakePipeline() {
    }
    
    public ChannelPipeline addFirst(final String s, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addFirst(final EventExecutorGroup eventExecutorGroup, final String s, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addLast(final String s, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addLast(final EventExecutorGroup eventExecutorGroup, final String s, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addBefore(final String s, final String s1, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addBefore(final EventExecutorGroup eventExecutorGroup, final String s, final String s1, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addAfter(final String s, final String s1, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addAfter(final EventExecutorGroup eventExecutorGroup, final String s, final String s1, final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addFirst(final ChannelHandler... channelHandlers) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addFirst(final EventExecutorGroup eventExecutorGroup, final ChannelHandler... channelHandlers) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addLast(final ChannelHandler... channelHandlers) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline addLast(final EventExecutorGroup eventExecutorGroup, final ChannelHandler... channelHandlers) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline remove(final ChannelHandler channelHandler) {
        return (ChannelPipeline)this;
    }
    
    public ChannelHandler remove(final String s) {
        return null;
    }
    
    public <T extends ChannelHandler> T remove(final Class<T> aClass) {
        return null;
    }
    
    public ChannelHandler removeFirst() {
        return null;
    }
    
    public ChannelHandler removeLast() {
        return null;
    }
    
    public ChannelPipeline replace(final ChannelHandler channelHandler, final String s, final ChannelHandler channelHandler1) {
        return null;
    }
    
    public ChannelHandler replace(final String s, final String s1, final ChannelHandler channelHandler) {
        return null;
    }
    
    public <T extends ChannelHandler> T replace(final Class<T> aClass, final String s, final ChannelHandler channelHandler) {
        return null;
    }
    
    public ChannelHandler first() {
        return null;
    }
    
    public ChannelHandlerContext firstContext() {
        return null;
    }
    
    public ChannelHandler last() {
        return null;
    }
    
    public ChannelHandlerContext lastContext() {
        return null;
    }
    
    public ChannelHandler get(final String s) {
        return null;
    }
    
    public <T extends ChannelHandler> T get(final Class<T> aClass) {
        return null;
    }
    
    public ChannelHandlerContext context(final ChannelHandler channelHandler) {
        return null;
    }
    
    public ChannelHandlerContext context(final String s) {
        return null;
    }
    
    public ChannelHandlerContext context(final Class<? extends ChannelHandler> aClass) {
        return null;
    }
    
    public Channel channel() {
        return FakeChannel.INSTANCE;
    }
    
    public List<String> names() {
        return Collections.emptyList();
    }
    
    public Map<String, ChannelHandler> toMap() {
        return Collections.emptyMap();
    }
    
    public ChannelPipeline fireChannelRegistered() {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelUnregistered() {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelActive() {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelInactive() {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireExceptionCaught(final Throwable throwable) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireUserEventTriggered(final Object o) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelRead(final Object o) {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelReadComplete() {
        return (ChannelPipeline)this;
    }
    
    public ChannelPipeline fireChannelWritabilityChanged() {
        return (ChannelPipeline)this;
    }
    
    public ChannelFuture bind(final SocketAddress socketAddress) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final SocketAddress socketAddress1) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture disconnect() {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture close() {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture deregister() {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture bind(final SocketAddress socketAddress, final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final SocketAddress socketAddress1, final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture disconnect(final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture close(final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture deregister(final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelOutboundInvoker read() {
        return null;
    }
    
    public ChannelFuture write(final Object o) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture write(final Object o, final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelPipeline flush() {
        return (ChannelPipeline)this;
    }
    
    public ChannelFuture writeAndFlush(final Object o, final ChannelPromise channelPromise) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture writeAndFlush(final Object o) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelPromise newPromise() {
        return null;
    }
    
    public ChannelProgressivePromise newProgressivePromise() {
        return null;
    }
    
    public ChannelFuture newSucceededFuture() {
        return FakePipeline.FUTURE;
    }
    
    public ChannelFuture newFailedFuture(final Throwable throwable) {
        return FakePipeline.FUTURE;
    }
    
    public ChannelPromise voidPromise() {
        return null;
    }
    
    public Iterator<Map.Entry<String, ChannelHandler>> iterator() {
        return Collections.emptyIterator();
    }
    
    static {
        FakePipeline.INSTANCE = (ChannelPipeline)new FakePipeline();
        FakePipeline.FUTURE = (ChannelFuture)new FakeChannelFuture(FakeChannel.INSTANCE);
    }
}
