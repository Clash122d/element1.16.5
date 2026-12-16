// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.connection;

import com.viaversion.viaversion.api.protocol.ProtocolPipeline;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.State;

public interface ProtocolInfo
{
    State getClientState();
    
    State getServerState();
    
    default State getState(final Direction direction) {
        return (direction == Direction.CLIENTBOUND) ? this.getServerState() : this.getClientState();
    }
    
    default void setState(final State state) {
        this.setClientState(state);
        this.setServerState(state);
    }
    
    void setClientState(final State p0);
    
    void setServerState(final State p0);
    
    ProtocolVersion protocolVersion();
    
    void setProtocolVersion(final ProtocolVersion p0);
    
    ProtocolVersion serverProtocolVersion();
    
    void setServerProtocolVersion(final ProtocolVersion p0);
    
    @Deprecated
    default int getProtocolVersion() {
        return (this.protocolVersion() != null) ? this.protocolVersion().getVersion() : -1;
    }
    
    @Deprecated
    default int getServerProtocolVersion() {
        return (this.serverProtocolVersion() != null) ? this.serverProtocolVersion().getVersion() : -1;
    }
    
    String getUsername();
    
    void setUsername(final String p0);
    
    UUID getUuid();
    
    void setUuid(final UUID p0);
    
    ProtocolPipeline getPipeline();
    
    void setPipeline(final ProtocolPipeline p0);
}
