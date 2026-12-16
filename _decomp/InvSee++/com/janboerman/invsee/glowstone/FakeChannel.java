// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import io.netty.channel.ChannelOutboundInvoker;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import java.net.SocketAddress;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelFuture;
import io.netty.channel.Channel;

class FakeChannel implements Channel
{
    static final Channel INSTANCE;
    private final ChannelFuture future;
    
    FakeChannel() {
        this.future = (ChannelFuture)new FakeChannelFuture((Channel)this);
    }
    
    public ChannelId id() {
        throw new UnsupportedOperationException();
    }
    
    public EventLoop eventLoop() {
        throw new UnsupportedOperationException();
    }
    
    public Channel parent() {
        throw new UnsupportedOperationException();
    }
    
    public ChannelConfig config() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isOpen() {
        return true;
    }
    
    public boolean isRegistered() {
        return true;
    }
    
    public boolean isActive() {
        return true;
    }
    
    public ChannelMetadata metadata() {
        throw new UnsupportedOperationException();
    }
    
    public SocketAddress localAddress() {
        return FakeSocketAddress.INSTANCE;
    }
    
    public SocketAddress remoteAddress() {
        return FakeSocketAddress.INSTANCE;
    }
    
    public ChannelFuture closeFuture() {
        return this.future;
    }
    
    public boolean isWritable() {
        return false;
    }
    
    public long bytesBeforeUnwritable() {
        return 0L;
    }
    
    public long bytesBeforeWritable() {
        return 0L;
    }
    
    public Channel.Unsafe unsafe() {
        throw new UnsupportedOperationException();
    }
    
    public ChannelPipeline pipeline() {
        return FakePipeline.INSTANCE;
    }
    
    public ByteBufAllocator alloc() {
        return FakeByteBufAllocator.INSTANCE;
    }
    
    public ChannelFuture bind(final SocketAddress socketAddress) {
        return this.future;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress) {
        return this.future;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final SocketAddress socketAddress1) {
        return this.future;
    }
    
    public ChannelFuture disconnect() {
        return this.future;
    }
    
    public ChannelFuture close() {
        return this.future;
    }
    
    public ChannelFuture deregister() {
        return this.future;
    }
    
    public ChannelFuture bind(final SocketAddress socketAddress, final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture connect(final SocketAddress socketAddress, final SocketAddress socketAddress1, final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture disconnect(final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture close(final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture deregister(final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public Channel read() {
        throw new UnsupportedOperationException();
    }
    
    public ChannelFuture write(final Object o) {
        return this.future;
    }
    
    public ChannelFuture write(final Object o, final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public Channel flush() {
        return (Channel)this;
    }
    
    public ChannelFuture writeAndFlush(final Object o, final ChannelPromise channelPromise) {
        return this.future;
    }
    
    public ChannelFuture writeAndFlush(final Object o) {
        return this.future;
    }
    
    public ChannelPromise newPromise() {
        throw new UnsupportedOperationException();
    }
    
    public ChannelProgressivePromise newProgressivePromise() {
        throw new UnsupportedOperationException();
    }
    
    public ChannelFuture newSucceededFuture() {
        return this.future;
    }
    
    public ChannelFuture newFailedFuture(final Throwable throwable) {
        return this.future;
    }
    
    public ChannelPromise voidPromise() {
        throw new UnsupportedOperationException();
    }
    
    public <T> Attribute<T> attr(final AttributeKey<T> attributeKey) {
        throw new UnsupportedOperationException();
    }
    
    public <T> boolean hasAttr(final AttributeKey<T> attributeKey) {
        return false;
    }
    
    public int compareTo(final Channel o) {
        throw new UnsupportedOperationException();
    }
    
    static {
        INSTANCE = (Channel)new FakeChannel();
    }
}
