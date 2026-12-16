// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.Iterator;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import io.netty.buffer.Unpooled;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.implementation.MethodDelegation;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.Origin;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.SuperCall;
import java.util.concurrent.Callable;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import java.lang.reflect.Constructor;
import io.netty.channel.ChannelHandlerContext;
import java.lang.reflect.Method;
import java.util.Optional;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public final class MinecraftMethods
{
    private static volatile MethodAccessor playerConnectionSendMethod;
    private static volatile MethodAccessor playerConnectionDisconnectMethod;
    private static volatile MethodAccessor networkManagerSend;
    private static volatile MethodAccessor networkManagerPacketRead;
    private static volatile MethodAccessor networkManagerDisconnect;
    private static volatile MethodAccessor packetReadByteBuf;
    private static volatile MethodAccessor packetWriteByteBuf;
    private static volatile ConstructorAccessor decoratedDataSerializerAccessor;
    private static volatile Function<ByteBuf, Object> friendlyBufBufConstructor;
    
    private MinecraftMethods() {
    }
    
    public static Function<ByteBuf, Object> getFriendlyBufBufConstructor() {
        if (MinecraftMethods.friendlyBufBufConstructor == null) {
            final Optional<Class<?>> registryByteBuf = MinecraftReflection.getRegistryFriendlyByteBufClass();
            if (registryByteBuf.isPresent()) {
                final ConstructorAccessor accessor = Accessors.getConstructorAccessor(FuzzyReflection.fromClass(registryByteBuf.get()).getConstructor(FuzzyMethodContract.newBuilder().parameterDerivedOf(ByteBuf.class).parameterDerivedOf(MinecraftReflection.getRegistryAccessClass()).build()));
                MinecraftMethods.friendlyBufBufConstructor = (Function<ByteBuf, Object>)(byteBuf -> accessor.invoke(byteBuf, MinecraftRegistryAccess.get()));
            }
            else {
                final ConstructorAccessor accessor = Accessors.getConstructorAccessor(MinecraftReflection.getPacketDataSerializerClass(), ByteBuf.class);
                MinecraftMethods.friendlyBufBufConstructor = (Function<ByteBuf, Object>)(byteBuf -> accessor.invoke(byteBuf));
            }
        }
        return MinecraftMethods.friendlyBufBufConstructor;
    }
    
    public static MethodAccessor getPlayerConnectionSendMethod() {
        if (MinecraftMethods.playerConnectionSendMethod == null) {
            final FuzzyReflection serverHandlerClass = FuzzyReflection.fromClass(MinecraftReflection.getPlayerConnectionClass());
            try {
                MinecraftMethods.playerConnectionSendMethod = Accessors.getMethodAccessor(serverHandlerClass.getMethod(FuzzyMethodContract.newBuilder().parameterCount(1).returnTypeVoid().parameterExactType(MinecraftReflection.getPacketClass(), 0).build()));
            }
            catch (final IllegalArgumentException e) {
                MinecraftMethods.playerConnectionSendMethod = Accessors.getMethodAccessor(serverHandlerClass.getMethod(FuzzyMethodContract.newBuilder().nameRegex("sendPacket.*").returnTypeVoid().parameterCount(1).build()));
            }
        }
        return MinecraftMethods.playerConnectionSendMethod;
    }
    
    public static MethodAccessor getPlayerConnectionDisconnectMethod() {
        if (MinecraftMethods.playerConnectionDisconnectMethod == null) {
            final FuzzyReflection playerConnectionClass = FuzzyReflection.fromClass(MinecraftReflection.getPlayerConnectionClass());
            if (MinecraftVersion.v1_21_0.atOrAbove()) {
                MinecraftMethods.playerConnectionDisconnectMethod = Accessors.getMethodAccessor(playerConnectionClass.getMethod(FuzzyMethodContract.newBuilder().returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getIChatBaseComponentClass(), 0).build()));
            }
            else {
                try {
                    MinecraftMethods.playerConnectionDisconnectMethod = Accessors.getMethodAccessor(playerConnectionClass.getMethod(FuzzyMethodContract.newBuilder().returnTypeVoid().nameRegex("disconnect.*").parameterCount(1).parameterExactType(String.class, 0).build()));
                }
                catch (final IllegalArgumentException e) {
                    final Method disconnect = playerConnectionClass.getMethodByParameters("disconnect", String.class);
                    MinecraftMethods.playerConnectionDisconnectMethod = Accessors.getMethodAccessor(disconnect);
                }
            }
        }
        return MinecraftMethods.playerConnectionDisconnectMethod;
    }
    
    public static MethodAccessor getNetworkManagerSendMethod() {
        if (MinecraftMethods.networkManagerSend == null) {
            final Method handleMethod = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass(), true).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getPacketClass(), 0).build());
            MinecraftMethods.networkManagerSend = Accessors.getMethodAccessor(handleMethod);
        }
        return MinecraftMethods.networkManagerSend;
    }
    
    public static MethodAccessor getNetworkManagerReadPacketMethod() {
        if (MinecraftMethods.networkManagerPacketRead == null) {
            final Method messageReceived = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass(), true).getMethodByParameters("packetRead", ChannelHandlerContext.class, MinecraftReflection.getPacketClass());
            MinecraftMethods.networkManagerPacketRead = Accessors.getMethodAccessor(messageReceived);
        }
        return MinecraftMethods.networkManagerPacketRead;
    }
    
    public static MethodAccessor getNetworkManagerDisconnectMethod() {
        if (MinecraftMethods.networkManagerDisconnect == null) {
            final Method handleMethod = FuzzyReflection.fromClass(MinecraftReflection.getNetworkManagerClass(), true).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterExactType(MinecraftReflection.getIChatBaseComponentClass(), 0).build());
            MinecraftMethods.networkManagerDisconnect = Accessors.getMethodAccessor(handleMethod);
        }
        return MinecraftMethods.networkManagerDisconnect;
    }
    
    @Deprecated
    public static MethodAccessor getPacketReadByteBufMethod() {
        initializePacket();
        return MinecraftMethods.packetReadByteBuf;
    }
    
    @Deprecated
    public static MethodAccessor getPacketWriteByteBufMethod() {
        initializePacket();
        return MinecraftMethods.packetWriteByteBuf;
    }
    
    private static Constructor<?> setupProxyConstructor() {
        try {
            return ByteBuddyFactory.getInstance().createSubclass(MinecraftReflection.getPacketDataSerializerClass()).name(MinecraftMethods.class.getPackage().getName() + ".PacketDecorator").method(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(Object.class))).intercept(MethodDelegation.to(new Object() {
                @RuntimeType
                public Object delegate(@SuperCall(nullIfImpossible = true) final Callable<?> zuper, @Origin final Method method) throws Exception {
                    if (method.getName().contains("read")) {
                        throw new ReadMethodException();
                    }
                    if (method.getName().contains("write")) {
                        throw new WriteMethodException();
                    }
                    return zuper.call();
                }
            })).make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded().getDeclaredConstructor(MinecraftReflection.getByteBufClass());
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException("Failed to find constructor!", e);
        }
    }
    
    private static void initializePacket() {
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            throw new IllegalStateException("can't access packet read/write method after 1.20.5");
        }
        if (MinecraftMethods.packetReadByteBuf == null || MinecraftMethods.packetWriteByteBuf == null) {
            if (MinecraftMethods.decoratedDataSerializerAccessor == null) {
                MinecraftMethods.decoratedDataSerializerAccessor = Accessors.getConstructorAccessor(setupProxyConstructor());
            }
            final Object serializerBacking = MinecraftMethods.decoratedDataSerializerAccessor.invoke(Unpooled.EMPTY_BUFFER);
            final Object decoratedSerializer = MinecraftMethods.decoratedDataSerializerAccessor.invoke(serializerBacking);
            final List<Method> candidates = FuzzyReflection.fromClass(MinecraftReflection.getPacketClass()).getMethodListByParameters(Void.TYPE, MinecraftReflection.getPacketDataSerializerClass());
            final Object dummyPacket = new PacketContainer(PacketType.Play.Client.CLOSE_WINDOW).getHandle();
            for (final Method candidate : candidates) {
                try {
                    candidate.invoke(dummyPacket, decoratedSerializer);
                }
                catch (final InvocationTargetException exception) {
                    if (exception.getCause() instanceof ReadMethodException) {
                        MinecraftMethods.packetReadByteBuf = Accessors.getMethodAccessor(candidate);
                    }
                    else {
                        if (!(exception.getCause() instanceof WriteMethodException)) {
                            continue;
                        }
                        MinecraftMethods.packetWriteByteBuf = Accessors.getMethodAccessor(candidate);
                    }
                }
                catch (final IllegalAccessException exception2) {
                    throw new RuntimeException("Unable to invoke " + candidate, exception2);
                }
            }
            if (MinecraftMethods.packetWriteByteBuf == null) {
                throw new IllegalStateException("Unable to find Packet.write(PacketDataSerializer)");
            }
        }
    }
    
    private static class ReadMethodException extends RuntimeException
    {
        private static final long serialVersionUID = 1L;
        
        public ReadMethodException() {
            super("A read method was executed.");
        }
    }
    
    private static class WriteMethodException extends RuntimeException
    {
        private static final long serialVersionUID = 1L;
        
        public WriteMethodException() {
            super("A write method was executed.");
        }
    }
}
