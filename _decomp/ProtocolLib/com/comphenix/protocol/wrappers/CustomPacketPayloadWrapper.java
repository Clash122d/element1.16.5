// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.net.bytebuddy.implementation.bind.annotation.Argument;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.FieldValue;
import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import io.netty.buffer.Unpooled;
import com.comphenix.protocol.utility.StreamSerializer;
import io.netty.buffer.ByteBuf;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.Objects;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import com.comphenix.protocol.utility.ByteBuddyFactory;
import com.comphenix.net.bytebuddy.implementation.MethodDelegation;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.implementation.FieldAccessor;
import com.comphenix.net.bytebuddy.implementation.MethodCall;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.utility.ByteBuddyGenerated;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.ByteBuddy;
import java.lang.reflect.Constructor;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public final class CustomPacketPayloadWrapper
{
    private static final Class<?> MINECRAFT_KEY_CLASS;
    private static final Class<?> CUSTOM_PACKET_PAYLOAD_CLASS;
    private static final ConstructorAccessor PAYLOAD_WRAPPER_CONSTRUCTOR;
    private static final MethodAccessor GET_ID_PAYLOAD_METHOD;
    private static final MethodAccessor SERIALIZE_PAYLOAD_METHOD;
    private static final EquivalentConverter<CustomPacketPayloadWrapper> CONVERTER;
    private final byte[] payload;
    private final MinecraftKey id;
    private Object genericId;
    
    private static Constructor<?> makePayloadWrapper() throws Exception {
        return new ByteBuddy().subclass(Object.class).name("com.comphenix.protocol.wrappers.ProtocolLibCustomPacketPayload").implement(CustomPacketPayloadWrapper.CUSTOM_PACKET_PAYLOAD_CLASS, ByteBuddyGenerated.class).defineField("payload", byte[].class, 18).defineField("id", MinecraftReflection.getMinecraftKeyClass(), 18).defineConstructor(1).withParameters(MinecraftReflection.getMinecraftKeyClass(), byte[].class).intercept(MethodCall.invoke(Object.class.getConstructor((Class<?>[])new Class[0])).andThen(FieldAccessor.ofField("id").setsArgumentAt(0)).andThen(FieldAccessor.ofField("payload").setsArgumentAt(1))).method(ElementMatchers.returns(MinecraftReflection.getMinecraftKeyClass()).and((ElementMatcher<? super Object>)ElementMatchers.takesNoArguments())).intercept(FieldAccessor.ofField("id")).method(ElementMatchers.returns(Void.TYPE).and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(MinecraftReflection.getPacketDataSerializerClass()))).intercept(MethodDelegation.to(CustomPacketPayloadInterceptionHandler.class)).make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded().getConstructor(MinecraftReflection.getMinecraftKeyClass(), byte[].class);
    }
    
    public CustomPacketPayloadWrapper(final byte[] payload, final MinecraftKey id) {
        this.payload = Objects.requireNonNull(payload, "payload");
        this.id = Objects.requireNonNull(id, "id");
    }
    
    public static Class<?> getCustomPacketPayloadClass() {
        return CustomPacketPayloadWrapper.CUSTOM_PACKET_PAYLOAD_CLASS;
    }
    
    public static EquivalentConverter<CustomPacketPayloadWrapper> getConverter() {
        return CustomPacketPayloadWrapper.CONVERTER;
    }
    
    public static CustomPacketPayloadWrapper fromUnknownPayload(final Object payload) {
        final Object messageId = CustomPacketPayloadWrapper.GET_ID_PAYLOAD_METHOD.invoke(payload, new Object[0]);
        final MinecraftKey id = MinecraftKey.getConverter().getSpecific(messageId);
        final StructureModifier<Object> modifier = new StructureModifier<Object>(payload.getClass()).withTarget(payload);
        final byte[] messagePayload = modifier.withType(ByteBuf.class).optionRead(0).map(buffer -> {
            final ByteBuf buf = (ByteBuf)buffer;
            final byte[] data = StreamSerializer.getDefault().getBytesAndRelease(buf.markReaderIndex().retain());
            buf.resetReaderIndex();
            return data;
        }).orElseGet(() -> {
            final ByteBuf buffer2 = Unpooled.buffer();
            final Object serializer = MinecraftReflection.getPacketDataSerializer(buffer2);
            CustomPacketPayloadWrapper.SERIALIZE_PAYLOAD_METHOD.invoke(payload, serializer);
            return StreamSerializer.getDefault().getBytesAndRelease(buffer2);
        });
        return new CustomPacketPayloadWrapper(messagePayload, id);
    }
    
    private Object getGenericId() {
        if (this.genericId == null) {
            this.genericId = MinecraftKey.getConverter().getGeneric(this.id);
        }
        return this.genericId;
    }
    
    public byte[] getPayload() {
        return this.payload;
    }
    
    public MinecraftKey getId() {
        return this.id;
    }
    
    public Object newHandle() {
        return CustomPacketPayloadWrapper.PAYLOAD_WRAPPER_CONSTRUCTOR.invoke(this.getGenericId(), this.payload);
    }
    
    static {
        try {
            MINECRAFT_KEY_CLASS = MinecraftReflection.getMinecraftKeyClass();
            CUSTOM_PACKET_PAYLOAD_CLASS = MinecraftReflection.getMinecraftClass("network.protocol.common.custom.CustomPacketPayload");
            final Method getPayloadId = FuzzyReflection.fromClass(CustomPacketPayloadWrapper.CUSTOM_PACKET_PAYLOAD_CLASS).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeExact(CustomPacketPayloadWrapper.MINECRAFT_KEY_CLASS).parameterCount(0).build());
            GET_ID_PAYLOAD_METHOD = Accessors.getMethodAccessor(getPayloadId);
            final Method serializePayloadData = FuzzyReflection.fromClass(CustomPacketPayloadWrapper.CUSTOM_PACKET_PAYLOAD_CLASS).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterCount(1).parameterDerivedOf(ByteBuf.class, 0).build());
            SERIALIZE_PAYLOAD_METHOD = Accessors.getMethodAccessor(serializePayloadData);
            final Constructor<?> payloadWrapperConstructor = makePayloadWrapper();
            PAYLOAD_WRAPPER_CONSTRUCTOR = Accessors.getConstructorAccessor(payloadWrapperConstructor);
            CONVERTER = new EquivalentConverter<CustomPacketPayloadWrapper>() {
                @Override
                public Object getGeneric(final CustomPacketPayloadWrapper specific) {
                    return specific.newHandle();
                }
                
                @Override
                public CustomPacketPayloadWrapper getSpecific(final Object generic) {
                    return CustomPacketPayloadWrapper.fromUnknownPayload(generic);
                }
                
                @Override
                public Class<CustomPacketPayloadWrapper> getSpecificType() {
                    return CustomPacketPayloadWrapper.class;
                }
            };
        }
        catch (final Exception exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }
    
    static final class CustomPacketPayloadInterceptionHandler
    {
        public static void intercept(@FieldValue("payload") final byte[] payload, @Argument(0) final Object packetBuffer) {
            ((ByteBuf)packetBuffer).writeBytes(payload);
        }
    }
}
