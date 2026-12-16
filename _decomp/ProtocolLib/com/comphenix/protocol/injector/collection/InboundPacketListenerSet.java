// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.collection;

import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.ListeningWhitelist;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.concurrent.PacketTypeListenerSet;

public class InboundPacketListenerSet extends PacketListenerSet
{
    public InboundPacketListenerSet(final PacketTypeListenerSet mainThreadPacketTypes, final ErrorReporter errorReporter) {
        super(mainThreadPacketTypes, errorReporter);
    }
    
    @Override
    protected ListeningWhitelist getListeningWhitelist(final PacketListener packetListener) {
        return packetListener.getReceivingWhitelist();
    }
    
    @Override
    protected void invokeListener(final PacketEvent event, final PacketListener listener) {
        try {
            event.setReadOnly(listener.getReceivingWhitelist().getPriority() == ListenerPriority.MONITOR);
            listener.onPacketReceiving(event);
        }
        catch (final OutOfMemoryError e) {
            throw e;
        }
        catch (final Throwable e2) {
            this.errorReporter.reportMinimal(listener.getPlugin(), "onPacketReceiving(PacketEvent)", e2, event.getPacket().getHandle());
        }
    }
}
