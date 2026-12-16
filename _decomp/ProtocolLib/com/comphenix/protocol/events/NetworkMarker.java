// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import java.util.LinkedList;
import java.util.Collections;
import java.util.HashSet;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.Deque;
import java.util.Set;
import com.comphenix.protocol.PacketType;

public class NetworkMarker
{
    private final PacketType type;
    private final ConnectionSide side;
    private Set<PacketPostListener> postListeners;
    private Deque<ScheduledPacket> scheduledPackets;
    
    public NetworkMarker(@Nonnull final ConnectionSide side, final PacketType type) {
        this.side = (ConnectionSide)Preconditions.checkNotNull((Object)side, (Object)"side cannot be NULL.");
        this.type = type;
    }
    
    public static boolean hasPostListeners(final NetworkMarker marker) {
        return marker != null && !marker.getPostListeners().isEmpty();
    }
    
    public static NetworkMarker getNetworkMarker(final PacketEvent event) {
        return event.networkMarker;
    }
    
    public static Deque<ScheduledPacket> readScheduledPackets(final NetworkMarker marker) {
        return marker.scheduledPackets;
    }
    
    public ConnectionSide getSide() {
        return this.side;
    }
    
    public PacketType getType() {
        return this.type;
    }
    
    public boolean addPostListener(final PacketPostListener listener) {
        if (this.postListeners == null) {
            this.postListeners = new HashSet<PacketPostListener>();
        }
        return this.postListeners.add(listener);
    }
    
    public boolean removePostListener(final PacketPostListener listener) {
        return this.postListeners != null && this.postListeners.remove(listener);
    }
    
    public Set<PacketPostListener> getPostListeners() {
        return (this.postListeners != null) ? this.postListeners : Collections.emptySet();
    }
    
    public Deque<ScheduledPacket> getScheduledPackets() {
        if (this.scheduledPackets == null) {
            this.scheduledPackets = new LinkedList<ScheduledPacket>();
        }
        return this.scheduledPackets;
    }
    
    private void checkServerSide() {
        if (this.side.isForClient()) {
            throw new IllegalStateException("Must be a server side packet.");
        }
    }
}
