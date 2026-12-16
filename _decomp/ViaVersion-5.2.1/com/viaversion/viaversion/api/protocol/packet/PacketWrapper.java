// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet;

import com.viaversion.viaversion.exception.CancelException;
import java.util.List;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import io.netty.channel.ChannelFuture;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.Via;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.connection.UserConnection;

public interface PacketWrapper
{
    public static final int PASSTHROUGH_ID = 1000;
    
    default PacketWrapper create(final PacketType packetType, final UserConnection connection) {
        return create(packetType, null, connection);
    }
    
    default PacketWrapper create(final PacketType packetType, final ByteBuf inputBuffer, final UserConnection connection) {
        return Via.getManager().getProtocolManager().createPacketWrapper(packetType, inputBuffer, connection);
    }
    
    @Deprecated
    default PacketWrapper create(final int packetId, final ByteBuf inputBuffer, final UserConnection connection) {
        return Via.getManager().getProtocolManager().createPacketWrapper(packetId, inputBuffer, connection);
    }
    
     <T> T get(final Type<T> p0, final int p1) throws InformativeException;
    
    @Deprecated
    boolean is(final Type p0, final int p1);
    
    boolean isReadable(final Type p0, final int p1);
    
     <T> void set(final Type<T> p0, final int p1, final T p2) throws InformativeException;
    
     <T> T read(final Type<T> p0) throws InformativeException;
    
     <T> void write(final Type<T> p0, final T p1);
    
     <T> T passthrough(final Type<T> p0) throws InformativeException;
    
     <T> T passthroughAndMap(final Type<?> p0, final Type<T> p1) throws InformativeException;
    
    void passthroughAll() throws InformativeException;
    
    void writeToBuffer(final ByteBuf p0) throws InformativeException;
    
    void clearInputBuffer();
    
    void clearPacket();
    
    default void send(final Class<? extends Protocol> protocol) throws InformativeException {
        this.send(protocol, true);
    }
    
    void send(final Class<? extends Protocol> p0, final boolean p1) throws InformativeException;
    
    default void scheduleSend(final Class<? extends Protocol> protocol) throws InformativeException {
        this.scheduleSend(protocol, true);
    }
    
    void scheduleSend(final Class<? extends Protocol> p0, final boolean p1) throws InformativeException;
    
    ChannelFuture sendFuture(final Class<? extends Protocol> p0) throws InformativeException;
    
    void sendRaw() throws InformativeException;
    
    ChannelFuture sendFutureRaw() throws InformativeException;
    
    void scheduleSendRaw() throws InformativeException;
    
    default PacketWrapper create(final PacketType packetType) {
        return this.create(packetType.getId());
    }
    
    default PacketWrapper create(final PacketType packetType, final PacketHandler handler) throws InformativeException {
        return this.create(packetType.getId(), handler);
    }
    
    PacketWrapper create(final int p0);
    
    PacketWrapper create(final int p0, final PacketHandler p1) throws InformativeException;
    
    void apply(final Direction p0, final State p1, final List<Protocol> p2) throws InformativeException, CancelException;
    
    boolean isCancelled();
    
    default void cancel() {
        this.setCancelled(true);
    }
    
    void setCancelled(final boolean p0);
    
    UserConnection user();
    
    void resetReader();
    
    void sendToServerRaw() throws InformativeException;
    
    void scheduleSendToServerRaw() throws InformativeException;
    
    default void sendToServer(final Class<? extends Protocol> protocol) throws InformativeException {
        this.sendToServer(protocol, true);
    }
    
    void sendToServer(final Class<? extends Protocol> p0, final boolean p1) throws InformativeException;
    
    default void scheduleSendToServer(final Class<? extends Protocol> protocol) throws InformativeException {
        this.scheduleSendToServer(protocol, true);
    }
    
    void scheduleSendToServer(final Class<? extends Protocol> p0, final boolean p1) throws InformativeException;
    
    PacketType getPacketType();
    
    void setPacketType(final PacketType p0);
    
    int getId();
    
    @Deprecated
    void setId(final int p0);
}
