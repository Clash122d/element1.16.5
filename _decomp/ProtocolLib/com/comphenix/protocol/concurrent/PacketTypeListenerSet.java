// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.concurrent;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Objects;
import java.util.HashSet;
import java.util.HashMap;
import com.comphenix.protocol.events.PacketListener;
import java.util.Set;
import com.comphenix.protocol.PacketType;
import java.util.Map;

public class PacketTypeListenerSet
{
    private final Map<PacketType, Set<PacketListener>> typeMap;
    private final Set<Class<?>> classSet;
    
    public PacketTypeListenerSet() {
        this.typeMap = new HashMap<PacketType, Set<PacketListener>>();
        this.classSet = new HashSet<Class<?>>();
    }
    
    public synchronized boolean add(final PacketType packetType, final PacketListener listener) {
        Objects.requireNonNull(packetType, "packetType cannot be null");
        Objects.requireNonNull(listener, "listener cannot be null");
        final Set<PacketListener> listenerSet = this.typeMap.computeIfAbsent(packetType, key -> new HashSet());
        if (!listenerSet.add(listener)) {
            return false;
        }
        this.classSet.add(packetType.getPacketClass());
        return true;
    }
    
    public synchronized boolean remove(final PacketType packetType, final PacketListener listener) {
        Objects.requireNonNull(packetType, "packetType cannot be null");
        Objects.requireNonNull(listener, "listener cannot be null");
        final Set<PacketListener> listenerSet = this.typeMap.get(packetType);
        if (listenerSet == null) {
            assert !this.classSet.contains(packetType.getPacketClass());
            return false;
        }
        else {
            if (!listenerSet.remove(listener)) {
                return false;
            }
            if (listenerSet.isEmpty()) {
                this.typeMap.remove(packetType);
                this.classSet.remove(packetType.getPacketClass());
            }
            return true;
        }
    }
    
    public boolean contains(final PacketType packetType) {
        return this.typeMap.containsKey(packetType);
    }
    
    public boolean contains(final Class<?> packetClass) {
        return this.classSet.contains(packetClass);
    }
    
    public ImmutableSet<PacketType> values() {
        return (ImmutableSet<PacketType>)ImmutableSet.copyOf((Collection)this.typeMap.keySet());
    }
    
    public void clear() {
        this.typeMap.clear();
        this.classSet.clear();
    }
}
