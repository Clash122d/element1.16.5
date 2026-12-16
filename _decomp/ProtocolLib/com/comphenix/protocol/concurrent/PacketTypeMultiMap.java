// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.concurrent;

import com.comphenix.protocol.events.ListenerPriority;
import com.google.common.collect.Iterables;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Objects;
import com.comphenix.protocol.events.ListeningWhitelist;
import java.util.HashMap;
import com.comphenix.protocol.PacketType;
import java.util.Map;

public class PacketTypeMultiMap<T>
{
    private final Map<PacketType, SortedCopyOnWriteSet<T, PriorityHolder>> typeMap;
    
    public PacketTypeMultiMap() {
        this.typeMap = new HashMap<PacketType, SortedCopyOnWriteSet<T, PriorityHolder>>();
    }
    
    public synchronized void put(final ListeningWhitelist key, final T value) {
        Objects.requireNonNull(key, "key cannot be null");
        Objects.requireNonNull(value, "value cannot be null");
        for (final PacketType packetType : key.getTypes()) {
            this.typeMap.computeIfAbsent(packetType, type -> new SortedCopyOnWriteSet()).add(value, new PriorityHolder(key));
        }
    }
    
    public synchronized List<PacketType> remove(final ListeningWhitelist key, final T value) {
        Objects.requireNonNull(key, "key cannot be null");
        Objects.requireNonNull(value, "value cannot be null");
        final List<PacketType> removedTypes = new ArrayList<PacketType>();
        for (final PacketType packetType : key.getTypes()) {
            final SortedCopyOnWriteSet<T, PriorityHolder> entrySet = this.typeMap.get(packetType);
            if (entrySet == null) {
                continue;
            }
            assert !entrySet.isEmpty();
            if (!entrySet.remove(value)) {
                continue;
            }
            if (!entrySet.isEmpty()) {
                continue;
            }
            this.typeMap.remove(packetType);
            removedTypes.add(packetType);
        }
        return removedTypes;
    }
    
    public ImmutableSet<PacketType> getPacketTypes() {
        return (ImmutableSet<PacketType>)ImmutableSet.copyOf((Collection)this.typeMap.keySet());
    }
    
    public boolean contains(final PacketType packetType) {
        return this.typeMap.containsKey(packetType);
    }
    
    public Iterable<T> get(final PacketType packetType) {
        return (Iterable<T>)(() -> {
            final SortedCopyOnWriteSet<T, PriorityHolder> entrySet = this.typeMap.get(packetType);
            if (entrySet != null) {
                return (Iterator<Object>)entrySet.iterator();
            }
            else {
                return Collections.emptyIterator();
            }
        });
    }
    
    public Iterable<T> values() {
        return Iterables.concat((Iterable)this.typeMap.values());
    }
    
    public synchronized void clear() {
        this.typeMap.clear();
    }
    
    private static class PriorityHolder implements Comparable<PriorityHolder>
    {
        private final ListenerPriority priority;
        
        public PriorityHolder(final ListeningWhitelist key) {
            this.priority = key.getPriority();
        }
        
        @Override
        public int compareTo(final PriorityHolder other) {
            return Integer.compare(this.priority.getSlot(), other.priority.getSlot());
        }
    }
}
