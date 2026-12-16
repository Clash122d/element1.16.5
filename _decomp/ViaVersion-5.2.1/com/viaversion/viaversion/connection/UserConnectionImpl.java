// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.connection;

import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocol.packet.PacketWrapperImpl;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import io.netty.handler.codec.CodecException;
import java.util.function.Function;
import io.netty.channel.ChannelHandlerContext;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.PipelineUtil;
import com.viaversion.viaversion.util.ChatColorUtil;
import io.netty.channel.ChannelFuture;
import com.viaversion.viaversion.api.platform.ViaInjector;
import io.netty.channel.ChannelPipeline;
import com.viaversion.viaversion.api.Via;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import io.netty.channel.Channel;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import java.util.UUID;
import java.util.Set;
import com.viaversion.viaversion.api.protocol.packet.PacketTracker;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.connection.StorableObject;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import com.viaversion.viaversion.api.connection.UserConnection;

public class UserConnectionImpl implements UserConnection
{
    private static final int PASSTHROUGH_DATA_BYTES = 18;
    private static final AtomicLong IDS;
    private final long id;
    private final Map<Class<?>, StorableObject> storedObjects;
    private final Map<Class<? extends Protocol>, EntityTracker> entityTrackers;
    private final Map<Class<? extends Protocol>, ClientWorld> clientWorlds;
    private final PacketTracker packetTracker;
    private final Set<UUID> passthroughTokens;
    private final ProtocolInfo protocolInfo;
    private final Channel channel;
    private final boolean clientSide;
    private boolean active;
    private boolean pendingDisconnect;
    
    public UserConnectionImpl(final Channel channel, final boolean clientSide) {
        this.id = UserConnectionImpl.IDS.incrementAndGet();
        this.storedObjects = new ConcurrentHashMap<Class<?>, StorableObject>();
        this.entityTrackers = new HashMap<Class<? extends Protocol>, EntityTracker>();
        this.clientWorlds = new HashMap<Class<? extends Protocol>, ClientWorld>();
        this.packetTracker = new PacketTracker(this);
        this.passthroughTokens = Collections.newSetFromMap((Map<UUID, Boolean>)CacheBuilder.newBuilder().expireAfterWrite(10L, TimeUnit.SECONDS).build().asMap());
        this.protocolInfo = new ProtocolInfoImpl();
        this.active = true;
        this.channel = channel;
        this.clientSide = clientSide;
    }
    
    public UserConnectionImpl(final Channel channel) {
        this(channel, false);
    }
    
    @Override
    public <T extends StorableObject> T get(final Class<T> objectClass) {
        return (T)this.storedObjects.get(objectClass);
    }
    
    @Override
    public boolean has(final Class<? extends StorableObject> objectClass) {
        return this.storedObjects.containsKey(objectClass);
    }
    
    @Override
    public <T extends StorableObject> T remove(final Class<T> objectClass) {
        final StorableObject object = this.storedObjects.remove(objectClass);
        if (object != null) {
            object.onRemove();
        }
        return (T)object;
    }
    
    @Override
    public void put(final StorableObject object) {
        final StorableObject previousObject = this.storedObjects.put(object.getClass(), object);
        if (previousObject != null) {
            previousObject.onRemove();
        }
    }
    
    @Override
    public Collection<EntityTracker> getEntityTrackers() {
        return this.entityTrackers.values();
    }
    
    @Override
    public <T extends EntityTracker> T getEntityTracker(final Class<? extends Protocol> protocolClass) {
        return (T)this.entityTrackers.get(protocolClass);
    }
    
    @Override
    public void addEntityTracker(final Class<? extends Protocol> protocolClass, final EntityTracker tracker) {
        this.entityTrackers.putIfAbsent(protocolClass, tracker);
    }
    
    @Override
    public <T extends ClientWorld> T getClientWorld(final Class<? extends Protocol> protocolClass) {
        return (T)this.clientWorlds.get(protocolClass);
    }
    
    @Override
    public void addClientWorld(final Class<? extends Protocol> protocolClass, final ClientWorld clientWorld) {
        this.clientWorlds.putIfAbsent(protocolClass, clientWorld);
    }
    
