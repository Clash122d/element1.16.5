// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.task;

import com.viaversion.viaversion.api.connection.ProtocolInfo;
import java.util.Iterator;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.MovementTransmitterProvider;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.MovementTracker;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;

public class IdlePacketTask implements Runnable
{
    @Override
    public void run() {
        for (final UserConnection info : Via.getManager().getConnectionManager().getConnections()) {
            final ProtocolInfo protocolInfo = info.getProtocolInfo();
            if (protocolInfo != null) {
                if (!protocolInfo.getPipeline().contains(Protocol1_8To1_9.class)) {
                    continue;
                }
                final MovementTracker movementTracker = info.get(MovementTracker.class);
                if (movementTracker == null) {
                    continue;
                }
                final long nextIdleUpdate = movementTracker.getNextIdlePacket();
                if (nextIdleUpdate > System.currentTimeMillis() || !info.getChannel().isOpen()) {
                    continue;
                }
                Via.getManager().getProviders().get(MovementTransmitterProvider.class).sendPlayer(info);
            }
        }
    }
}
