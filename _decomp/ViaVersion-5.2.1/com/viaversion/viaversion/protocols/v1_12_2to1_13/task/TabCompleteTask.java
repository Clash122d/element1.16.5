// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.task;

import java.util.Iterator;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.storage.TabCompleteTracker;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;

public class TabCompleteTask implements Runnable
{
    @Override
    public void run() {
        for (final UserConnection info : Via.getManager().getConnectionManager().getConnections()) {
            if (info.getProtocolInfo() == null) {
                continue;
            }
            if (!info.getProtocolInfo().getPipeline().contains(Protocol1_12_2To1_13.class) || !info.getChannel().isOpen()) {
                continue;
            }
            info.get(TabCompleteTracker.class).sendPacketToServer(info);
        }
    }
}
