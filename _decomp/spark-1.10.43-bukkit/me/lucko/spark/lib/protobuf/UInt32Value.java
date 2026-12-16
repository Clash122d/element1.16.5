// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UInt32Value extends GeneratedMessageLite<UInt32Value, Builder> implements UInt32ValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;
    private static final UInt32Value DEFAULT_INSTANCE;
    private static volatile Parser<UInt32Value> PARSER;
    
    private UInt32Value() {
    }
    
    @Override
    public int getValue() {
        return this.value_;
    }
    
    private void setValue(final int value) {
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = 0;
    }
    
    public static UInt32Value parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt32Value parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt32Value parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt32Value parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt32Value parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data);
    }
    
    public static UInt32Value parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static UInt32Value parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt32Value parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static UInt32Value parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(UInt32Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt32Value parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(UInt32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static UInt32Value parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, input);
    }
    
    public static UInt32Value parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(UInt32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)UInt32Value.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final UInt32Value prototype) {
        return UInt32Value.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new UInt32Value();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b";
                return GeneratedMessageLite.newMessageInfo(UInt32Value.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return UInt32Value.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<UInt32Value> parser = UInt32Value.PARSER;
                if (parser == null) {
                    synchronized (UInt32Value.class) {
                        parser = UInt32Value.PARSER;
                        if (parser == null) {
                            parser = (UInt32Value.PARSER = new DefaultInstanceBasedParser<UInt32Value>(UInt32Value.DEFAULT_INSTANCE));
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
    
    public static UInt32Value getDefaultInstance() {
        return UInt32Value.DEFAULT_INSTANCE;
    }
    
    public static UInt32Value of(final int value) {
        return ((GeneratedMessageLite.Builder<UInt32Value, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<UInt32Value> parser() {
        return ((GeneratedMessageLite<UInt32Value, BuilderType>)UInt32Value.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final UInt32Value defaultInstance = new UInt32Value();
        GeneratedMessageLite.registerDefaultInstance(UInt32Value.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<UInt32Value, Builder> implements UInt32ValueOrBuilder
    {
        private Builder() {
            super(UInt32Value.DEFAULT_INSTANCE);
        }
        
        @Override
        public int getValue() {
            return ((UInt32Value)this.instance).getValue();
        }
        
        public Builder setValue(final int value) {
            this.copyOnWrite();
            ((UInt32Value)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((UInt32Value)this.instance).clearValue();
            return this;
        }
    }
}
