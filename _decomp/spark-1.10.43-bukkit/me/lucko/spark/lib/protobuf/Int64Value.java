// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Int64Value extends GeneratedMessageLite<Int64Value, Builder> implements Int64ValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;
    private static final Int64Value DEFAULT_INSTANCE;
    private static volatile Parser<Int64Value> PARSER;
    
    private Int64Value() {
    }
    
    @Override
    public long getValue() {
        return this.value_;
    }
    
    private void setValue(final long value) {
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = 0L;
    }
    
    public static Int64Value parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int64Value parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int64Value parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int64Value parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int64Value parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int64Value parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int64Value parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int64Value parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Int64Value parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Int64Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int64Value parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Int64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Int64Value parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int64Value parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Int64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Int64Value.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Int64Value prototype) {
        return Int64Value.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Int64Value();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002";
                return GeneratedMessageLite.newMessageInfo(Int64Value.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Int64Value.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Int64Value> parser = Int64Value.PARSER;
                if (parser == null) {
                    synchronized (Int64Value.class) {
                        parser = Int64Value.PARSER;
                        if (parser == null) {
                            parser = (Int64Value.PARSER = new DefaultInstanceBasedParser<Int64Value>(Int64Value.DEFAULT_INSTANCE));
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
    
    public static Int64Value getDefaultInstance() {
        return Int64Value.DEFAULT_INSTANCE;
    }
    
    public static Int64Value of(final long value) {
        return ((GeneratedMessageLite.Builder<Int64Value, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<Int64Value> parser() {
        return ((GeneratedMessageLite<Int64Value, BuilderType>)Int64Value.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Int64Value defaultInstance = new Int64Value();
        GeneratedMessageLite.registerDefaultInstance(Int64Value.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Int64Value, Builder> implements Int64ValueOrBuilder
    {
        private Builder() {
            super(Int64Value.DEFAULT_INSTANCE);
        }
        
        @Override
        public long getValue() {
            return ((Int64Value)this.instance).getValue();
        }
        
        public Builder setValue(final long value) {
            this.copyOnWrite();
            ((Int64Value)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((Int64Value)this.instance).clearValue();
            return this;
        }
    }
}
