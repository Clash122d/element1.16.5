// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.concurrency;

import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import com.comphenix.protocol.PacketType;
import java.util.Set;

public class PacketTypeSet
{
    private final Set<PacketType> types;
    private final Set<Class<?>> classes;
    
    public PacketTypeSet() {
        this.types = new HashSet<PacketType>(16, 0.9f);
        this.classes = new HashSet<Class<?>>(16, 0.9f);
    }
    
    public PacketTypeSet(final Collection<? extends PacketType> values) {
        this.types = new HashSet<PacketType>(values.size(), 0.9f);
        this.classes = new HashSet<Class<?>>(values.size(), 0.9f);
        this.addAll(values);
    }
    
    public void addType(final PacketType type) {
        this.types.add(type);
        final Class<?> packetClass = type.getPacketClass();
        if (packetClass != null) {
            this.classes.add(packetClass);
        }
    }
    
    public void addAll(final Iterable<? extends PacketType> types) {
        for (final PacketType type : types) {
            this.addType(type);
        }
    }
    
    public void removeType(final PacketType type) {
        this.types.remove(type);
        final Class<?> packetClass = type.getPacketClass();
        if (packetClass != null) {
            this.classes.remove(packetClass);
        }
    }
    
    public void removeAll(final Iterable<? extends PacketType> types) {
        for (final PacketType type : types) {
            this.removeType(type);
        }
    }
    
    public boolean contains(final PacketType type) {
        return this.types.contains(type);
    }
    
    public boolean contains(final Class<?> packetClass) {
        return this.classes.contains(packetClass);
    }
    
    public boolean containsPacket(final Object packet) {
        return packet != null && this.classes.contains(packet.getClass());
    }
    
    public Set<PacketType> values() {
        return (Set<PacketType>)ImmutableSet.copyOf((Collection)this.types);
    }
    
    public int size() {
        return this.types.size();
    }
    
    public void clear() {
        this.types.clear();
        this.classes.clear();
    }
}
