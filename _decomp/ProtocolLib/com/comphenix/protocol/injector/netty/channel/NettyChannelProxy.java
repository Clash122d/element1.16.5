// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import java.util.function.Consumer;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.jetbrains.annotations.NotNull;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelFuture;
import java.net.SocketAddress;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.Channel;

final class NettyChannelProxy implements Channel
{
    private final Channel delegate;
    private final EventLoop eventLoop;
    private final NettyChannelInjector injector;
    
    public NettyChannelProxy(final Channel delegate, final EventLoop eventLoop, final NettyChannelInjector injector) {
        this.delegate = delegate;
        this.eventLoop = eventLoop;
        this.injector = injector;
    }
    
    public EventLoop eventLoop() {
        return this.eventLoop;
    }
    
    public Channel parent() {
        return this.delegate.parent();
    }
    
    public ChannelConfig config() {
        return this.delegate.config();
    }
    
    public boolean isOpen() {
        return this.delegate.isOpen();
    }
    
    public boolean isRegistered() {
        return this.delegate.isRegistered();
    }
    
    public boolean isActive() {
        return this.delegate.isActive();
    }
    
    public ChannelMetadata metadata() {
        return this.delegate.metadata();
    }
    
    public SocketAddress localAddress() {
        return this.delegate.localAddress();
    }
    
    public SocketAddress remoteAddress() {
        return this.delegate.remoteAddress();
    }
    
    public ChannelFuture closeFuture() {
        return this.delegate.closeFuture();
    }
    
    public boolean isWritable() {
        return this.delegate.isWritable();
    }
    
    public Channel.Unsafe unsafe() {
        return this.delegate.unsafe();
    }
    
    public ChannelPipeline pipeline() {
        return this.delegate.pipeline();
    }
    
    public ByteBufAllocator alloc() {
        return this.delegate.alloc();
    }
    
    public ChannelPromise newPromise() {
        return this.delegate.newPromise();
    }
    
    public ChannelProgressivePromise newProgressivePromise() {
        return this.delegate.newProgressivePromise();
    }
    
    public ChannelFuture newSucceededFuture() {
        return this.delegate.newSucceededFuture();
    }
    
    public ChannelFuture newFailedFuture(final Throwable cause) {
        return this.delegate.newFailedFuture(cause);
    }
    
    public ChannelPromise voidPromise() {
        return this.delegate.voidPromise();
    }
    
    public ChannelFuture bind(final SocketAddress localAddress) {
        return this.delegate.bind(localAddress);
    }
    
    public ChannelFuture connect(final SocketAddress remoteAddress) {
        return this.delegate.connect(remoteAddress);
    }
    
    public ChannelFuture connect(final SocketAddress remoteAddress, final SocketAddress localAddress) {
        return this.delegate.connect(remoteAddress, localAddress);
    }
    
    public ChannelFuture disconnect() {
        return this.delegate.disconnect();
    }
    
    public ChannelFuture close() {
        return this.delegate.close();
    }
    
    public ChannelFuture deregister() {
        return this.delegate.deregister();
    }
    
    public ChannelFuture bind(final SocketAddress localAddress, final ChannelPromise promise) {
        return this.delegate.bind(localAddress, promise);
    }
    
    public ChannelFuture connect(final SocketAddress remoteAddress, final ChannelPromise promise) {
        return this.delegate.connect(remoteAddress, promise);
    }
    
    public ChannelFuture connect(final SocketAddress remoteAddress, final SocketAddress localAddress, final ChannelPromise promise) {
        return this.delegate.connect(remoteAddress, localAddress, promise);
    }
    
    public ChannelFuture disconnect(final ChannelPromise promise) {
        return this.delegate.disconnect(promise);
    }
    
    public ChannelFuture close(final ChannelPromise promise) {
        return this.delegate.close(promise);
    }
    
    public ChannelFuture deregister(final ChannelPromise promise) {
        return this.delegate.deregister(promise);
    }
    
    public Channel read() {
        return this.delegate.read();
    }
    
    public ChannelFuture write(final Object msg) {
        return this.write(msg, this.newPromise());
    }
    
    public ChannelFuture write(final Object msg, final ChannelPromise promise) {
        if (this.isPacketEventCallNeeded(msg)) {
            this.processPacketOutbound(msg, packet -> this.delegate.write(packet, promise));
            return (ChannelFuture)promise;
        }
        return this.delegate.write(msg, promise);
    }
    
    public Channel flush() {
        return this.delegate.flush();
    }
    
    public ChannelFuture writeAndFlush(final Object msg, final ChannelPromise promise) {
        if (this.isPacketEventCallNeeded(msg)) {
            this.processPacketOutbound(msg, packet -> this.delegate.writeAndFlush(packet, promise));
            return (ChannelFuture)promise;
        }
        return this.delegate.writeAndFlush(msg, promise);
    }
    
    public ChannelFuture writeAndFlush(final Object msg) {
        return this.writeAndFlush(msg, this.newPromise());
    }
    
    public <T> Attribute<T> attr(final AttributeKey<T> key) {
        return (Attribute<T>)this.delegate.attr((AttributeKey)key);
    }
    
    public int compareTo(@NotNull final Channel o) {
        return this.delegate.compareTo((Object)o);
    }
    
    private boolean isPacketEventCallNeeded(final Object msg) {
        if (!MinecraftReflection.isPacketClass(msg)) {
            return false;
        }
        final Boolean hasProcessedPacket = this.injector.processedPackets.get();
        if (hasProcessedPacket == Boolean.TRUE) {
            this.injector.processedPackets.set(Boolean.FALSE);
            return false;
        }
        return true;
    }
    
    private void processPacketOutbound(final Object packet, final Consumer<Object> delegateActionHandler) {
        final Runnable action = this.injector.processOutbound(() -> delegateActionHandler.accept(packet));
        if (action != null) {
            action.run();
        }
    }
}
