// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import java.util.concurrent.ConcurrentHashMap;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import java.util.Objects;
import com.comphenix.protocol.utility.MinecraftRegistryAccess;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import java.security.PublicKey;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.implementation.FixedValue;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.protocol.utility.MinecraftMethods;
import com.comphenix.protocol.utility.ByteBuddyFactory;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.wrappers.WrappedStreamCodec;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.List;
import com.comphenix.protocol.reflect.instances.DefaultInstances;
import com.comphenix.protocol.utility.MinecraftVersion;
import io.netty.buffer.Unpooled;
import com.comphenix.protocol.injector.packet.KnownPacketData;
import com.comphenix.protocol.utility.ZeroBuffer;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import com.comphenix.protocol.reflect.instances.InstanceCreator;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftReflection;
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.PacketType;
import java.util.function.Supplier;
import java.util.Optional;
import java.util.Map;

public class StructureCache
{
    private static final Map<Class<?>, Optional<Supplier<Object>>> CACHED_INSTANCE_CREATORS;
    private static final Map<PacketType, StructureModifier<Object>> STRUCTURE_MODIFIER_CACHE;
    private static final Object TRICK_INIT_LOCK;
    private static boolean TRICK_TRIED;
    private static Function<ByteBuf, Object> TRICKED_DATA_SERIALIZER_BASE;
    private static Supplier<Object> TRICKED_DATA_SERIALIZER_JSON;
    
    @Deprecated
    public static Object newPacket(final Class<?> packetClass) {
        return newInstance(packetClass);
    }
    
    public static boolean canCreateInstance(final Class<?> clazz) {
        final Optional<Supplier<Object>> creator = StructureCache.CACHED_INSTANCE_CREATORS.computeIfAbsent(clazz, x -> Optional.ofNullable(determineBestCreator(clazz)));
        return creator.isPresent();
    }
    
    public static Object newInstance(final Class<?> clazz) {
        final Optional<Supplier<Object>> creator = StructureCache.CACHED_INSTANCE_CREATORS.computeIfAbsent(clazz, x -> Optional.ofNullable(determineBestCreator(clazz)));
        if (!creator.isPresent()) {
            throw new IllegalArgumentException("Cannot create instance of " + clazz);
        }
        return creator.get().get();
    }
    
