// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.manager;

import io.netty.channel.ChannelHandler;
import com.comphenix.protocol.error.Report;
import io.netty.channel.ChannelHandlerContext;
import com.comphenix.protocol.injector.netty.channel.InjectionFactory;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.error.ReportType;
import io.netty.channel.ChannelInboundHandlerAdapter;

final class InjectionChannelInboundHandler extends ChannelInboundHandlerAdapter
{
    private static final ReportType CANNOT_INJECT_CHANNEL;
    private final ErrorReporter errorReporter;
    private final InjectionFactory injectionFactory;
    
    public InjectionChannelInboundHandler(final ErrorReporter errorReporter, final InjectionFactory injectionFactory) {
        this.errorReporter = errorReporter;
        this.injectionFactory = injectionFactory;
    }
    
    public void channelActive(final ChannelHandlerContext ctx) {
        ctx.fireChannelActive();
        if (!this.injectionFactory.isClosed()) {
            try {
                this.injectionFactory.fromChannel(ctx.channel()).inject();
            }
            catch (final Exception exception) {
                this.errorReporter.reportDetailed(this, Report.newBuilder(InjectionChannelInboundHandler.CANNOT_INJECT_CHANNEL).messageParam(ctx.channel()).error(exception).build());
            }
        }
        ctx.channel().pipeline().remove((ChannelHandler)this);
    }
    
    public boolean isSharable() {
        return true;
    }
    
    static {
        CANNOT_INJECT_CHANNEL = new ReportType("Unable to inject incoming channel %s.");
    }
}
