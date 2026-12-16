// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.connection;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.ProtocolPipeline;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.connection.ProtocolInfo;

public class ProtocolInfoImpl implements ProtocolInfo
{
    private State clientState;
    private State serverState;
    private ProtocolVersion serverProtocolVersion;
    private ProtocolVersion protocolVersion;
    private String username;
    private UUID uuid;
    private ProtocolPipeline pipeline;
    
    public ProtocolInfoImpl() {
        this.clientState = State.HANDSHAKE;
        this.serverState = State.HANDSHAKE;
        this.serverProtocolVersion = ProtocolVersion.unknown;
        this.protocolVersion = ProtocolVersion.unknown;
    }
    
    @Override
    public State getClientState() {
        return this.clientState;
    }
    
    @Override
    public void setClientState(final State clientState) {
        if (Via.getManager().debugHandler().enabled()) {
            Via.getPlatform().getLogger().info("Client state changed from " + this.clientState + " to " + clientState + " for " + this.uuid);
        }
        this.clientState = clientState;
    }
    
    @Override
    public State getServerState() {
        return this.serverState;
    }
    
    @Override
    public void setServerState(final State serverState) {
        if (Via.getManager().debugHandler().enabled()) {
            Via.getPlatform().getLogger().info("Server state changed from " + this.serverState + " to " + serverState + " for " + this.uuid);
        }
        this.serverState = serverState;
    }
    
    @Override
    public ProtocolVersion protocolVersion() {
        return this.protocolVersion;
    }
    
    @Override
    public void setProtocolVersion(final ProtocolVersion protocolVersion) {
        this.protocolVersion = protocolVersion;
    }
    
    @Override
    public ProtocolVersion serverProtocolVersion() {
        return this.serverProtocolVersion;
    }
    
    @Override
    public void setServerProtocolVersion(final ProtocolVersion serverProtocolVersion) {
        this.serverProtocolVersion = serverProtocolVersion;
    }
    
    @Override
    public String getUsername() {
        return this.username;
    }
    
    @Override
    public void setUsername(final String username) {
        this.username = username;
    }
    
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Override
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public ProtocolPipeline getPipeline() {
        return this.pipeline;
    }
    
    @Override
    public void setPipeline(final ProtocolPipeline pipeline) {
        this.pipeline = pipeline;
    }
    
    @Override
    public String toString() {
        return "ProtocolInfo{clientState=" + this.clientState + ", serverState=" + this.serverState + ", protocolVersion=" + this.protocolVersion + ", serverProtocolVersion=" + this.serverProtocolVersion + ", username='" + this.username + "', uuid=" + this.uuid;
    }
}