    @Override
    public void clearStoredObjects(final boolean isServerSwitch) {
        if (isServerSwitch) {
            this.storedObjects.values().removeIf(storableObject -> {
                if (storableObject.clearOnServerSwitch()) {
                    storableObject.onRemove();
                    return true;
                }
                else {
                    return false;
                }
            });
            for (final EntityTracker tracker : this.entityTrackers.values()) {
                tracker.clearEntities();
            }
        }
        else {
            for (final StorableObject object : this.storedObjects.values()) {
                object.onRemove();
            }
            this.storedObjects.clear();
            this.entityTrackers.clear();
            this.clientWorlds.clear();
        }
    }
    
    @Override
    public void sendRawPacket(final ByteBuf packet) {
        this.sendRawPacket(packet, true);
    }
    
    @Override
    public void scheduleSendRawPacket(final ByteBuf packet) {
        this.sendRawPacket(packet, false);
    }
    
    private void sendRawPacket(final ByteBuf packet, final boolean currentThread) {
        if (currentThread) {
            this.sendRawPacketNow(packet);
        }
        else {
            try {
                this.channel.eventLoop().submit(() -> this.sendRawPacketNow(packet));
            }
            catch (final Throwable e) {
                packet.release();
                e.printStackTrace();
            }
        }
    }
    
    private void sendRawPacketNow(final ByteBuf buf) {
        final ChannelPipeline pipeline = this.getChannel().pipeline();
        final ViaInjector injector = Via.getManager().getInjector();
        if (this.clientSide) {
            pipeline.context(injector.getDecoderName()).fireChannelRead((Object)buf);
        }
        else {
            pipeline.context(injector.getEncoderName()).writeAndFlush((Object)buf);
        }
    }
    
    @Override
    public ChannelFuture sendRawPacketFuture(final ByteBuf packet) {
        if (this.clientSide) {
            this.getChannel().pipeline().context(Via.getManager().getInjector().getDecoderName()).fireChannelRead((Object)packet);
            return this.getChannel().newSucceededFuture();
        }
        return this.channel.pipeline().context(Via.getManager().getInjector().getEncoderName()).writeAndFlush((Object)packet);
    }
    
    @Override
    public PacketTracker getPacketTracker() {
        return this.packetTracker;
    }
    
    @Override
    public void disconnect(final String reason) {
        if (!this.channel.isOpen() || this.pendingDisconnect) {
            return;
        }
        this.pendingDisconnect = true;
        Via.getPlatform().runSync(() -> {
            if (!Via.getPlatform().disconnect(this, ChatColorUtil.translateAlternateColorCodes(reason))) {
                this.channel.close();
            }
        });
    }
    
    @Override
    public void sendRawPacketToServer(final ByteBuf packet) {
        if (this.clientSide) {
            this.sendRawPacketToServerClientSide(packet, true);
        }
        else {
            this.sendRawPacketToServerServerSide(packet, true);
        }
    }
    
    @Override
    public void scheduleSendRawPacketToServer(final ByteBuf packet) {
        if (this.clientSide) {
            this.sendRawPacketToServerClientSide(packet, false);
        }
        else {
            this.sendRawPacketToServerServerSide(packet, false);
        }
    }
    
    private void sendRawPacketToServerServerSide(final ByteBuf packet, final boolean currentThread) {
        final int initialCapacity = this.active ? (packet.readableBytes() + 18) : packet.readableBytes();
        final ByteBuf buf = packet.alloc().buffer(initialCapacity);
        try {
            final ChannelHandlerContext context = PipelineUtil.getPreviousContext(Via.getManager().getInjector().getDecoderName(), this.channel.pipeline());
            if (this.shouldTransformPacket()) {
                Types.VAR_INT.writePrimitive(buf, 1000);
                Types.UUID.write(buf, this.generatePassthroughToken());
            }
            buf.writeBytes(packet);
            if (currentThread) {
                this.fireChannelRead(context, buf);
            }
            else {
                try {
                    this.channel.eventLoop().submit(() -> this.fireChannelRead(context, buf));
                }
                catch (final Throwable t) {
                    buf.release();
                    throw t;
                }
            }
        }
        finally {
            packet.release();
        }
    }
    
    private void fireChannelRead(final ChannelHandlerContext context, final ByteBuf buf) {
        if (context != null) {
            context.fireChannelRead((Object)buf);
        }
        else {
            this.channel.pipeline().fireChannelRead((Object)buf);
        }
    }
    
    private void sendRawPacketToServerClientSide(final ByteBuf packet, final boolean currentThread) {
        if (currentThread) {
            this.writeAndFlush(packet);
        }
        else {
            try {
                this.getChannel().eventLoop().submit(() -> this.writeAndFlush(packet));
            }
            catch (final Throwable e) {
                e.printStackTrace();
                packet.release();
            }
        }
    }
    
