// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.collection;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.timing.TimingTrackerManager;
import com.comphenix.protocol.timing.TimingListenerType;
import javax.annotation.Nullable;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketEvent;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.Iterator;
import com.comphenix.protocol.events.ListenerOptions;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.error.Report;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListeningWhitelist;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.concurrent.PacketTypeListenerSet;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.concurrent.PacketTypeMultiMap;
import com.comphenix.protocol.error.ReportType;

public abstract class PacketListenerSet
{
    private static final ReportType REPORT_UNSUPPORTED_PACKET;
    private static final ReportType REPORT_NULL_PACKET;
    protected final PacketTypeMultiMap<PacketListener> map;
    protected final PacketTypeListenerSet mainThreadPacketTypes;
    protected final ErrorReporter errorReporter;
    
    public PacketListenerSet(final PacketTypeListenerSet mainThreadPacketTypes, final ErrorReporter errorReporter) {
        this.map = new PacketTypeMultiMap<PacketListener>();
        this.mainThreadPacketTypes = mainThreadPacketTypes;
        this.errorReporter = errorReporter;
    }
    
    protected abstract ListeningWhitelist getListeningWhitelist(final PacketListener p0);
    
    public void addListener(final PacketListener packetListener) {
        final ListeningWhitelist listeningWhitelist = this.getListeningWhitelist(packetListener);
        final Iterator<PacketType> packet = listeningWhitelist.getTypes().iterator();
        while (packet.hasNext()) {
            final PacketType packetType = packet.next();
            final Set<PacketType> supportedPacketTypes = (packetType.getSender() == PacketType.Sender.SERVER) ? PacketRegistry.getServerPacketTypes() : PacketRegistry.getClientPacketTypes();
            if (!supportedPacketTypes.contains(packetType)) {
                this.errorReporter.reportWarning(this, Report.newBuilder(PacketListenerSet.REPORT_UNSUPPORTED_PACKET).messageParam(PacketAdapter.getPluginName(packetListener), packetType, packetType.getSender()).build());
                packet.remove();
            }
        }
        this.map.put(listeningWhitelist, packetListener);
        final Set<ListenerOptions> options = listeningWhitelist.getOptions();
        for (final PacketType packetType2 : listeningWhitelist.getTypes()) {
            if (this.mainThreadPacketTypes != null && !packetType2.isAsyncForced()) {
                final boolean isOutboundSync = packetType2.getSender() == PacketType.Sender.SERVER && !options.contains(ListenerOptions.ASYNC);
                final boolean isInboundSync = packetType2.getSender() == PacketType.Sender.CLIENT && options.contains(ListenerOptions.SYNC);
                if (!isOutboundSync && !isInboundSync) {
                    continue;
                }
                this.mainThreadPacketTypes.add(packetType2, packetListener);
            }
        }
    }
    
    public void removeListener(final PacketListener packetListener) {
        final ListeningWhitelist listeningWhitelist = this.getListeningWhitelist(packetListener);
        this.map.remove(listeningWhitelist, packetListener);
        if (this.mainThreadPacketTypes != null) {
            for (final PacketType packetType : listeningWhitelist.getTypes()) {
                this.mainThreadPacketTypes.remove(packetType, packetListener);
            }
        }
    }
    
    public final boolean containsPacketType(final PacketType packetType) {
        return this.map.contains(packetType);
    }
    
    public final ImmutableSet<PacketType> getPacketTypes() {
        return this.map.getPacketTypes();
    }
    
    public void invoke(final PacketEvent event) {
        this.invoke(event, null);
    }
    
    public void invoke(final PacketEvent event, @Nullable final ListenerPriority priorityFilter) {
        final Iterable<PacketListener> listeners = this.map.get(event.getPacketType());
        for (final PacketListener listener : listeners) {
            final ListeningWhitelist listeningWhitelist = listener.getReceivingWhitelist();
            if (priorityFilter != null && listeningWhitelist.getPriority() != priorityFilter) {
                continue;
            }
            final PacketContainer originalPacket = event.getPacket();
            if (originalPacket == null) {
                break;
            }
            if (originalPacket.getHandle() == null) {
                break;
            }
            TimingTrackerManager.get(listener, event.isServerPacket() ? TimingListenerType.SYNC_OUTBOUND : TimingListenerType.SYNC_INBOUND).track(event.getPacketType(), () -> this.invokeListener(event, listener));
            final PacketContainer newPacket = event.getPacket();
            if (newPacket != null && newPacket.getHandle() != null) {
                continue;
            }
            this.errorReporter.reportWarning(this, Report.newBuilder(PacketListenerSet.REPORT_NULL_PACKET).messageParam(PacketAdapter.getPluginName(listener), originalPacket.getType(), originalPacket.getType().getSender()).build());
            event.setPacket(originalPacket);
        }
    }
    
    protected abstract void invokeListener(final PacketEvent p0, final PacketListener p1);
    
    public void clear() {
        this.map.clear();
    }
    
    static {
        REPORT_UNSUPPORTED_PACKET = new ReportType("Plugin %s tried to register listener for unknown packet %s [direction: from %s]");
        REPORT_NULL_PACKET = new ReportType("Plugin %s tried to set a packet or packet handle to null [type: %s, direction: %s]");
    }
}
