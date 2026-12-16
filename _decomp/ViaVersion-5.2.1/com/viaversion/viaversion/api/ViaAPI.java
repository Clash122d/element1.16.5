// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api;

import com.viaversion.viaversion.api.legacy.LegacyViaAPI;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.SortedSet;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion;

public interface ViaAPI<T>
{
    default int majorVersion() {
        return 5;
    }
    
    default int apiVersion() {
        return 26;
    }
    
    ServerProtocolVersion getServerVersion();
    
    default int getPlayerVersion(final T player) {
        return this.getPlayerProtocolVersion(player).getVersion();
    }
    
    ProtocolVersion getPlayerProtocolVersion(final T p0);
    
    default int getPlayerVersion(final UUID uuid) {
        return this.getPlayerProtocolVersion(uuid).getVersion();
    }
    
    ProtocolVersion getPlayerProtocolVersion(final UUID p0);
    
    boolean isInjected(final UUID p0);
    
    UserConnection getConnection(final UUID p0);
    
    String getVersion();
    
    void sendRawPacket(final T p0, final ByteBuf p1);
    
    void sendRawPacket(final UUID p0, final ByteBuf p1);
    
    @Deprecated
    default SortedSet<Integer> getSupportedVersions() {
        return this.getSupportedProtocolVersions().stream().map((Function<? super Object, ?>)ProtocolVersion::getVersion).collect((Collector<? super Object, ?, SortedSet<Integer>>)Collectors.toCollection((Supplier<R>)TreeSet::new));
    }
    
    @Deprecated
    default SortedSet<Integer> getFullSupportedVersions() {
        return this.getFullSupportedProtocolVersions().stream().map((Function<? super Object, ?>)ProtocolVersion::getVersion).collect((Collector<? super Object, ?, SortedSet<Integer>>)Collectors.toCollection((Supplier<R>)TreeSet::new));
    }
    
    SortedSet<ProtocolVersion> getSupportedProtocolVersions();
    
    SortedSet<ProtocolVersion> getFullSupportedProtocolVersions();
    
    LegacyViaAPI<T> legacyAPI();
}
