// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Int32Value extends GeneratedMessageLite<Int32Value, Builder> implements Int32ValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;
    private static final Int32Value DEFAULT_INSTANCE;
    private static volatile Parser<Int32Value> PARSER;
    
    private Int32Value() {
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
    
    public static Int32Value parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int32Value parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int32Value parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int32Value parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int32Value parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data);
    }
    
    public static Int32Value parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Int32Value parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int32Value parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Int32Value parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Int32Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int32Value parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Int32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Int32Value parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, input);
    }
    
    public static Int32Value parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Int32Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Int32Value.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Int32Value prototype) {
        return Int32Value.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Int32Value();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004";
                return GeneratedMessageLite.newMessageInfo(Int32Value.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Int32Value.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Int32Value> parser = Int32Value.PARSER;
                if (parser == null) {
                    synchronized (Int32Value.class) {
                        parser = Int32Value.PARSER;
                        if (parser == null) {
                            parser = (Int32Value.PARSER = new DefaultInstanceBasedParser<Int32Value>(Int32Value.DEFAULT_INSTANCE));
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
    
    public static Int32Value getDefaultInstance() {
        return Int32Value.DEFAULT_INSTANCE;
    }
    
    public static Int32Value of(final int value) {
        return ((GeneratedMessageLite.Builder<Int32Value, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<Int32Value> parser() {
        return ((GeneratedMessageLite<Int32Value, BuilderType>)Int32Value.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Int32Value defaultInstance = new Int32Value();
        GeneratedMessageLite.registerDefaultInstance(Int32Value.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Int32Value, Builder> implements Int32ValueOrBuilder
    {
        private Builder() {
            super(Int32Value.DEFAULT_INSTANCE);
        }
        
        @Override
        public int getValue() {
            return ((Int32Value)this.instance).getValue();
        }
        
        public Builder setValue(final int value) {
            this.copyOnWrite();
            ((Int32Value)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((Int32Value)this.instance).clearValue();
            return this;
        }
    }
}
