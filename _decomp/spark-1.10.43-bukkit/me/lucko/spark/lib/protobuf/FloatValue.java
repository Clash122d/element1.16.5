// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class FloatValue extends GeneratedMessageLite<FloatValue, Builder> implements FloatValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private float value_;
    private static final FloatValue DEFAULT_INSTANCE;
    private static volatile Parser<FloatValue> PARSER;
    
    private FloatValue() {
    }
    
    @Override
    public float getValue() {
        return this.value_;
    }
    
    private void setValue(final float value) {
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = 0.0f;
    }
    
    public static FloatValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data);
    }
    
    public static FloatValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FloatValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data);
    }
    
    public static FloatValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FloatValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data);
    }
    
    public static FloatValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FloatValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, input);
    }
    
    public static FloatValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static FloatValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(FloatValue.DEFAULT_INSTANCE, input);
    }
    
    public static FloatValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(FloatValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static FloatValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, input);
    }
    
    public static FloatValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(FloatValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)FloatValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final FloatValue prototype) {
        return FloatValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new FloatValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001";
                return GeneratedMessageLite.newMessageInfo(FloatValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return FloatValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<FloatValue> parser = FloatValue.PARSER;
                if (parser == null) {
                    synchronized (FloatValue.class) {
                        parser = FloatValue.PARSER;
                        if (parser == null) {
                            parser = (FloatValue.PARSER = new DefaultInstanceBasedParser<FloatValue>(FloatValue.DEFAULT_INSTANCE));
                        }
                    }
                }
                return parser;
            }
            case GET_MEMOIZED_IS_INITIALIZED: {
                return 1;
            }
            case SET_MEMOIZED_IS_INITIALIZED: {
                return null;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    public static FloatValue getDefaultInstance() {
        return FloatValue.DEFAULT_INSTANCE;
    }
    
    public static FloatValue of(final float value) {
        return ((GeneratedMessageLite.Builder<FloatValue, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<FloatValue> parser() {
        return ((GeneratedMessageLite<FloatValue, BuilderType>)FloatValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final FloatValue defaultInstance = new FloatValue();
        GeneratedMessageLite.registerDefaultInstance(FloatValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<FloatValue, Builder> implements FloatValueOrBuilder
    {
        private Builder() {
            super(FloatValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public float getValue() {
            return ((FloatValue)this.instance).getValue();
        }
        
        public Builder setValue(final float value) {
            this.copyOnWrite();
            ((FloatValue)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((FloatValue)this.instance).clearValue();
            return this;
        }
    }
}
