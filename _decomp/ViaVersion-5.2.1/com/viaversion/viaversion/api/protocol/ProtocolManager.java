// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol;

import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.concurrent.CompletableFuture;
import java.util.SortedSet;
import com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.google.common.collect.Range;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import java.util.Collection;
import java.util.List;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion;

public interface ProtocolManager
{
    ServerProtocolVersion getServerProtocolVersion();
    
     <T extends Protocol> T getProtocol(final Class<T> p0);
    
    Protocol getProtocol(final ProtocolVersion p0, final ProtocolVersion p1);
    
    Protocol getBaseProtocol();
    
    List<Protocol> getBaseProtocols(final ProtocolVersion p0, final ProtocolVersion p1);
    
    Collection<Protocol<?, ?, ?, ?>> getProtocols();
    
    @Deprecated(forRemoval = true)
    default boolean isBaseProtocol(final Protocol protocol) {
        return protocol.isBaseProtocol();
    }
    
    void registerProtocol(final Protocol p0, final ProtocolVersion p1, final ProtocolVersion p2);
    
    void registerProtocol(final Protocol p0, final List<ProtocolVersion> p1, final ProtocolVersion p2);
    
    void registerBaseProtocol(final Direction p0, final Protocol p1, final Range<ProtocolVersion> p2);
    
    List<ProtocolPathEntry> getProtocolPath(final ProtocolVersion p0, final ProtocolVersion p1);
    
    @Deprecated
    default List<ProtocolPathEntry> getProtocolPath(final int clientVersion, final int serverVersion) {
        return this.getProtocolPath(ProtocolVersion.getProtocol(clientVersion), ProtocolVersion.getProtocol(serverVersion));
    }
    
     <C extends ClientboundPacketType, S extends ServerboundPacketType> VersionedPacketTransformer<C, S> createPacketTransformer(final ProtocolVersion p0, final Class<C> p1, final Class<S> p2);
    
    void setMaxPathDeltaIncrease(final int p0);
    
    int getMaxPathDeltaIncrease();
    
    int getMaxProtocolPathSize();
    
    void setMaxProtocolPathSize(final int p0);
    
    SortedSet<ProtocolVersion> getSupportedVersions();
    
    boolean isWorkingPipe();
    
    void completeMappingDataLoading(final Class<? extends Protocol> p0);
    
    boolean checkForMappingCompletion();
    
    void addMappingLoaderFuture(final Class<? extends Protocol> p0, final Runnable p1);
    
    void addMappingLoaderFuture(final Class<? extends Protocol> p0, final Class<? extends Protocol> p1, final Runnable p2);
    
    CompletableFuture<Void> getMappingLoaderFuture(final Class<? extends Protocol> p0);
    
    PacketWrapper createPacketWrapper(final PacketType p0, final ByteBuf p1, final UserConnection p2);
    
    @Deprecated
    PacketWrapper createPacketWrapper(final int p0, final ByteBuf p1, final UserConnection p2);
    
    boolean hasLoadedMappings();
}
