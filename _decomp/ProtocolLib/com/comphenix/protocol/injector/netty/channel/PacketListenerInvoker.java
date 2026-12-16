// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import com.comphenix.protocol.wrappers.WrappedChatComponent;
import io.netty.channel.ChannelHandlerContext;
import java.lang.reflect.Parameter;
import java.util.List;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Method;
import com.comphenix.protocol.ProtocolLogger;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.concurrent.atomic.AtomicReference;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class PacketListenerInvoker
{
    private static final Class<?> PACKET_LISTENER_CLASS;
    private static final Class<?> GAME_PACKET_LISTENER_CLASS;
    private static final Class<?> COMMON_PACKET_LISTENER_CLASS;
    private static final Class<?> PREFERRED_PACKET_LISTENER_CLASS;
    private static final MethodAccessor PACKET_LISTENER_SEND;
    private static final MethodAccessor PACKET_LISTENER_DISCONNECT;
    private static final boolean DOES_PACKET_LISTENER_DISCONNECT_USE_COMPONENT;
    private static final MethodAccessor NETWORK_MANAGER_SEND;
    private static final MethodAccessor NETWORK_MANAGER_READ;
    private static final MethodAccessor NETWORK_MANAGER_DISCONNECT;
    private static final MethodAccessor NETWORK_MANAGER_PACKET_LISTENER;
    private final Object networkManager;
    private final AtomicReference<Object> packetListener;
    
    public static void ensureStaticInitializedWithoutError() {
    }
    
    private static MethodAccessor getPacketListenerSend() {
        final FuzzyReflection packetListener = FuzzyReflection.fromClass(PacketListenerInvoker.PREFERRED_PACKET_LISTENER_CLASS);
        final List<Method> send = packetListener.getMethodList(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getPacketClass(), 0).build());
        if (send.isEmpty()) {
            ProtocolLogger.debug("Can't get packet listener send method", new Object[0]);
            return null;
        }
        return Accessors.getMethodAccessor(send.get(0));
    }
    
    private static MethodAccessor getPacketListenerDisconnect() {
        final FuzzyReflection packetListener = FuzzyReflection.fromClass(PacketListenerInvoker.PREFERRED_PACKET_LISTENER_CLASS);
        List<Method> disconnect = packetListener.getMethodList(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getIChatBaseComponentClass(), 0).build());
        if (disconnect.isEmpty()) {
            disconnect = packetListener.getMethodList(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().nameRegex("disconnect.*").parameterCount(1).parameterExactType(String.class, 0).build());
        }
        if (disconnect.isEmpty()) {
            ProtocolLogger.debug("Can't get packet listener disconnect method", new Object[0]);
            return null;
        }
        return Accessors.getMethodAccessor(disconnect.get(0));
    }
    
    private static boolean doesPacketListenerDisconnectUseComponent() {
        if (PacketListenerInvoker.PACKET_LISTENER_DISCONNECT != null) {
            final Parameter reason = PacketListenerInvoker.PACKET_LISTENER_DISCONNECT.getMethod().getParameters()[0];
            return MinecraftReflection.isIChatBaseComponent(reason.getClass());
        }
        return false;
    }
    
    private static MethodAccessor getNetworkManagerSend() {
        final FuzzyReflection networkManager = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass());
        final Method send = networkManager.getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getPacketClass(), 0).build());
        return Accessors.getMethodAccessor(send);
    }
    
    private static MethodAccessor getNetworkManagerRead() {
        final FuzzyReflection networkManager = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass(), true);
        final Method read = networkManager.getMethodByParameters("read", ChannelHandlerContext.class, MinecraftReflection.getPacketClass());
        return Accessors.getMethodAccessor(read);
    }
    
    private static MethodAccessor getNetworkManagerDisconnect() {
        final FuzzyReflection networkManager = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass());
        final Method disconnect = networkManager.getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getIChatBaseComponentClass(), 0).build());
        return Accessors.getMethodAccessor(disconnect);
    }
    
    private static MethodAccessor getNetworkManagerPacketListener() {
        final FuzzyReflection networkManager = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass());
        final Method packetListener = networkManager.getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeExact(PacketListenerInvoker.PACKET_LISTENER_CLASS).parameterCount(0).build());
        return Accessors.getMethodAccessor(packetListener);
    }
    
    PacketListenerInvoker(final Object networkManager) {
        this.packetListener = new AtomicReference<Object>(null);
        if (!MinecraftReflection.is(MinecraftReflection.getNetworkManagerClass(), networkManager)) {
            throw new IllegalArgumentException("Given NetworkManager isn't an isntance of NetworkManager");
        }
        this.networkManager = networkManager;
    }
    
    private Object getPacketListener() {
        final Object packetListener = PacketListenerInvoker.NETWORK_MANAGER_PACKET_LISTENER.invoke(this.networkManager, new Object[0]);
        if (!this.packetListener.compareAndSet(packetListener, packetListener)) {
            if (PacketListenerInvoker.PREFERRED_PACKET_LISTENER_CLASS.isInstance(packetListener)) {
                this.packetListener.set(packetListener);
            }
            else {
                this.packetListener.set(null);
            }
        }
        return this.packetListener.get();
    }
    
    public void send(final Object packet) {
        final Object packetListener = this.getPacketListener();
        if (PacketListenerInvoker.PACKET_LISTENER_SEND != null && packetListener != null) {
            PacketListenerInvoker.PACKET_LISTENER_SEND.invoke(packetListener, packet);
        }
        else {
            PacketListenerInvoker.NETWORK_MANAGER_SEND.invoke(this.networkManager, packet);
        }
    }
    
    public void read(final Object packet) {
        PacketListenerInvoker.NETWORK_MANAGER_READ.invoke(this.networkManager, null, packet);
    }
    
    public void disconnect(final String reason) {
        final Object packetListener = this.getPacketListener();
        final boolean hasPacketListener = PacketListenerInvoker.PACKET_LISTENER_DISCONNECT != null && packetListener != null;
        Object wrapped = reason;
        if (!hasPacketListener || PacketListenerInvoker.DOES_PACKET_LISTENER_DISCONNECT_USE_COMPONENT) {
            wrapped = WrappedChatComponent.fromText(reason).getHandle();
        }
        if (hasPacketListener) {
            PacketListenerInvoker.PACKET_LISTENER_DISCONNECT.invoke(packetListener, wrapped);
        }
        else {
            PacketListenerInvoker.NETWORK_MANAGER_DISCONNECT.invoke(this.networkManager, wrapped);
        }
    }
    
    static {
        PACKET_LISTENER_CLASS = MinecraftReflection.getMinecraftClass("network.PacketListener", "PacketListener");
        GAME_PACKET_LISTENER_CLASS = MinecraftReflection.getPlayerConnectionClass();
        COMMON_PACKET_LISTENER_CLASS = MinecraftReflection.getNullableNMS("server.network.ServerCommonPacketListenerImpl", new String[0]);
        PREFERRED_PACKET_LISTENER_CLASS = ((PacketListenerInvoker.COMMON_PACKET_LISTENER_CLASS != null) ? PacketListenerInvoker.COMMON_PACKET_LISTENER_CLASS : PacketListenerInvoker.GAME_PACKET_LISTENER_CLASS);
        PACKET_LISTENER_SEND = getPacketListenerSend();
        PACKET_LISTENER_DISCONNECT = getPacketListenerDisconnect();
        DOES_PACKET_LISTENER_DISCONNECT_USE_COMPONENT = doesPacketListenerDisconnectUseComponent();
        NETWORK_MANAGER_SEND = getNetworkManagerSend();
        NETWORK_MANAGER_READ = getNetworkManagerRead();
        NETWORK_MANAGER_DISCONNECT = getNetworkManagerDisconnect();
        NETWORK_MANAGER_PACKET_LISTENER = getNetworkManagerPacketListener();
    }
}
