// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.Protocol;

public abstract class ViaListener
{
    protected final Class<? extends Protocol> requiredPipeline;
    private boolean registered;
    
    protected ViaListener(final Class<? extends Protocol> requiredPipeline) {
        this.requiredPipeline = requiredPipeline;
    }
    
    protected UserConnection getUserConnection(final UUID uuid) {
        return Via.getManager().getConnectionManager().getConnectedClient(uuid);
    }
    
    protected boolean isOnPipe(final UUID uuid) {
        return this.isOnPipe(this.getUserConnection(uuid));
    }
    
    protected boolean isOnPipe(final UserConnection userConnection) {
        return userConnection != null && (this.requiredPipeline == null || userConnection.getProtocolInfo().getPipeline().contains(this.requiredPipeline));
    }
    
    public abstract void register();
    
    protected boolean isRegistered() {
        return this.registered;
    }
    
    protected void setRegistered(final boolean registered) {
        this.registered = registered;
    }
}
