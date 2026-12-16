// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.collection;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import javax.annotation.Nullable;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.ListeningWhitelist;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.concurrent.PacketTypeListenerSet;

public class OutboundPacketListenerSet extends PacketListenerSet
{
    public OutboundPacketListenerSet(final PacketTypeListenerSet mainThreadPacketTypes, final ErrorReporter errorReporter) {
        super(mainThreadPacketTypes, errorReporter);
    }
    
    @Override
    protected ListeningWhitelist getListeningWhitelist(final PacketListener packetListener) {
        return packetListener.getSendingWhitelist();
    }
    
    @Override
    public void invoke(final PacketEvent event, @Nullable final ListenerPriority priorityFilter) {
        super.invoke(event, priorityFilter);
        if (event.getPacketType() == PacketType.Play.Server.BUNDLE && !event.isCancelled()) {
            final Iterable<PacketContainer> packets = event.getPacket().getPacketBundles().read(0);
            final List<PacketContainer> outPackets = new ArrayList<PacketContainer>();
            for (final PacketContainer subPacket : packets) {
                if (subPacket == null) {
                    continue;
                }
                final PacketEvent subPacketEvent = PacketEvent.fromServer(this, subPacket, event.getNetworkMarker(), event.getPlayer());
                super.invoke(subPacketEvent, priorityFilter);
                if (subPacketEvent.isCancelled()) {
                    continue;
                }
                final PacketContainer packet = subPacketEvent.getPacket();
                if (packet == null) {
                    continue;
                }
                if (packet.getHandle() == null) {
                    continue;
                }
                outPackets.add(packet);
            }
            if (packets.iterator().hasNext()) {
                event.getPacket().getPacketBundles().write(0, outPackets);
            }
            else {
                event.setCancelled(true);
            }
        }
    }
    
    @Override
    protected void invokeListener(final PacketEvent event, final PacketListener listener) {
        try {
            event.setReadOnly(listener.getSendingWhitelist().getPriority() == ListenerPriority.MONITOR);
            listener.onPacketSending(event);
        }
        catch (final OutOfMemoryError e) {
            throw e;
        }
        catch (final Throwable e2) {
            this.errorReporter.reportMinimal(listener.getPlugin(), "onPacketSending(PacketEvent)", e2, event.getPacket().getHandle());
        }
    }
}
