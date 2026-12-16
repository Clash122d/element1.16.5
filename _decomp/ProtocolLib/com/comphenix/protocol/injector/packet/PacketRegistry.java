// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.packet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.Set;
import javax.annotation.Nullable;
import java.util.Optional;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.lang.reflect.Type;
import com.comphenix.protocol.wrappers.WrappedStreamCodec;
import java.util.List;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Modifier;
import com.comphenix.protocol.ProtocolLogger;
import java.util.HashMap;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.fuzzy.FuzzyClassContract;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.Iterator;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.Map;
import java.util.LinkedHashMap;

public class PacketRegistry
{
    private static volatile boolean INITIALIZED;
    protected static final Class<?> ENUM_PROTOCOL;
    protected static volatile Register REGISTER;
    private static final Object registryLock;
    
    static void reset() {
        synchronized (PacketRegistry.registryLock) {
            PacketRegistry.INITIALIZED = false;
        }
    }
    
    public static synchronized void synchronize() {
        if (PacketRegistry.REGISTER.isOutdated()) {
            initialize();
        }
    }
    
    protected static synchronized Register createOldRegister() {
        final Object[] protocols = (Object[])PacketRegistry.ENUM_PROTOCOL.getEnumConstants();
        final Map<Object, Map<Integer, Class<?>>> serverMaps = new LinkedHashMap<Object, Map<Integer, Class<?>>>();
        final Map<Object, Map<Integer, Class<?>>> clientMaps = new LinkedHashMap<Object, Map<Integer, Class<?>>>();
        final Register result = new Register();
        StructureModifier<Object> modifier = null;
        for (final Object protocol : protocols) {
            if (modifier == null) {
                modifier = new StructureModifier<Object>(protocol.getClass().getSuperclass());
            }
            final StructureModifier<Map<Object, Map<Integer, Class<?>>>> maps = modifier.withTarget(protocol).withType(Map.class);
            for (final Map.Entry<Object, Map<Integer, Class<?>>> entry : maps.read(0).entrySet()) {
                final String direction = entry.getKey().toString();
                if (direction.contains("CLIENTBOUND")) {
                    serverMaps.put(protocol, entry.getValue());
                }
                else {
                    if (!direction.contains("SERVERBOUND")) {
                        continue;
                    }
                    clientMaps.put(protocol, entry.getValue());
                }
            }
        }
        for (final Object map : serverMaps.values()) {
            result.addContainer(new MapContainer(map));
        }
        for (final Object map : clientMaps.values()) {
            result.addContainer(new MapContainer(map));
        }
        for (final Object protocol : protocols) {
            final Enum<?> enumProtocol = (Enum<?>)protocol;
            final PacketType.Protocol equivalent = PacketType.Protocol.fromVanilla(enumProtocol);
            if (serverMaps.containsKey(protocol)) {
                associatePackets(result, serverMaps.get(protocol), equivalent, PacketType.Sender.SERVER);
            }
            if (clientMaps.containsKey(protocol)) {
                associatePackets(result, clientMaps.get(protocol), equivalent, PacketType.Sender.CLIENT);
            }
        }
        return result;
    }
    
