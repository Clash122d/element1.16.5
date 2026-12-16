// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UInt64Value extends GeneratedMessageLite<UInt64Value, Builder> implements UInt64ValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;
    private static final UInt64Value DEFAULT_INSTANCE;
    private static volatile Parser<UInt64Value> PARSER;
    
    private UInt64Value() {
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
    
    public static UInt64Value parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt64Value parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt64Value parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt64Value parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt64Value parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt64Value parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt64Value parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt64Value parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static UInt64Value parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(UInt64Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt64Value parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(UInt64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static UInt64Value parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt64Value parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt64Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)UInt64Value.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final UInt64Value prototype) {
        return UInt64Value.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new UInt64Value();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0003";
                return GeneratedMessageLite.newMessageInfo(UInt64Value.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return UInt64Value.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<UInt64Value> parser = UInt64Value.PARSER;
                if (parser == null) {
                    synchronized (UInt64Value.class) {
                        parser = UInt64Value.PARSER;
                        if (parser == null) {
                            parser = (UInt64Value.PARSER = new DefaultInstanceBasedParser<UInt64Value>(UInt64Value.DEFAULT_INSTANCE));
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
    
    public static UInt64Value getDefaultInstance() {
        return UInt64Value.DEFAULT_INSTANCE;
    }
    
    public static UInt64Value of(final long value) {
        return ((GeneratedMessageLite.Builder<UInt64Value, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<UInt64Value> parser() {
        return ((GeneratedMessageLite<UInt64Value, BuilderType>)UInt64Value.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final UInt64Value defaultInstance = new UInt64Value();
        GeneratedMessageLite.registerDefaultInstance(UInt64Value.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<UInt64Value, Builder> implements UInt64ValueOrBuilder
    {
        private Builder() {
            super(UInt64Value.DEFAULT_INSTANCE);
        }
        
        @Override
        public long getValue() {
            return ((UInt64Value)this.instance).getValue();
        }
        
        public Builder setValue(final long value) {
            this.copyOnWrite();
            ((UInt64Value)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((UInt64Value)this.instance).clearValue();
            return this;
        }
    }
}
