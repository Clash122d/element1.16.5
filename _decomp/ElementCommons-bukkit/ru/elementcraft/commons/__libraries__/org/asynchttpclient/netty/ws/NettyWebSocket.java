// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.ws;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util.Utf8ByteBufCharsetDecoder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util.ByteBufUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import java.util.Iterator;
import java.util.ArrayList;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PongWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PingWebSocketFrame;
import io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.concurrent.Future;
import java.net.SocketAddress;
import java.util.concurrent.ConcurrentLinkedQueue;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketListener;
import java.util.Collection;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.channel.Channel;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocket;

public final class NettyWebSocket implements WebSocket
{
    private static final Logger LOGGER;
    protected final Channel channel;
    private final HttpHeaders upgradeHeaders;
    private final Collection<WebSocketListener> listeners;
    private FragmentedFrameType expectedFragmentedFrameType;
    private boolean ready;
    private List<WebSocketFrame> bufferedFrames;
    
    public NettyWebSocket(final Channel channel, final HttpHeaders upgradeHeaders) {
        this(channel, upgradeHeaders, new ConcurrentLinkedQueue<WebSocketListener>());
    }
    
    private NettyWebSocket(final Channel channel, final HttpHeaders upgradeHeaders, final Collection<WebSocketListener> listeners) {
        this.channel = channel;
        this.upgradeHeaders = upgradeHeaders;
        this.listeners = listeners;
    }
    
    @Override
    public HttpHeaders getUpgradeHeaders() {
        return this.upgradeHeaders;
    }
    
    @Override
    public SocketAddress getRemoteAddress() {
        return this.channel.remoteAddress();
    }
    
    @Override
    public SocketAddress getLocalAddress() {
        return this.channel.localAddress();
    }
    
    @Override
    public Future<Void> sendTextFrame(final String message) {
        return this.sendTextFrame(message, true, 0);
    }
    
