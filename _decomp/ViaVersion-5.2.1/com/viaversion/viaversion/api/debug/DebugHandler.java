// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.debug;

import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.google.common.annotations.Beta;

public interface DebugHandler
{
    boolean enabled();
    
    void setEnabled(final boolean p0);
    
    @Beta
    void addPacketTypeNameToLog(final String p0);
    
    @Beta
    void addPacketTypeToLog(final PacketType p0);
    
    @Beta
    boolean removePacketTypeNameToLog(final String p0);
    
    @Beta
    void clearPacketTypesToLog();
    
    @Beta
    boolean logPostPacketTransform();
    
    @Beta
    void setLogPostPacketTransform(final boolean p0);
    
    boolean shouldLog(final PacketWrapper p0, final Direction p1);
    
    @Beta
    default void enableAndLogIds(final PacketType... packetTypes) {
        this.setEnabled(true);
        for (final PacketType packetType : packetTypes) {
            this.addPacketTypeToLog(packetType);
        }
    }
    
    default void error(final String error, final Throwable t) {
        if (!Via.getConfig().isSuppressConversionWarnings() || this.enabled()) {
            Via.getPlatform().getLogger().log(Level.SEVERE, error, t);
        }
    }
}