    private void writeAndFlush(final ByteBuf buf) {
        this.getChannel().pipeline().context(Via.getManager().getInjector().getEncoderName()).writeAndFlush((Object)buf);
    }
    
    @Override
    public boolean checkServerboundPacket() {
        return !this.pendingDisconnect && (!this.packetTracker.isPacketLimiterEnabled() || !this.packetTracker.incrementReceived() || !this.packetTracker.exceedsMaxPPS());
    }
    
    @Override
    public boolean checkClientboundPacket() {
        this.packetTracker.incrementSent();
        return true;
    }
    
    @Override
    public boolean shouldTransformPacket() {
        return this.active;
    }
    
    @Override
    public void transformClientbound(final ByteBuf buf, final Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        this.transform(buf, Direction.CLIENTBOUND, cancelSupplier);
    }
    
    @Override
    public void transformServerbound(final ByteBuf buf, final Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        this.transform(buf, Direction.SERVERBOUND, cancelSupplier);
    }
    
    private void transform(final ByteBuf buf, final Direction direction, final Function<Throwable, CodecException> cancelSupplier) throws InformativeException, CodecException {
        if (!buf.isReadable()) {
            return;
        }
        final int id = Types.VAR_INT.readPrimitive(buf);
        if (id != 1000) {
            final int valuesReaderIndex = buf.readerIndex();
            final PacketWrapperImpl wrapper = new PacketWrapperImpl(id, buf, this);
            try {
                this.protocolInfo.getPipeline().transform(direction, this.protocolInfo.getState(direction), wrapper);
            }
            catch (final CancelException ex) {
                throw cancelSupplier.apply(ex);
            }
            this.writeToBuffer(wrapper, buf, id, valuesReaderIndex);
            return;
        }
        if (!this.passthroughTokens.remove(Types.UUID.read(buf))) {
            throw new IllegalArgumentException("Invalid token");
        }
    }
    
    private void writeToBuffer(final PacketWrapperImpl wrapper, final ByteBuf buf, final int originalId, final int originalReaderIndex) {
        final int remainingBytes = buf.readableBytes();
        if (buf.readerIndex() == originalReaderIndex && wrapper.areStoredPacketValuesEmpty()) {
            if (wrapper.getId() == originalId) {
                buf.setIndex(0, originalReaderIndex + remainingBytes);
                return;
            }
            if (VarIntType.varIntLength(wrapper.getId()) == VarIntType.varIntLength(originalId)) {
                buf.setIndex(0, 0);
                Types.VAR_INT.writePrimitive(buf, wrapper.getId());
                buf.writerIndex(originalReaderIndex + remainingBytes);
                return;
            }
        }
        final ByteBuf remainingBuf = buf.alloc().buffer(remainingBytes, remainingBytes);
        try {
            remainingBuf.writeBytes(buf, remainingBytes);
            buf.setIndex(0, 0);
            wrapper.writeProcessedValues(buf);
            buf.writeBytes(remainingBuf);
        }
        finally {
            remainingBuf.release();
        }
    }
    
    @Override
    public long getId() {
        return this.id;
    }
    
    @Override
    public Channel getChannel() {
        return this.channel;
    }
    
    @Override
    public ProtocolInfo getProtocolInfo() {
        return this.protocolInfo;
    }
    
    @Override
    public Map<Class<?>, StorableObject> getStoredObjects() {
        return this.storedObjects;
    }
    
    @Override
    public boolean isActive() {
        return this.active;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    @Override
    public boolean isPendingDisconnect() {
        return this.pendingDisconnect;
    }
    
    @Override
    public void setPendingDisconnect(final boolean pendingDisconnect) {
        this.pendingDisconnect = pendingDisconnect;
    }
    
    @Override
    public boolean isClientSide() {
        return this.clientSide;
    }
    
    @Override
    public boolean shouldApplyBlockProtocol() {
        return !this.clientSide;
    }
    
    @Override
    public UUID generatePassthroughToken() {
        final UUID token = UUID.randomUUID();
        this.passthroughTokens.add(token);
        return token;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserConnectionImpl that = (UserConnectionImpl)o;
        return this.id == that.id;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(this.id);
    }
    
    static {
        IDS = new AtomicLong();
    }
}
