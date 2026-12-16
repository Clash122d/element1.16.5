// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DoubleValue extends GeneratedMessageLite<DoubleValue, Builder> implements DoubleValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;
    private static final DoubleValue DEFAULT_INSTANCE;
    private static volatile Parser<DoubleValue> PARSER;
    
    private DoubleValue() {
    }
    
    @Override
    public double getValue() {
        return this.value_;
    }
    
    private void setValue(final double value) {
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = 0.0;
    }
    
    public static DoubleValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data);
    }
    
    public static DoubleValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static DoubleValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data);
    }
    
    public static DoubleValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static DoubleValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data);
    }
    
    public static DoubleValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static DoubleValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, input);
    }
    
    public static DoubleValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static DoubleValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(DoubleValue.DEFAULT_INSTANCE, input);
    }
    
    public static DoubleValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(DoubleValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static DoubleValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, input);
    }
    
    public static DoubleValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(DoubleValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)DoubleValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final DoubleValue prototype) {
        return DoubleValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new DoubleValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000";
                return GeneratedMessageLite.newMessageInfo(DoubleValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return DoubleValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<DoubleValue> parser = DoubleValue.PARSER;
                if (parser == null) {
                    synchronized (DoubleValue.class) {
                        parser = DoubleValue.PARSER;
                        if (parser == null) {
                            parser = (DoubleValue.PARSER = new DefaultInstanceBasedParser<DoubleValue>(DoubleValue.DEFAULT_INSTANCE));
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
    
    public static DoubleValue getDefaultInstance() {
        return DoubleValue.DEFAULT_INSTANCE;
    }
    
    public static DoubleValue of(final double value) {
        return ((GeneratedMessageLite.Builder<DoubleValue, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<DoubleValue> parser() {
        return ((GeneratedMessageLite<DoubleValue, BuilderType>)DoubleValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final DoubleValue defaultInstance = new DoubleValue();
        GeneratedMessageLite.registerDefaultInstance(DoubleValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<DoubleValue, Builder> implements DoubleValueOrBuilder
    {
        private Builder() {
            super(DoubleValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public double getValue() {
            return ((DoubleValue)this.instance).getValue();
        }
        
        public Builder setValue(final double value) {
            this.copyOnWrite();
            ((DoubleValue)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((DoubleValue)this.instance).clearValue();
            return this;
        }
    }
}
