// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import io.netty.channel.ChannelMetadata;
import io.netty.channel.EventLoop;
import io.netty.channel.ChannelOutboundBuffer;
import java.net.SocketAddress;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.AbstractChannel;

public class EmptyChannel extends AbstractChannel
{
    private final ChannelConfig config;
    
    public EmptyChannel(final Channel parent) {
        super(parent);
        this.config = (ChannelConfig)new DefaultChannelConfig((Channel)this);
    }
    
    public ChannelConfig config() {
        this.config.setAutoRead(true);
        return this.config;
    }
    
    protected void doBeginRead() throws Exception {
    }
    
    protected void doBind(final SocketAddress arg0) throws Exception {
    }
    
    protected void doClose() throws Exception {
    }
    
    protected void doDisconnect() throws Exception {
    }
    
    protected void doWrite(final ChannelOutboundBuffer arg0) throws Exception {
    }
    
    public boolean isActive() {
        return false;
    }
    
    protected boolean isCompatible(final EventLoop arg0) {
        return true;
    }
    
    public boolean isOpen() {
        return false;
    }
    
    protected SocketAddress localAddress0() {
        return null;
    }
    
    public ChannelMetadata metadata() {
        return new ChannelMetadata(true);
    }
    
    protected AbstractChannel.AbstractUnsafe newUnsafe() {
        return null;
    }
    
    protected SocketAddress remoteAddress0() {
        return null;
    }
}
