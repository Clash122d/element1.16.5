// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import com.comphenix.protocol.ProtocolManager;
import java.util.Deque;
import com.comphenix.protocol.PacketStream;
import com.comphenix.protocol.events.ScheduledPacket;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketPostListener;
import com.comphenix.protocol.events.NetworkMarker;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.error.ErrorReporter;

public class NetworkProcessor
{
    private final ErrorReporter reporter;
    
    public NetworkProcessor(final ErrorReporter reporter) {
        this.reporter = reporter;
    }
    
    public void invokePostEvent(final PacketEvent event, final NetworkMarker marker) {
        if (marker == null) {
            return;
        }
        if (event != null && NetworkMarker.hasPostListeners(marker)) {
            for (final PacketPostListener listener : marker.getPostListeners()) {
                try {
                    listener.onPostEvent(event);
                }
                catch (final OutOfMemoryError e) {
                    throw e;
                }
                catch (final Throwable e2) {
                    this.reporter.reportMinimal(listener.getPlugin(), "SentListener.run()", e2);
                }
            }
        }
        this.sendScheduledPackets(marker);
    }
    
    private void sendScheduledPackets(final NetworkMarker marker) {
        final Deque<ScheduledPacket> scheduled = NetworkMarker.readScheduledPackets(marker);
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        if (scheduled != null) {
            ScheduledPacket packet;
            while ((packet = scheduled.poll()) != null) {
                packet.schedule(manager);
            }
        }
    }
}