    @Override
    public Future<Void> sendTextFrame(final String payload, final boolean finalFragment, final int rsv) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new TextWebSocketFrame(finalFragment, rsv, payload));
    }
    
    @Override
    public Future<Void> sendTextFrame(final ByteBuf payload, final boolean finalFragment, final int rsv) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new TextWebSocketFrame(finalFragment, rsv, payload));
    }
    
    @Override
    public Future<Void> sendBinaryFrame(final byte[] payload) {
        return this.sendBinaryFrame(payload, true, 0);
    }
    
    @Override
    public Future<Void> sendBinaryFrame(final byte[] payload, final boolean finalFragment, final int rsv) {
        return this.sendBinaryFrame(Unpooled.wrappedBuffer(payload), finalFragment, rsv);
    }
    
    @Override
    public Future<Void> sendBinaryFrame(final ByteBuf payload, final boolean finalFragment, final int rsv) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new BinaryWebSocketFrame(finalFragment, rsv, payload));
    }
    
    @Override
    public Future<Void> sendContinuationFrame(final String payload, final boolean finalFragment, final int rsv) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new ContinuationWebSocketFrame(finalFragment, rsv, payload));
    }
    
    @Override
    public Future<Void> sendContinuationFrame(final byte[] payload, final boolean finalFragment, final int rsv) {
        return this.sendContinuationFrame(Unpooled.wrappedBuffer(payload), finalFragment, rsv);
    }
    
    @Override
    public Future<Void> sendContinuationFrame(final ByteBuf payload, final boolean finalFragment, final int rsv) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new ContinuationWebSocketFrame(finalFragment, rsv, payload));
    }
    
    @Override
    public Future<Void> sendPingFrame() {
        return (Future<Void>)this.channel.writeAndFlush((Object)new PingWebSocketFrame());
    }
    
    @Override
    public Future<Void> sendPingFrame(final byte[] payload) {
        return this.sendPingFrame(Unpooled.wrappedBuffer(payload));
    }
    
    @Override
    public Future<Void> sendPingFrame(final ByteBuf payload) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new PingWebSocketFrame(payload));
    }
    
    @Override
    public Future<Void> sendPongFrame() {
        return (Future<Void>)this.channel.writeAndFlush((Object)new PongWebSocketFrame());
    }
    
    @Override
    public Future<Void> sendPongFrame(final byte[] payload) {
        return this.sendPongFrame(Unpooled.wrappedBuffer(payload));
    }
    
    @Override
    public Future<Void> sendPongFrame(final ByteBuf payload) {
        return (Future<Void>)this.channel.writeAndFlush((Object)new PongWebSocketFrame(Unpooled.wrappedBuffer(payload)));
    }
    
    @Override
    public Future<Void> sendCloseFrame() {
        return this.sendCloseFrame(1000, "normal closure");
    }
    
    @Override
    public Future<Void> sendCloseFrame(final int statusCode, final String reasonText) {
        if (this.channel.isOpen()) {
            return (Future<Void>)this.channel.writeAndFlush((Object)new CloseWebSocketFrame(statusCode, reasonText));
        }
        return (Future<Void>)ImmediateEventExecutor.INSTANCE.newSucceededFuture((Object)null);
    }
    
    @Override
    public boolean isOpen() {
        return this.channel.isOpen();
    }
    
    @Override
    public WebSocket addWebSocketListener(final WebSocketListener l) {
        this.listeners.add(l);
        return this;
    }
    
    @Override
    public WebSocket removeWebSocketListener(final WebSocketListener l) {
        this.listeners.remove(l);
        return this;
    }
    
    public boolean isReady() {
        return this.ready;
    }
    
    public void bufferFrame(final WebSocketFrame frame) {
        if (this.bufferedFrames == null) {
            this.bufferedFrames = new ArrayList<WebSocketFrame>(1);
        }
        frame.retain();
        this.bufferedFrames.add(frame);
    }
    
    private void releaseBufferedFrames() {
        if (this.bufferedFrames != null) {
            for (final WebSocketFrame frame : this.bufferedFrames) {
                frame.release();
            }
            this.bufferedFrames = null;
        }
    }
    
    public void processBufferedFrames() {
        this.ready = true;
        if (this.bufferedFrames != null) {
            try {
                for (final WebSocketFrame frame : this.bufferedFrames) {
                    this.handleFrame(frame);
                }
            }
            finally {
                this.releaseBufferedFrames();
            }
            this.bufferedFrames = null;
        }
    }
    
    public void handleFrame(final WebSocketFrame frame) {
        if (frame instanceof TextWebSocketFrame) {
            this.onTextFrame((TextWebSocketFrame)frame);
        }
        else if (frame instanceof BinaryWebSocketFrame) {
            this.onBinaryFrame((BinaryWebSocketFrame)frame);
        }
        else if (frame instanceof CloseWebSocketFrame) {
            Channels.setDiscard(this.channel);
            final CloseWebSocketFrame closeFrame = (CloseWebSocketFrame)frame;
            this.onClose(closeFrame.statusCode(), closeFrame.reasonText());
            Channels.silentlyCloseChannel(this.channel);
        }
        else if (frame instanceof PingWebSocketFrame) {
            this.onPingFrame((PingWebSocketFrame)frame);
        }
        else if (frame instanceof PongWebSocketFrame) {
            this.onPongFrame((PongWebSocketFrame)frame);
        }
        else if (frame instanceof ContinuationWebSocketFrame) {
            this.onContinuationFrame((ContinuationWebSocketFrame)frame);
        }
    }
    
    public void onError(final Throwable t) {
        try {
            for (final WebSocketListener listener : this.listeners) {
                try {
                    listener.onError(t);
                }
                catch (final Throwable t2) {
                    NettyWebSocket.LOGGER.error("WebSocketListener.onError crash", t2);
                }
            }
        }
        finally {
            this.releaseBufferedFrames();
        }
    }
    
    public void onClose(final int code, final String reason) {
        try {
            for (final WebSocketListener l : this.listeners) {
                try {
                    l.onClose(this, code, reason);
                }
                catch (final Throwable t) {
                    l.onError(t);
                }
            }
            this.listeners.clear();
        }
        finally {
            this.releaseBufferedFrames();
        }
    }
    
    @Override
    public String toString() {
        return "NettyWebSocket{channel=" + this.channel + '}';
    }
    
    private void onBinaryFrame(final BinaryWebSocketFrame frame) {
        if (this.expectedFragmentedFrameType == null && !frame.isFinalFragment()) {
            this.expectedFragmentedFrameType = FragmentedFrameType.BINARY;
        }
        this.onBinaryFrame0((WebSocketFrame)frame);
    }
    
    private void onBinaryFrame0(final WebSocketFrame frame) {
        final byte[] bytes = ByteBufUtils.byteBuf2Bytes(frame.content());
        for (final WebSocketListener listener : this.listeners) {
            listener.onBinaryFrame(bytes, frame.isFinalFragment(), frame.rsv());
        }
    }
    
    private void onTextFrame(final TextWebSocketFrame frame) {
        if (this.expectedFragmentedFrameType == null && !frame.isFinalFragment()) {
            this.expectedFragmentedFrameType = FragmentedFrameType.TEXT;
        }
        this.onTextFrame0((WebSocketFrame)frame);
    }
    
    private void onTextFrame0(final WebSocketFrame frame) {
        final String text = Utf8ByteBufCharsetDecoder.decodeUtf8(frame.content());
        frame.isFinalFragment();
        frame.rsv();
        for (final WebSocketListener listener : this.listeners) {
            listener.onTextFrame(text, frame.isFinalFragment(), frame.rsv());
        }
    }
    
    private void onContinuationFrame(final ContinuationWebSocketFrame frame) {
        if (this.expectedFragmentedFrameType == null) {
            NettyWebSocket.LOGGER.warn("Received continuation frame without an original text or binary frame, ignoring");
            return;
        }
        try {
            switch (this.expectedFragmentedFrameType) {
                case BINARY: {
                    this.onBinaryFrame0((WebSocketFrame)frame);
                    break;
                }
                case TEXT: {
                    this.onTextFrame0((WebSocketFrame)frame);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown FragmentedFrameType " + this.expectedFragmentedFrameType);
                }
            }
        }
        finally {
            if (frame.isFinalFragment()) {
                this.expectedFragmentedFrameType = null;
            }
        }
    }
    
    private void onPingFrame(final PingWebSocketFrame frame) {
        final byte[] bytes = ByteBufUtils.byteBuf2Bytes(frame.content());
        for (final WebSocketListener listener : this.listeners) {
            listener.onPingFrame(bytes);
        }
    }
    
    private void onPongFrame(final PongWebSocketFrame frame) {
        final byte[] bytes = ByteBufUtils.byteBuf2Bytes(frame.content());
        for (final WebSocketListener listener : this.listeners) {
            listener.onPongFrame(bytes);
        }
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyWebSocket.class);
    }
    
    private enum FragmentedFrameType
    {
        TEXT, 
        BINARY;
    }
}