    private static synchronized Register createRegisterV1_15_0() {
        final Object[] protocols = (Object[])PacketRegistry.ENUM_PROTOCOL.getEnumConstants();
        final Map<Object, Map<Class<?>, Integer>> serverMaps = new LinkedHashMap<Object, Map<Class<?>, Integer>>();
        final Map<Object, Map<Class<?>, Integer>> clientMaps = new LinkedHashMap<Object, Map<Class<?>, Integer>>();
        final Register result = new Register();
        Field mainMapField = null;
        Field packetMapField = null;
        Field holderClassField = null;
        for (final Object protocol : protocols) {
            if (mainMapField == null) {
                final FuzzyReflection fuzzy = FuzzyReflection.fromClass(protocol.getClass(), true);
                mainMapField = fuzzy.getField(FuzzyFieldContract.newBuilder().banModifier(8).requireModifier(16).typeDerivedOf(Map.class).build());
                mainMapField.setAccessible(true);
            }
            Map<Object, Object> directionMap;
            try {
                directionMap = (Map)mainMapField.get(protocol);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException("Failed to access packet map", ex);
            }
            for (final Map.Entry<Object, Object> entry : directionMap.entrySet()) {
                final Object holder = entry.getValue();
                if (packetMapField == null) {
                    Class<?> packetHolderClass = holder.getClass();
                    if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                        final FuzzyReflection holderFuzzy = FuzzyReflection.fromClass(packetHolderClass, true);
                        holderClassField = holderFuzzy.getField(FuzzyFieldContract.newBuilder().banModifier(8).requireModifier(16).typeMatches(FuzzyClassContract.newBuilder().method(FuzzyMethodContract.newBuilder().returnTypeExact(MinecraftReflection.getPacketClass()).parameterCount(2).parameterExactType(Integer.TYPE, 0).parameterExactType(MinecraftReflection.getPacketDataSerializerClass(), 1).build()).build()).build());
                        holderClassField.setAccessible(true);
                        packetHolderClass = holderClassField.getType();
                    }
                    final FuzzyReflection fuzzy2 = FuzzyReflection.fromClass(packetHolderClass, true);
                    packetMapField = fuzzy2.getField(FuzzyFieldContract.newBuilder().banModifier(8).requireModifier(16).typeDerivedOf(Map.class).build());
                    packetMapField.setAccessible(true);
                }
                Object holderInstance = holder;
                if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                    try {
                        holderInstance = holderClassField.get(holder);
                    }
                    catch (final ReflectiveOperationException ex2) {
                        throw new RuntimeException("Failed to access packet map", ex2);
                    }
                }
                Map<Class<?>, Integer> packetMap;
                try {
                    packetMap = (Map)packetMapField.get(holderInstance);
                }
                catch (final ReflectiveOperationException ex3) {
                    throw new RuntimeException("Failed to access packet map", ex3);
                }
                final String direction = entry.getKey().toString();
                if (direction.contains("CLIENTBOUND")) {
                    serverMaps.put(protocol, packetMap);
                }
                else {
                    if (!direction.contains("SERVERBOUND")) {
                        continue;
                    }
                    clientMaps.put(protocol, packetMap);
                }
            }
        }
        for (final Object protocol : protocols) {
            final Enum<?> enumProtocol = (Enum<?>)protocol;
            final PacketType.Protocol equivalent = PacketType.Protocol.fromVanilla(enumProtocol);
            if (serverMaps.containsKey(protocol)) {
                associatePackets(result, reverse(serverMaps.get(protocol)), equivalent, PacketType.Sender.SERVER);
            }
            if (clientMaps.containsKey(protocol)) {
                associatePackets(result, reverse(clientMaps.get(protocol)), equivalent, PacketType.Sender.CLIENT);
            }
        }
        return result;
    }
    
    private static synchronized Register createRegisterV1_20_5() {
        final Object[] protocols = (Object[])PacketRegistry.ENUM_PROTOCOL.getEnumConstants();
        final Map<Object, Class<?>> packetTypeMap = new HashMap<Object, Class<?>>();
        final String[] packetTypesClassNames = { "common.CommonPacketTypes", "configuration.ConfigurationPacketTypes", "cookie.CookiePacketTypes", "game.GamePacketTypes", "handshake.HandshakePacketTypes", "login.LoginPacketTypes", "ping.PingPacketTypes", "status.StatusPacketTypes" };
        final Class<?> packetTypeClass = MinecraftReflection.getMinecraftClass("network.protocol.PacketType");
        for (final String packetTypesClassName : packetTypesClassNames) {
            final Class<?> packetTypesClass = MinecraftReflection.getOptionalNMS("network.protocol." + packetTypesClassName, new String[0]).orElse(null);
            if (packetTypesClass == null) {
                ProtocolLogger.debug("Can't find PacketType class: {0}, will skip it", packetTypesClassName);
            }
            else {
                for (final Field field : packetTypesClass.getDeclaredFields()) {
                    try {
                        if (Modifier.isFinal(field.getModifiers()) && Modifier.isStatic(field.getModifiers())) {
                            final Object packetType = field.get(null);
                            if (packetTypeClass.isInstance(packetType)) {
                                final Type packet = ((ParameterizedType)field.getGenericType()).getActualTypeArguments()[0];
                                if (packet instanceof Class) {
                                    packetTypeMap.put(packetType, (Class)packet);
                                }
                            }
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        final Map<Object, Map<Class<?>, Integer>> serverMaps = new LinkedHashMap<Object, Map<Class<?>, Integer>>();
        final Map<Object, Map<Class<?>, Integer>> clientMaps = new LinkedHashMap<Object, Map<Class<?>, Integer>>();
        final Register result = new Register();
        final String[] protocolClassNames = { "configuration.ConfigurationProtocols", "game.GameProtocols", "handshake.HandshakeProtocols", "login.LoginProtocols", "status.StatusProtocols" };
        final Class<?> protocolInfoClass = MinecraftReflection.getProtocolInfoClass();
        final Class<?> protocolInfoUnboundClass = MinecraftReflection.getProtocolInfoUnboundClass();
        final Class<?> streamCodecClass = MinecraftReflection.getStreamCodecClass();
        final Class<?> idCodecClass = MinecraftReflection.getMinecraftClass("network.codec.IdDispatchCodec");
        final Class<?> idCodecEntryClass = MinecraftReflection.getMinecraftClass("network.codec.IdDispatchCodec$Entry", "network.codec.IdDispatchCodec$b");
        final Class<?> protocolDirectionClass = MinecraftReflection.getPacketFlowClass();
        final Function<?, ?> emptyFunction = input -> input;
        final FuzzyReflection protocolInfoReflection = FuzzyReflection.fromClass(protocolInfoClass);
        final MethodAccessor protocolAccessor = Accessors.getMethodAccessor(protocolInfoReflection.getMethodByReturnTypeAndParameters("id", MinecraftReflection.getEnumProtocolClass(), (Class<?>[])new Class[0]));
        final MethodAccessor directionAccessor = Accessors.getMethodAccessor(protocolInfoReflection.getMethodByReturnTypeAndParameters("flow", protocolDirectionClass, (Class<?>[])new Class[0]));
        final MethodAccessor codecAccessor = Accessors.getMethodAccessor(protocolInfoReflection.getMethodByReturnTypeAndParameters("codec", streamCodecClass, (Class<?>[])new Class[0]));
        final MethodAccessor bindAccessor = Accessors.getMethodAccessor(FuzzyReflection.fromClass(protocolInfoUnboundClass).getMethodByReturnTypeAndParameters("bind", protocolInfoClass, Function.class));
        final FuzzyReflection idCodecReflection = FuzzyReflection.fromClass(idCodecClass, true);
        final FieldAccessor byIdAccessor = Accessors.getFieldAccessor(idCodecReflection.getField(FuzzyFieldContract.newBuilder().typeDerivedOf(List.class).build()));
        final FieldAccessor toIdAccessor = Accessors.getFieldAccessor(idCodecReflection.getField(FuzzyFieldContract.newBuilder().typeDerivedOf(Map.class).build()));
        final FuzzyReflection idCodecEntryReflection = FuzzyReflection.fromClass(idCodecEntryClass, true);
        final MethodAccessor idCodecEntryTypeAccessor = Accessors.getMethodAccessor(idCodecEntryReflection.getMethodByReturnTypeAndParameters("type", Object.class, (Class<?>[])new Class[0]));
        final MethodAccessor idCodecEntrySerializerAccessor = Accessors.getMethodAccessor(idCodecEntryReflection.getMethodByReturnTypeAndParameters("serializer", streamCodecClass, (Class<?>[])new Class[0]));
        for (final String protocolClassName : protocolClassNames) {
            final Class<?> protocolClass = MinecraftReflection.getOptionalNMS("network.protocol." + protocolClassName, new String[0]).orElse(null);
            if (protocolClass == null) {
                ProtocolLogger.debug("Can't find protocol class: {0}, will skip it", protocolClassName);
            }
            else {
                for (final Field field2 : protocolClass.getDeclaredFields()) {
                    try {
                        if (Modifier.isFinal(field2.getModifiers()) && Modifier.isStatic(field2.getModifiers())) {
                            Object protocolInfo = field2.get(null);
                            if (protocolInfoUnboundClass.isInstance(protocolInfo)) {
                                protocolInfo = bindAccessor.invoke(protocolInfo, emptyFunction);
                            }
                            if (protocolInfoClass.isInstance(protocolInfo)) {
                                final Object codec = codecAccessor.invoke(protocolInfo, new Object[0]);
                                if (idCodecClass.isInstance(codec)) {
                                    final Map<Class<?>, Integer> packetMap = new HashMap<Class<?>, Integer>();
                                    final List<Object> serializerList = (List<Object>)byIdAccessor.get(codec);
                                    final Map<Object, Integer> packetTypeIdMap = (Map<Object, Integer>)toIdAccessor.get(codec);
                                    for (final Map.Entry<Object, Integer> entry : packetTypeIdMap.entrySet()) {
                                        final Class<?> packetClass = packetTypeMap.get(entry.getKey());
                                        if (packetClass == null) {
                                            throw new RuntimeException("packetType missing packet " + entry.getKey());
                                        }
                                        packetMap.put(packetClass, entry.getValue());
                                    }
                                    for (final Object entry2 : serializerList) {
                                        final Object packetType2 = idCodecEntryTypeAccessor.invoke(entry2, new Object[0]);
                                        final Class<?> packetClass2 = packetTypeMap.get(packetType2);
                                        if (packetClass2 == null) {
                                            throw new RuntimeException("packetType missing packet " + packetType2);
                                        }
                                        final Object serializer = idCodecEntrySerializerAccessor.invoke(entry2, new Object[0]);
                                        result.classToCodec.put(packetClass2, new WrappedStreamCodec(serializer));
                                    }
                                    final Object protocol = protocolAccessor.invoke(protocolInfo, new Object[0]);
                                    final String direction = directionAccessor.invoke(protocolInfo, new Object[0]).toString();
                                    if (direction.contains("CLIENTBOUND")) {
                                        serverMaps.put(protocol, packetMap);
                                    }
                                    else if (direction.contains("SERVERBOUND")) {
                                        clientMaps.put(protocol, packetMap);
                                    }
                                }
                            }
                        }
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        for (final Object protocol2 : protocols) {
            final Enum<?> enumProtocol = (Enum<?>)protocol2;
            final PacketType.Protocol equivalent = PacketType.Protocol.fromVanilla(enumProtocol);
            if (serverMaps.containsKey(protocol2)) {
                associatePackets(result, reverse(serverMaps.get(protocol2)), equivalent, PacketType.Sender.SERVER);
            }
            if (clientMaps.containsKey(protocol2)) {
                associatePackets(result, reverse(clientMaps.get(protocol2)), equivalent, PacketType.Sender.CLIENT);
            }
        }
        return result;
    }
    
    private static <K, V> Map<V, K> reverse(final Map<K, V> map) {
        final Map<V, K> newMap = new HashMap<V, K>(map.size());
        for (final Map.Entry<K, V> entry : map.entrySet()) {
            newMap.put(entry.getValue(), entry.getKey());
        }
        return newMap;
    }
    
    protected static void associatePackets(final Register register, final Map<Integer, Class<?>> lookup, final PacketType.Protocol protocol, final PacketType.Sender sender) {
        for (final Map.Entry<Integer, Class<?>> entry : lookup.entrySet()) {
            final int packetId = entry.getKey();
            final Class<?> packetClass = entry.getValue();
            final PacketType type = PacketType.fromCurrent(protocol, sender, packetId, packetClass);
            try {
                register.registerPacket(type, packetClass, sender);
            }
            catch (final Exception ex) {
                ProtocolLogger.debug("Encountered an exception associating packet " + type, ex);
            }
        }
    }
    
    private static void associate(final PacketType type, final Class<?> clazz) {
        if (clazz != null) {
            PacketRegistry.REGISTER.typeToClass.put(type, Optional.of(clazz));
            PacketRegistry.REGISTER.classToType.put(clazz, type);
        }
        else {
            PacketRegistry.REGISTER.typeToClass.put(type, Optional.empty());
        }
    }
    
    static void initialize() {
        if (PacketRegistry.INITIALIZED) {
            return;
        }
        synchronized (PacketRegistry.registryLock) {
            if (PacketRegistry.INITIALIZED) {
                return;
            }
            if (MinecraftVersion.v1_20_5.atOrAbove()) {
                PacketRegistry.REGISTER = createRegisterV1_20_5();
            }
            else if (MinecraftVersion.BEE_UPDATE.atOrAbove()) {
                PacketRegistry.REGISTER = createRegisterV1_15_0();
            }
            else {
                PacketRegistry.REGISTER = createOldRegister();
            }
            PacketRegistry.INITIALIZED = true;
        }
    }
    
    @Nullable
    public static WrappedStreamCodec getStreamCodec(final Class<?> packetClass) {
        initialize();
        return PacketRegistry.REGISTER.classToCodec.get(packetClass);
    }
    
    public static boolean isSupported(final PacketType type) {
        initialize();
        return tryGetPacketClass(type).isPresent();
    }
    
    public static Set<PacketType> getServerPacketTypes() {
        initialize();
        synchronize();
        return Collections.unmodifiableSet((Set<? extends PacketType>)PacketRegistry.REGISTER.serverPackets);
    }
    
    public static Set<PacketType> getClientPacketTypes() {
        initialize();
        synchronize();
        return Collections.unmodifiableSet((Set<? extends PacketType>)PacketRegistry.REGISTER.clientPackets);
    }
    
    private static Class<?> searchForPacket(final List<String> classNames) {
        for (final String name : classNames) {
            try {
                final Class<?> clazz = MinecraftReflection.getMinecraftClass(name);
                if (MinecraftReflection.getPacketClass().isAssignableFrom(clazz) && !Modifier.isAbstract(clazz.getModifiers())) {
                    return clazz;
                }
                continue;
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    @Deprecated
    public static Class<?> getPacketClassFromType(final PacketType type, final boolean forceVanilla) {
        return getPacketClassFromType(type);
    }
    
    public static Optional<Class<?>> tryGetPacketClass(final PacketType type) {
        initialize();
        final Optional<Class<?>> res = PacketRegistry.REGISTER.typeToClass.get(type);
        if (res == null) {
            Class<?> clazz = searchForPacket(type.getClassNames());
            if (clazz != null) {
                ProtocolLogger.warnAbove(type.getCurrentVersion(), "Updating associated class for {0} to {1}", type.name(), clazz);
            }
            associate(type, clazz);
            if (clazz != null && MinecraftReflection.isBundleDelimiter(clazz)) {
                clazz = MinecraftReflection.getPackedBundlePacketClass().orElseThrow(() -> new IllegalStateException("Packet bundle class not found."));
            }
            return Optional.ofNullable(clazz);
        }
        if (res.isPresent() && MinecraftReflection.isBundleDelimiter(res.get())) {
            return MinecraftReflection.getPackedBundlePacketClass();
        }
        return res;
    }
    
    public static Class<?> getPacketClassFromType(final PacketType type) {
        return tryGetPacketClass(type).orElseThrow(() -> {
            new IllegalArgumentException("Could not find packet for type " + type.name());
            return;
        });
    }
    
    @Deprecated
    public static PacketType getPacketType(final Class<?> packet) {
        initialize();
        if (MinecraftReflection.isBundlePacket(packet)) {
            return PacketType.Play.Server.BUNDLE;
        }
        return PacketRegistry.REGISTER.classToType.get(packet);
    }
    
    public static PacketType getPacketType(final PacketType.Protocol protocol, final Class<?> packet) {
        initialize();
        if (MinecraftReflection.isBundlePacket(packet)) {
            return PacketType.Play.Server.BUNDLE;
        }
        if (!MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
            return getPacketType(packet);
        }
        final Map<Class<?>, PacketType> classToTypesForProtocol = PacketRegistry.REGISTER.protocolClassToType.get(protocol);
        return (classToTypesForProtocol == null) ? null : classToTypesForProtocol.get(packet);
    }
    
    @Deprecated
    public static PacketType getPacketType(final Class<?> packet, final PacketType.Sender sender) {
        return getPacketType(packet);
    }
    
    static {
        PacketRegistry.INITIALIZED = false;
        ENUM_PROTOCOL = MinecraftReflection.getEnumProtocolClass();
        registryLock = new Object();
    }
    
    private static class Register
    {
        final Map<PacketType, Optional<Class<?>>> typeToClass;
        final Map<Class<?>, PacketType> classToType;
        final Map<Class<?>, WrappedStreamCodec> classToCodec;
        final Map<PacketType.Protocol, Map<Class<?>, PacketType>> protocolClassToType;
        volatile Set<PacketType> serverPackets;
        volatile Set<PacketType> clientPackets;
        final List<MapContainer> containers;
        
        public Register() {
            this.typeToClass = new ConcurrentHashMap<PacketType, Optional<Class<?>>>();
            this.classToType = new ConcurrentHashMap<Class<?>, PacketType>();
            this.classToCodec = new ConcurrentHashMap<Class<?>, WrappedStreamCodec>();
            this.protocolClassToType = new ConcurrentHashMap<PacketType.Protocol, Map<Class<?>, PacketType>>();
            this.serverPackets = new HashSet<PacketType>();
            this.clientPackets = new HashSet<PacketType>();
            this.containers = new ArrayList<MapContainer>();
        }
        
        public void registerPacket(final PacketType type, final Class<?> clazz, final PacketType.Sender sender) {
            this.typeToClass.put(type, Optional.of(clazz));
            this.classToType.put(clazz, type);
            this.protocolClassToType.computeIfAbsent(type.getProtocol(), __ -> new ConcurrentHashMap()).put(clazz, type);
            if (sender == PacketType.Sender.CLIENT) {
                this.clientPackets.add(type);
            }
            else {
                this.serverPackets.add(type);
            }
        }
        
        public void addContainer(final MapContainer container) {
            this.containers.add(container);
        }
        
        public boolean isOutdated() {
            for (final MapContainer container : this.containers) {
                if (container.hasChanged()) {
                    return true;
                }
            }
            return false;
        }
    }
}