    static Supplier<Object> determineBestCreator(final Class<?> clazz) {
        if (MinecraftReflection.isPacketClass(clazz)) {
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(clazz, false);
            final List<Field> singletons = fuzzy.getFieldList(FuzzyFieldContract.newBuilder().typeExact(clazz).requireModifier(8).requireModifier(1).build());
            if (singletons.size() == 1) {
                final FieldAccessor accessor = Accessors.getFieldAccessor(singletons.get(0));
                try {
                    accessor.get(null);
                    return () -> accessor.get(null);
                }
                catch (final Exception ex2) {}
            }
        }
        try {
            final InstanceCreator creator = InstanceCreator.forClass(clazz);
            if (creator.get() != null) {
                return creator;
            }
        }
        catch (final Exception ex3) {}
        final WrappedStreamCodec streamCodec = PacketRegistry.getStreamCodec(clazz);
        Object serializer = null;
        if (streamCodec != null && tryInitTrickDataSerializer()) {
            try {
                serializer = StructureCache.TRICKED_DATA_SERIALIZER_BASE.apply(new ZeroBuffer());
                streamCodec.decode(serializer);
                return () -> streamCodec.decode(serializer);
            }
            catch (final Exception ex) {
                try {
                    byte[] data;
                    if (clazz.equals(PacketType.Play.Server.MAP_CHUNK.getPacketClass())) {
                        data = KnownPacketData.MAP_CHUNK;
                    }
                    else {
                        if (!clazz.equals(PacketType.Play.Server.SCOREBOARD_OBJECTIVE.getPacketClass())) {
                            throw ex;
                        }
                        data = KnownPacketData.SCOREBOARD_OBJECTIVE;
                    }
                    final Object serializer2 = StructureCache.TRICKED_DATA_SERIALIZER_BASE.apply(Unpooled.copiedBuffer(data));
                    streamCodec.decode(serializer2);
                    return () -> {
                        ((ByteBuf)serializer).readerIndex(0);
                        return streamCodec.decode(serializer);
                    };
                }
                catch (final Exception ignored1) {
                    try {
                        final Object serializer2 = StructureCache.TRICKED_DATA_SERIALIZER_JSON.get();
                        streamCodec.decode(serializer2);
                        return () -> streamCodec.decode(serializer);
                    }
                    catch (final Exception ex4) {}
                }
            }
        }
        if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
            final ConstructorAccessor serializerAccessor = Accessors.getConstructorAccessorOrNull(clazz, MinecraftReflection.getPacketDataSerializerClass());
            if (serializerAccessor != null && tryInitTrickDataSerializer()) {
                try {
                    final Object serializer3 = StructureCache.TRICKED_DATA_SERIALIZER_BASE.apply(new ZeroBuffer());
                    serializerAccessor.invoke(serializer3);
                    return () -> serializerAccessor.invoke(serializer);
                }
                catch (final Exception ignored2) {
                    try {
                        final Object serializer2 = StructureCache.TRICKED_DATA_SERIALIZER_JSON.get();
                        serializerAccessor.invoke(serializer2);
                        return () -> serializerAccessor.invoke(serializer);
                    }
                    catch (final Exception ex5) {}
                }
            }
        }
        final Object instance = DefaultInstances.DEFAULT.create(clazz);
        if (instance == null) {
            return null;
        }
        return () -> DefaultInstances.DEFAULT.create(clazz);
    }
    
    public static Object newPacket(final PacketType type) {
        return newPacket(PacketRegistry.getPacketClassFromType(type));
    }
    
    @Deprecated
    public static StructureModifier<Object> getStructure(final Class<?> packetType) {
        final PacketType type = PacketRegistry.getPacketType(packetType);
        Preconditions.checkNotNull((Object)type, (Object)("No packet type associated with " + packetType));
        return getStructure(type);
    }
    
    public static StructureModifier<Object> getStructure(final PacketType packetType) {
        Preconditions.checkNotNull((Object)packetType, (Object)"type cannot be null");
        return StructureCache.STRUCTURE_MODIFIER_CACHE.computeIfAbsent(packetType, type -> {
            Class<?> packetClass = PacketRegistry.getPacketClassFromType(type);
            if (MinecraftReflection.isBundleDelimiter(packetClass)) {
                packetClass = MinecraftReflection.getPackedBundlePacketClass().get();
            }
            return new StructureModifier(packetClass, MinecraftReflection.getPacketClass(), true);
        });
    }
    
    public static Object newNullDataSerializer() {
        tryInitTrickDataSerializer();
        return StructureCache.TRICKED_DATA_SERIALIZER_BASE.apply(new ZeroBuffer());
    }
    
    static void initTrickDataSerializer() {
        final Optional<Class<?>> registryByteBuf = MinecraftReflection.getRegistryFriendlyByteBufClass();
        final Object textCompound = WrappedChatComponent.fromText("").getHandle();
        final Object compound = Accessors.getConstructorAccessor(MinecraftReflection.getNBTCompoundClass(), (Class<?>[])new Class[0]).invoke(new Object[0]);
        final DynamicType.Builder<?> baseBuilder = ByteBuddyFactory.getInstance().createSubclass(registryByteBuf.orElse(MinecraftReflection.getPacketDataSerializerClass())).name(MinecraftMethods.class.getPackage().getName() + ".ProtocolLibTricksNmsDataSerializerBase").method(ElementMatchers.takesArguments(MinecraftReflection.getNBTReadLimiterClass()).and((ElementMatcher<? super Object>)ElementMatchers.returns(ElementMatchers.isSubTypeOf(MinecraftReflection.getNBTBaseClass())))).intercept(FixedValue.value(compound)).method(ElementMatchers.returns(MinecraftReflection.getIChatBaseComponentClass())).intercept(FixedValue.value(textCompound)).method(ElementMatchers.returns(PublicKey.class).and((ElementMatcher<? super Object>)ElementMatchers.takesNoArguments())).intercept(FixedValue.nullValue());
        final Class<?> serializerBase = baseBuilder.make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded();
        ConstructorAccessor accessor;
        if (registryByteBuf.isPresent()) {
            accessor = Accessors.getConstructorAccessor(FuzzyReflection.fromClass(serializerBase, true).getConstructor(FuzzyMethodContract.newBuilder().parameterDerivedOf(ByteBuf.class).parameterDerivedOf(MinecraftReflection.getRegistryAccessClass()).build()));
            StructureCache.TRICKED_DATA_SERIALIZER_BASE = (Function<ByteBuf, Object>)(buf -> accessor.invoke(buf, MinecraftRegistryAccess.get()));
        }
        else {
            accessor = Accessors.getConstructorAccessor(serializerBase, ByteBuf.class);
            Objects.requireNonNull(accessor);
            StructureCache.TRICKED_DATA_SERIALIZER_BASE = (Function<ByteBuf, Object>)(xva$0 -> rec$.invoke(xva$0));
        }
        final Class<?> withStringIntercept = baseBuilder.name(MinecraftMethods.class.getPackage().getName() + ".ProtocolLibTricksNmsDataSerializerJson").method(ElementMatchers.returns(String.class).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(Integer.TYPE))).intercept(FixedValue.value("{}")).make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded();
        if (registryByteBuf.isPresent()) {
            final ConstructorAccessor accessor2 = Accessors.getConstructorAccessor(FuzzyReflection.fromClass(withStringIntercept).getConstructor(FuzzyMethodContract.newBuilder().parameterDerivedOf(ByteBuf.class).parameterDerivedOf(MinecraftReflection.getRegistryAccessClass()).build()));
            StructureCache.TRICKED_DATA_SERIALIZER_JSON = (() -> accessor.invoke(new ZeroBuffer(), MinecraftRegistryAccess.get()));
        }
        else {
            final ConstructorAccessor accessor2 = Accessors.getConstructorAccessor(withStringIntercept, ByteBuf.class);
            StructureCache.TRICKED_DATA_SERIALIZER_JSON = (() -> accessor.invoke(new ZeroBuffer()));
        }
    }
    
    public static boolean tryInitTrickDataSerializer() {
        if (StructureCache.TRICK_TRIED) {
            return StructureCache.TRICKED_DATA_SERIALIZER_BASE != null;
        }
        synchronized (StructureCache.TRICK_INIT_LOCK) {
            if (StructureCache.TRICK_TRIED) {
                return StructureCache.TRICKED_DATA_SERIALIZER_BASE != null;
            }
            try {
                initTrickDataSerializer();
                return true;
            }
            catch (final Exception ex) {}
            finally {
                StructureCache.TRICK_TRIED = true;
            }
            return false;
        }
    }
    
    static {
        CACHED_INSTANCE_CREATORS = new ConcurrentHashMap<Class<?>, Optional<Supplier<Object>>>();
        STRUCTURE_MODIFIER_CACHE = new ConcurrentHashMap<PacketType, StructureModifier<Object>>();
        TRICK_INIT_LOCK = new Object();
        StructureCache.TRICK_TRIED = false;
    }
}
