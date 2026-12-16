// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.List;

public class IncomingPacketWrapper<P, T extends Packet>
{
    protected Class<T> packetClass;
    protected List<BiConsumer<P, T>> onReceive;
    
    public IncomingPacketWrapper(final Class<T> packetClass) {
        this.packetClass = packetClass;
        this.onReceive = new ArrayList<BiConsumer<P, T>>();
    }
    
    public void addConsumer(final BiConsumer<P, T> onReceive) {
        this.onReceive.add(onReceive);
    }
    
    public Class<? extends Packet> packetClass() {
        return this.packetClass;
    }
    
    public void onReceive(final P player, final T packet) {
        for (final BiConsumer<P, T> consumer : this.onReceive) {
            consumer.accept(player, packet);
        }
    }
}
