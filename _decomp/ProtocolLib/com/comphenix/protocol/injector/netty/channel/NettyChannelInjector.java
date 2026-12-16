// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import io.netty.util.concurrent.Future;
import java.util.concurrent.Callable;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import com.comphenix.protocol.ProtocolLogger;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.comphenix.protocol.events.PacketContainer;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.Bukkit;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.injector.netty.WirePacket;
import com.comphenix.protocol.error.Report;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoop;
import com.comphenix.protocol.utility.MinecraftVersion;
import io.netty.channel.ChannelHandler;
import com.comphenix.protocol.utility.MinecraftProtocolVersion;
import java.net.SocketAddress;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.entity.Player;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Set;
import com.comphenix.protocol.events.NetworkMarker;
import io.netty.channel.Channel;
import com.comphenix.protocol.injector.NetworkProcessor;
import com.comphenix.protocol.injector.ListenerManager;
import com.comphenix.protocol.error.ErrorReporter;
import io.netty.util.AttributeKey;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.Map;
import com.comphenix.protocol.error.ReportType;
import com.comphenix.protocol.injector.netty.Injector;

public class NettyChannelInjector implements Injector
{
    private static final String INBOUND_INTERCEPTOR_NAME = "protocol_lib_inbound_interceptor";
    private static final String INBOUND_PROTOCOL_GETTER_NAME = "protocol_lib_inbound_protocol_getter";
    private static final String WIRE_PACKET_ENCODER_NAME = "protocol_lib_wire_packet_encoder";
    private static final String[] NETTY_HANDLER_NAMES;
    private static final ReportType REPORT_CANNOT_SEND_PACKET;
    private static final ReportType REPORT_CANNOT_SEND_WRITE_PACKET;
    private static final ReportType REPORT_CANNOT_READ_PACKET;
    private static final ReportType REPORT_CANNOT_DISCONNECT;
    private static final WirePacketEncoder WIRE_PACKET_ENCODER;
    private static final Map<Class<?>, FieldAccessor> PACKET_ACCESSORS;
    private static final AttributeKey<Integer> PROTOCOL_VERSION;
    private static final AttributeKey<NettyChannelInjector> INJECTOR;
    private final ErrorReporter errorReporter;
    private final InjectionFactory injectionFactory;
    private final ListenerManager listenerManager;
    private final NetworkProcessor networkProcessor;
    private final PacketListenerInvoker listenerInvoker;
    private final Object networkManager;
    private final Channel channel;
    private final FieldAccessor channelField;
    private final Map<Object, NetworkMarker> savedMarkers;
    private final Set<Object> skippedPackets;
    protected final ThreadLocal<Boolean> processedPackets;
    private final AtomicBoolean closed;
    private volatile boolean injected;
    private String playerName;
    private Player player;
    private volatile InboundProtocolReader inboundProtocolReader;
    
    static NettyChannelInjector findInjector(final Channel channel) {
        return (NettyChannelInjector)channel.attr((AttributeKey)NettyChannelInjector.INJECTOR).get();
    }
    
    private static String getRandomKey() {
        return "ProtocolLib-" + ThreadLocalRandom.current().nextLong();
    }
    
    public NettyChannelInjector(final Player player, final Object networkManager, final Channel channel, final ListenerManager listenerManager, final InjectionFactory injector, final ErrorReporter errorReporter) {
        this.savedMarkers = new WeakHashMap<Object, NetworkMarker>(16, 0.9f);
        this.skippedPackets = ConcurrentHashMap.newKeySet();
        this.processedPackets = ThreadLocal.withInitial(() -> Boolean.FALSE);
        this.closed = new AtomicBoolean(false);
        this.injected = false;
        this.player = player;
        this.errorReporter = errorReporter;
        this.networkProcessor = new NetworkProcessor(errorReporter);
        this.listenerInvoker = new PacketListenerInvoker(networkManager);
        this.networkManager = networkManager;
        this.channel = channel;
        this.listenerManager = listenerManager;
        this.injectionFactory = injector;
        this.channel.attr((AttributeKey)NettyChannelInjector.INJECTOR).set((Object)this);
        final Field channelField = FuzzyReflection.fromObject(networkManager, true).getField(FuzzyFieldContract.newBuilder().typeExact(Channel.class).banModifier(8).build());
        this.channelField = Accessors.getFieldAccessor(channelField);
        this.channel.closeFuture().addListener(future -> this.close());
    }
    
