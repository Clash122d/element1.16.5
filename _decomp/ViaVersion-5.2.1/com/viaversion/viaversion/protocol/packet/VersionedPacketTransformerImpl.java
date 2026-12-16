// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol.packet;

import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.api.protocol.ProtocolPathEntry;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.ArrayList;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.function.Consumer;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class VersionedPacketTransformerImpl<C extends ClientboundPacketType, S extends ServerboundPacketType> implements VersionedPacketTransformer<C, S>
{
    private final ProtocolVersion inputProtocolVersion;
    private final Class<C> clientboundPacketsClass;
    private final Class<S> serverboundPacketsClass;
    
    public VersionedPacketTransformerImpl(final ProtocolVersion inputVersion, final Class<C> clientboundPacketsClass, final Class<S> serverboundPacketsClass) {
        Preconditions.checkNotNull((Object)inputVersion);
        Preconditions.checkArgument(clientboundPacketsClass != null || serverboundPacketsClass != null, (Object)"Either the clientbound or serverbound packets class has to be non-null");
        this.inputProtocolVersion = inputVersion;
        this.clientboundPacketsClass = clientboundPacketsClass;
        this.serverboundPacketsClass = serverboundPacketsClass;
    }
    
    @Override
    public boolean send(final PacketWrapper packet) throws InformativeException {
        this.validatePacket(packet);
        return this.transformAndSendPacket(packet, true);
    }
    
    @Override
    public boolean send(final UserConnection connection, final C packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        return this.createAndSend(connection, packetType, packetWriter);
    }
    
    @Override
    public boolean send(final UserConnection connection, final S packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        return this.createAndSend(connection, packetType, packetWriter);
    }
    
    @Override
    public boolean scheduleSend(final PacketWrapper packet) throws InformativeException {
        this.validatePacket(packet);
        return this.transformAndSendPacket(packet, false);
    }
    
    @Override
    public boolean scheduleSend(final UserConnection connection, final C packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        return this.scheduleCreateAndSend(connection, packetType, packetWriter);
    }
    
    @Override
    public boolean scheduleSend(final UserConnection connection, final S packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        return this.scheduleCreateAndSend(connection, packetType, packetWriter);
    }
    
    @Override
    public PacketWrapper transform(final PacketWrapper packet) {
        this.validatePacket(packet);
        this.transformPacket(packet);
        return packet.isCancelled() ? null : packet;
    }
    
    @Override
    public PacketWrapper transform(final UserConnection connection, final C packetType, final Consumer<PacketWrapper> packetWriter) {
        return this.createAndTransform(connection, packetType, packetWriter);
    }
    
    @Override
    public PacketWrapper transform(final UserConnection connection, final S packetType, final Consumer<PacketWrapper> packetWriter) {
        return this.createAndTransform(connection, packetType, packetWriter);
    }
    
    private void validatePacket(final PacketWrapper packet) {
        if (packet.user() == null) {
            throw new IllegalArgumentException("PacketWrapper does not have a targetted UserConnection");
        }
        if (packet.getPacketType() == null) {
            throw new IllegalArgumentException("PacketWrapper does not have a valid packet type");
        }
        final Class<? extends PacketType> expectedPacketClass = (Class<? extends PacketType>)((packet.getPacketType().direction() == Direction.CLIENTBOUND) ? this.clientboundPacketsClass : this.serverboundPacketsClass);
        if (packet.getPacketType().getClass() != expectedPacketClass) {
            throw new IllegalArgumentException("PacketWrapper packet type is of the wrong packet class");
        }
    }
    
    private boolean transformAndSendPacket(final PacketWrapper packet, final boolean currentThread) throws InformativeException {
        this.transformPacket(packet);
        if (packet.isCancelled()) {
            return false;
        }
        if (currentThread) {
            if (packet.getPacketType().direction() == Direction.CLIENTBOUND) {
                packet.sendRaw();
            }
            else {
                packet.sendToServerRaw();
            }
        }
        else if (packet.getPacketType().direction() == Direction.CLIENTBOUND) {
            packet.scheduleSendRaw();
        }
        else {
            packet.scheduleSendToServerRaw();
        }
        return true;
    }
    
    private void transformPacket(final PacketWrapper packet) {
        final UserConnection connection = packet.user();
        final PacketType packetType = packet.getPacketType();
        final boolean clientbound = packetType.direction() == Direction.CLIENTBOUND;
        final ProtocolVersion serverProtocolVersion = clientbound ? this.inputProtocolVersion : connection.getProtocolInfo().serverProtocolVersion();
        final ProtocolVersion clientProtocolVersion = clientbound ? connection.getProtocolInfo().protocolVersion() : this.inputProtocolVersion;
        final List<ProtocolPathEntry> path = Via.getManager().getProtocolManager().getProtocolPath(clientProtocolVersion, serverProtocolVersion);
        if (path != null) {
            final List<Protocol> protocolList = new ArrayList<Protocol>(path.size());
            if (clientbound) {
                for (int i = path.size() - 1; i >= 0; --i) {
                    protocolList.add(path.get(i).protocol());
                }
            }
            else {
                for (final ProtocolPathEntry entry : path) {
                    protocolList.add(entry.protocol());
                }
            }
            packet.resetReader();
            try {
                packet.apply(packetType.direction(), packetType.state(), protocolList);
            }
            catch (final CancelException ex) {}
            catch (final Exception e) {
                throw new RuntimeException("Exception trying to transform packet between client version " + clientProtocolVersion + " and server version " + serverProtocolVersion + ". Are you sure you used the correct input version and packet write types?", (Throwable)e);
            }
            return;
        }
        if (serverProtocolVersion != clientProtocolVersion) {
            throw new RuntimeException("No protocol path between client version " + clientProtocolVersion + " and server version " + serverProtocolVersion);
        }
    }
    
    private boolean createAndSend(final UserConnection connection, final PacketType packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        final PacketWrapper packet = PacketWrapper.create(packetType, connection);
        packetWriter.accept(packet);
        return this.send(packet);
    }
    
    private boolean scheduleCreateAndSend(final UserConnection connection, final PacketType packetType, final Consumer<PacketWrapper> packetWriter) throws InformativeException {
        final PacketWrapper packet = PacketWrapper.create(packetType, connection);
        packetWriter.accept(packet);
        return this.scheduleSend(packet);
    }
    
    private PacketWrapper createAndTransform(final UserConnection connection, final PacketType packetType, final Consumer<PacketWrapper> packetWriter) {
        final PacketWrapper packet = PacketWrapper.create(packetType, connection);
        packetWriter.accept(packet);
        return this.transform(packet);
    }
}
