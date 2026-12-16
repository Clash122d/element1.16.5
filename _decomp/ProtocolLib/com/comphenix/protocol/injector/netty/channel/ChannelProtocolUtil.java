// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler;
import java.util.function.Function;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.Iterator;
import java.util.List;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import io.netty.util.AttributeKey;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.PacketType;
import io.netty.channel.Channel;
import java.util.function.BiFunction;

final class ChannelProtocolUtil
{
    public static final BiFunction<Channel, PacketType.Sender, PacketType.Protocol> PROTOCOL_RESOLVER;
    
    static {
        final Class<?> networkManagerClass = MinecraftReflection.getNetworkManagerClass();
        final List<Field> attributeKeys = FuzzyReflection.fromClass(networkManagerClass, true).getFieldList(FuzzyFieldContract.newBuilder().typeExact(AttributeKey.class).requireModifier(8).declaringClassExactType(networkManagerClass).build());
        BiFunction<Channel, PacketType.Sender, Object> baseResolver = null;
        if (attributeKeys.isEmpty()) {
            baseResolver = new Post1_20_5WrappedResolver();
        }
        else if (attributeKeys.size() == 1) {
            final Object protocolKey = Accessors.getFieldAccessor(attributeKeys.get(0)).get(null);
            baseResolver = new Pre1_20_2DirectResolver((AttributeKey<Object>)protocolKey);
        }
        else {
            if (attributeKeys.size() <= 1) {
                throw new ExceptionInInitializerError("Unable to resolve protocol state attribute key(s)");
            }
            AttributeKey<Object> serverBoundKey = null;
            AttributeKey<Object> clientBoundKey = null;
            for (final Field keyField : attributeKeys) {
                final AttributeKey<Object> key = (AttributeKey<Object>)Accessors.getFieldAccessor(keyField).get(null);
                if (key.name().equals("protocol")) {
                    baseResolver = new Pre1_20_2DirectResolver(key);
                    break;
                }
                if (!key.name().contains("protocol")) {
                    continue;
                }
                if (key.name().contains("server")) {
                    serverBoundKey = key;
                }
                else {
                    clientBoundKey = key;
                }
            }
            if (baseResolver == null) {
                if (serverBoundKey == null || clientBoundKey == null) {
                    throw new ExceptionInInitializerError("Unable to resolve protocol state attribute keys");
                }
                baseResolver = new Post1_20_2WrappedResolver(serverBoundKey, clientBoundKey);
            }
        }
        PROTOCOL_RESOLVER = baseResolver.andThen(protocol -> PacketType.Protocol.fromVanilla((Enum<?>)protocol));
    }
    
    private static final class Pre1_20_2DirectResolver implements BiFunction<Channel, PacketType.Sender, Object>
    {
        private final AttributeKey<Object> attributeKey;
        
        public Pre1_20_2DirectResolver(final AttributeKey<Object> attributeKey) {
            this.attributeKey = attributeKey;
        }
        
        @Override
        public Object apply(final Channel channel, final PacketType.Sender sender) {
            return channel.attr((AttributeKey)this.attributeKey).get();
        }
    }
    
    private static final class Post1_20_2WrappedResolver implements BiFunction<Channel, PacketType.Sender, Object>
    {
        private final AttributeKey<Object> serverBoundKey;
        private final AttributeKey<Object> clientBoundKey;
        private FieldAccessor protocolAccessor;
        
        public Post1_20_2WrappedResolver(final AttributeKey<Object> serverBoundKey, final AttributeKey<Object> clientBoundKey) {
            this.serverBoundKey = serverBoundKey;
            this.clientBoundKey = clientBoundKey;
        }
        
        @Override
        public Object apply(final Channel channel, final PacketType.Sender sender) {
            final AttributeKey<Object> key = this.getKeyForSender(sender);
            final Object codecData = channel.attr((AttributeKey)key).get();
            if (codecData == null) {
                return null;
            }
            final FieldAccessor protocolAccessor = this.getProtocolAccessor(codecData.getClass());
            return protocolAccessor.get(codecData);
        }
        
        private AttributeKey<Object> getKeyForSender(final PacketType.Sender sender) {
            switch (sender) {
                case SERVER: {
                    return this.clientBoundKey;
                }
                case CLIENT: {
                    return this.serverBoundKey;
                }
                default: {
                    throw new IllegalArgumentException("Illegal packet sender " + sender.name());
                }
            }
        }
        
        private FieldAccessor getProtocolAccessor(final Class<?> codecClass) {
            if (this.protocolAccessor == null) {
                final Class<?> enumProtocolClass = MinecraftReflection.getEnumProtocolClass();
                this.protocolAccessor = Accessors.getFieldAccessor(codecClass, enumProtocolClass, true);
            }
            return this.protocolAccessor;
        }
    }
    
    private static final class Post1_20_5WrappedResolver implements BiFunction<Channel, PacketType.Sender, Object>
    {
        private Function<Object, Object> serverProtocolAccessor;
        private Function<Object, Object> clientProtocolAccessor;
        
        @Override
        public Object apply(final Channel channel, final PacketType.Sender sender) {
            final Class<? extends ChannelHandler> handlerClass = this.getHandlerClass(sender).asSubclass(ChannelHandler.class);
            final ChannelHandlerContext handlerContext = channel.pipeline().context((Class)handlerClass);
            if (handlerContext == null) {
                return null;
            }
            final Function<Object, Object> protocolAccessor = this.getProtocolAccessor(handlerClass, sender);
            return protocolAccessor.apply(handlerContext.handler());
        }
        
        private Function<Object, Object> getProtocolAccessor(final Class<?> codecHandler, final PacketType.Sender sender) {
            switch (sender) {
                case SERVER: {
                    if (this.serverProtocolAccessor == null) {
                        this.serverProtocolAccessor = this.getProtocolAccessor(codecHandler);
                    }
                    return this.serverProtocolAccessor;
                }
                case CLIENT: {
                    if (this.clientProtocolAccessor == null) {
                        this.clientProtocolAccessor = this.getProtocolAccessor(codecHandler);
                    }
                    return this.clientProtocolAccessor;
                }
                default: {
                    throw new IllegalArgumentException("Illegal packet sender " + sender.name());
                }
            }
        }
        
        private Class<?> getHandlerClass(final PacketType.Sender sender) {
            switch (sender) {
                case SERVER: {
                    return MinecraftReflection.getMinecraftClass("network.PacketEncoder");
                }
                case CLIENT: {
                    return MinecraftReflection.getMinecraftClass("network.PacketDecoder");
                }
                default: {
                    throw new IllegalArgumentException("Illegal packet sender " + sender.name());
                }
            }
        }
        
        private Function<Object, Object> getProtocolAccessor(final Class<?> codecHandler) {
            final Class<?> protocolInfoClass = MinecraftReflection.getProtocolInfoClass();
            final MethodAccessor protocolAccessor = Accessors.getMethodAccessor(FuzzyReflection.fromClass(protocolInfoClass).getMethodByReturnTypeAndParameters("id", MinecraftReflection.getEnumProtocolClass(), (Class<?>[])new Class[0]));
            final FieldAccessor protocolInfoAccessor = Accessors.getFieldAccessor(codecHandler, protocolInfoClass, true);
            return handler -> {
                final Object protocolInfo = protocolInfoAccessor.get(handler);
                return protocolAccessor.invoke(protocolInfo, new Object[0]);
            };
        }
    }
}