    @Override
    public SocketAddress getAddress() {
        return this.channel.remoteAddress();
    }
    
    @Override
    public int getProtocolVersion() {
        final Integer protocolVersion = (Integer)this.channel.attr((AttributeKey)NettyChannelInjector.PROTOCOL_VERSION).get();
        return (protocolVersion == null) ? MinecraftProtocolVersion.getCurrentVersion() : protocolVersion;
    }
    
    @Override
    public void inject() {
        if (!this.channel.eventLoop().inEventLoop()) {
            this.channel.eventLoop().execute(this::inject);
            return;
        }
        if (this.closed.get() || !this.channel.isActive()) {
            return;
        }
        final Object networkManangerChannel = this.channelField.get(this.networkManager);
        if (!(networkManangerChannel instanceof NettyChannelProxy)) {
            final EventLoop proxyEventLoop = (EventLoop)new NettyEventLoopProxy(this.channel.eventLoop(), this);
            final Channel proxyChannel = (Channel)new NettyChannelProxy(this.channel, proxyEventLoop, this);
            this.channelField.set(this.networkManager, proxyChannel);
        }
        final ChannelPipeline pipeline = this.channel.pipeline();
        final String encoderName = (pipeline.get("outbound_config") != null) ? "outbound_config" : "encoder";
        final String decoderName = (pipeline.get("inbound_config") != null) ? "inbound_config" : "decoder";
        if (pipeline.context("protocol_lib_wire_packet_encoder") == null) {
            pipeline.addAfter(encoderName, "protocol_lib_wire_packet_encoder", (ChannelHandler)NettyChannelInjector.WIRE_PACKET_ENCODER);
        }
        if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove() && pipeline.context("protocol_lib_inbound_protocol_getter") == null) {
            pipeline.addBefore(decoderName, "protocol_lib_inbound_protocol_getter", (ChannelHandler)(this.inboundProtocolReader = new InboundProtocolReader(this)));
        }
        if (pipeline.context("protocol_lib_inbound_interceptor") == null) {
            pipeline.addAfter(decoderName, "protocol_lib_inbound_interceptor", (ChannelHandler)new InboundPacketInterceptor(this));
        }
        this.injected = true;
    }
    
    private void uninject() {
        if (!this.channel.eventLoop().inEventLoop()) {
            this.channel.eventLoop().execute(this::uninject);
            return;
        }
        this.channelField.set(this.networkManager, this.channel);
        final ChannelPipeline pipeline = this.channel.pipeline();
        for (final String handlerName : NettyChannelInjector.NETTY_HANDLER_NAMES) {
            if (pipeline.context(handlerName) != null) {
                pipeline.remove(handlerName);
            }
        }
        this.injected = false;
    }
    
    @Override
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            this.uninject();
            this.channel.attr((AttributeKey)NettyChannelInjector.INJECTOR).remove();
            this.savedMarkers.clear();
            this.skippedPackets.clear();
            this.injectionFactory.invalidate(this.getPlayer(), this.playerName);
        }
    }
    
    @Override
    public void sendClientboundPacket(final Object packet, final NetworkMarker marker, final boolean filtered) {
        if (this.closed.get() || !this.injected) {
            return;
        }
        if (!filtered) {
            this.skippedPackets.add(packet);
        }
        if (marker != null) {
            this.savedMarkers.put(packet, marker);
        }
        try {
            this.listenerInvoker.send(packet);
        }
        catch (final Exception exception) {
            this.errorReporter.reportWarning(this, Report.newBuilder(NettyChannelInjector.REPORT_CANNOT_SEND_PACKET).messageParam(packet, this.playerName).error(exception).build());
        }
    }
    
    @Override
    public void readServerboundPacket(final Object packet) {
        if (this.closed.get() || !this.injected) {
            return;
        }
        this.ensureInEventLoop(() -> {
            try {
                this.listenerInvoker.read(packet);
            }
            catch (final Exception exception) {
                this.errorReporter.reportWarning(this, Report.newBuilder(NettyChannelInjector.REPORT_CANNOT_READ_PACKET).messageParam(packet, this.playerName).error(exception).build());
            }
        });
    }
    
    @Override
    public void sendWirePacket(final WirePacket packet) {
        if (this.closed.get() || !this.injected) {
            return;
        }
        this.ensureInEventLoop(() -> {
            try {
                this.channel.writeAndFlush((Object)packet);
            }
            catch (final Exception exception) {
                this.errorReporter.reportWarning(this, Report.newBuilder(NettyChannelInjector.REPORT_CANNOT_SEND_WRITE_PACKET).messageParam(packet, this.playerName).error(exception).build());
            }
        });
    }
    
    @Override
    public void disconnect(final String message) {
        if (this.closed.get() || !this.injected) {
            return;
        }
        try {
            this.listenerInvoker.disconnect(message);
        }
        catch (final Exception exception) {
            this.errorReporter.reportWarning(this, Report.newBuilder(NettyChannelInjector.REPORT_CANNOT_DISCONNECT).messageParam(this.playerName, message).error(exception).build());
        }
    }
    
    @Override
    public PacketType.Protocol getCurrentProtocol(final PacketType.Sender sender) {
        return ChannelProtocolUtil.PROTOCOL_RESOLVER.apply(this.channel, sender);
    }
    
    @Override
    public Player getPlayer() {
        if (this.player != null) {
            return this.player;
        }
        if (this.playerName != null) {
            this.player = Bukkit.getPlayerExact(this.playerName);
            if (this.player != null) {
                this.injectionFactory.cacheInjector(this.player, this);
            }
        }
        return this.player;
    }
    
    @Override
    public void setPlayer(final Player player) {
        this.injectionFactory.invalidate(this.player, this.playerName);
        this.player = player;
        this.playerName = player.getName();
        this.injectionFactory.cacheInjector(player, this);
        this.injectionFactory.cacheInjector(player.getName(), this);
    }
    
    @Override
    public boolean isConnected() {
        return this.channel.isActive();
    }
    
    @Override
    public boolean isInjected() {
        return this.injected;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed.get();
    }
    
    PacketType.Protocol getInboundProtocol() {
        if (this.inboundProtocolReader != null) {
            return this.inboundProtocolReader.getProtocol();
        }
        return this.getCurrentProtocol(PacketType.Sender.CLIENT);
    }
    
    boolean hasInboundListener(final PacketType type) {
        return type == PacketType.Handshake.Client.SET_PROTOCOL || type == PacketType.Login.Client.START || this.listenerManager.hasInboundListener(type);
    }
    
    void processInbound(final ChannelHandlerContext ctx, final PacketContainer packet) {
        if (packet.getType() == PacketType.Handshake.Client.SET_PROTOCOL) {
            final Integer protocolVersion = packet.getIntegers().readSafely(0);
            if (protocolVersion != null) {
                this.channel.attr((AttributeKey)NettyChannelInjector.PROTOCOL_VERSION).set((Object)protocolVersion);
            }
        }
        if (packet.getType() == PacketType.Login.Client.START) {
            String username;
            if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                username = packet.getStrings().readSafely(0);
            }
            else {
                final WrappedGameProfile profile = packet.getGameProfiles().readSafely(0);
                username = ((profile != null) ? profile.getName() : null);
            }
            if (username != null) {
                this.playerName = username;
                this.injectionFactory.cacheInjector(username, this);
            }
        }
        if (this.listenerManager.hasInboundListener(packet.getType())) {
            this.processInboundInternal(ctx, packet);
        }
        else {
            ctx.fireChannelRead(packet.getHandle());
        }
    }
    
    private void processInboundInternal(final ChannelHandlerContext ctx, final PacketContainer packetContainer) {
        if (this.listenerManager.hasMainThreadListener(packetContainer.getType()) && !Bukkit.isPrimaryThread()) {
            ProtocolLibrary.getScheduler().runTask(() -> this.processInboundInternal(ctx, packetContainer));
            return;
        }
        final PacketEvent event = PacketEvent.fromClient(this, packetContainer, this.player);
        this.listenerManager.invokeInboundPacketListeners(event);
        final Object packet = event.getPacket().getHandle();
        if (!event.isCancelled() && packet != null) {
            this.ensureInEventLoop(ctx.channel().eventLoop(), () -> ctx.fireChannelRead(packet));
            final NetworkMarker marker = NetworkMarker.getNetworkMarker(event);
            if (marker != null) {
                this.networkProcessor.invokePostEvent(event, marker);
            }
        }
    }
    
     <T> T processOutbound(final T action) {
        final FieldAccessor packetAccessor = this.lookupPacketAccessor(action);
        if (packetAccessor == FieldAccessor.NO_OP_ACCESSOR) {
            return action;
        }
        final Object packet = packetAccessor.get(action);
        if (packet == null) {
            return action;
        }
        final NetworkMarker marker = this.savedMarkers.isEmpty() ? null : this.savedMarkers.remove(packet);
        if (!this.skippedPackets.isEmpty() && this.skippedPackets.remove(packet)) {
            if (marker != null) {
                return this.proxyAction(action, null, marker);
            }
            return action;
        }
        else {
            final PacketType.Protocol protocol = this.getCurrentProtocol(PacketType.Sender.SERVER);
            if (protocol == PacketType.Protocol.UNKNOWN) {
                ProtocolLogger.debug("skipping unknown outbound protocol for {0}", packet.getClass());
                return action;
            }
            final PacketType packetType = PacketRegistry.getPacketType(protocol, packet.getClass());
            if (packetType == null) {
                ProtocolLogger.debug("skipping unknown outbound packet type for {0}", packet.getClass());
                return action;
            }
            if (!this.listenerManager.hasOutboundListener(packetType) && marker == null && !MinecraftReflection.isBundlePacket(packet.getClass())) {
                return action;
            }
            if (this.listenerManager.hasMainThreadListener(packetType) && !Bukkit.isPrimaryThread()) {
                ProtocolLibrary.getScheduler().runTask(() -> this.sendClientboundPacket(packet, null, true));
                return null;
            }
            final PacketContainer packetContainer = new PacketContainer(packetType, packet);
            final PacketEvent event = PacketEvent.fromServer(this, packetContainer, marker, this.player);
            this.listenerManager.invokeOutboundPacketListeners(event);
            final Object interceptedPacket = event.getPacket().getHandle();
            if (event.isCancelled() || interceptedPacket == null) {
                return null;
            }
            if (interceptedPacket != packet) {
                packetAccessor.set(action, interceptedPacket);
            }
            final NetworkMarker eventMarker = NetworkMarker.getNetworkMarker(event);
            if (eventMarker == null) {
                return action;
            }
            return this.proxyAction(action, event, eventMarker);
        }
    }
    
    private <T> T proxyAction(final T action, final PacketEvent event, final NetworkMarker marker) {
        if (action instanceof Runnable) {
            return () -> {
                this.processedPackets.set(Boolean.TRUE);
                ((Runnable)action).run();
                this.networkProcessor.invokePostEvent(event, marker);
                return;
            };
        }
        if (action instanceof Callable) {
            return (T)(() -> {
                this.processedPackets.set(Boolean.TRUE);
                final Object value = ((Callable)action).call();
                this.networkProcessor.invokePostEvent(event, marker);
                return value;
            });
        }
        throw new IllegalStateException("Unexpected input action of type " + action.getClass());
    }
    
    private FieldAccessor lookupPacketAccessor(final Object action) {
        return NettyChannelInjector.PACKET_ACCESSORS.computeIfAbsent(action.getClass(), key -> {
            try {
                final Field packetField = FuzzyReflection.fromClass(key, true).getField(FuzzyFieldContract.newBuilder().typeSuperOf(MinecraftReflection.getPacketClass()).build());
                return Accessors.getFieldAccessor(packetField);
            }
            catch (final IllegalArgumentException exception) {
                return FieldAccessor.NO_OP_ACCESSOR;
            }
        });
    }
    
    private void ensureInEventLoop(final Runnable runnable) {
        this.ensureInEventLoop(this.channel.eventLoop(), runnable);
    }
    
    private void ensureInEventLoop(final EventLoop eventLoop, final Runnable runnable) {
        if (eventLoop.inEventLoop()) {
            runnable.run();
        }
        else {
            eventLoop.execute(runnable);
        }
    }
    
    static {
        NETTY_HANDLER_NAMES = new String[] { "protocol_lib_wire_packet_encoder", "protocol_lib_inbound_interceptor", "protocol_lib_inbound_protocol_getter" };
        REPORT_CANNOT_SEND_PACKET = new ReportType("Unable to send packet %s to %s");
        REPORT_CANNOT_SEND_WRITE_PACKET = new ReportType("Unable to send wire packet %s to %s");
        REPORT_CANNOT_READ_PACKET = new ReportType("Unable to read packet %s for %s");
        REPORT_CANNOT_DISCONNECT = new ReportType("Unable to disconnect %s for %s");
        WIRE_PACKET_ENCODER = new WirePacketEncoder();
        PACKET_ACCESSORS = new ConcurrentHashMap<Class<?>, FieldAccessor>(16, 0.9f);
        PROTOCOL_VERSION = AttributeKey.valueOf(getRandomKey());
        INJECTOR = AttributeKey.valueOf(getRandomKey());
    }
}
