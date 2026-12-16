// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import com.google.common.io.ByteStreams;
import java.util.function.BiConsumer;
import java.util.HashMap;

public class IncomingPacketHandler<P, T extends Packet, S>
{
    protected S plugin;
    protected HashMap<String, IncomingPacketWrapper<P, T>> registeredIncomingPackets;
    
    public IncomingPacketHandler(final S plugin) {
        this.registeredIncomingPackets = new HashMap<String, IncomingPacketWrapper<P, T>>();
        this.plugin = plugin;
    }
    
    public void register(final String channel, final Class<T> packetClass, final BiConsumer<P, T> onReceive) {
        this.registerWrapper(channel, packetClass).addConsumer(onReceive);
    }
    
    public IncomingPacketWrapper<P, T> registerWrapper(final String channel, final Class<T> packetClass) {
        return this.registeredIncomingPackets.computeIfAbsent(channel, k -> new IncomingPacketWrapper(packetClass));
    }
    
    public IncomingPacketWrapper<P, T> getPacketHandlersWrapper(final String channel) {
        return this.registeredIncomingPackets.get(channel);
    }
    
    public void unregister(final String channel) {
        this.registeredIncomingPackets.remove(channel);
    }
    
    public boolean isRegistered(final String channel) {
        return this.registeredIncomingPackets.containsKey(channel);
    }
    
    public T parse(final String channel, final byte[] packet) {
        final IncomingPacketWrapper<P, T> wrapper = this.registeredIncomingPackets.get(channel);
        if (wrapper == null) {
            return null;
        }
        final Class<? extends Packet> packetClass = wrapper.packetClass();
        if (packetClass == null) {
            return null;
        }
        Packet packetInstance = null;
        try {
            packetInstance = (Packet)packetClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            packetInstance.read(ByteStreams.newDataInput(packet));
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        return (T)packetInstance;
    }
    
    public void receive(final P player, final String channel, final byte[] packet) {
        final T parsed = this.parse(channel, packet);
        if (parsed != null) {
            this.registeredIncomingPackets.get(channel).onReceive(player, parsed);
        }
    }
    
    public void onShutdown() {
        for (final String channel : this.registeredIncomingPackets.keySet()) {
            this.unregister(channel);
        }
    }
}
