// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BoolValue extends GeneratedMessageLite<BoolValue, Builder> implements BoolValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private boolean value_;
    private static final BoolValue DEFAULT_INSTANCE;
    private static volatile Parser<BoolValue> PARSER;
    
    private BoolValue() {
    }
    
    @Override
    public boolean getValue() {
        return this.value_;
    }
    
    private void setValue(final boolean value) {
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = false;
    }
    
    public static BoolValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data);
    }
    
    public static BoolValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BoolValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data);
    }
    
    public static BoolValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BoolValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data);
    }
    
    public static BoolValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BoolValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, input);
    }
    
    public static BoolValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static BoolValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(BoolValue.DEFAULT_INSTANCE, input);
    }
    
    public static BoolValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(BoolValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static BoolValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, input);
    }
    
    public static BoolValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(BoolValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)BoolValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final BoolValue prototype) {
        return BoolValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new BoolValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007";
                return GeneratedMessageLite.newMessageInfo(BoolValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return BoolValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<BoolValue> parser = BoolValue.PARSER;
                if (parser == null) {
                    synchronized (BoolValue.class) {
                        parser = BoolValue.PARSER;
                        if (parser == null) {
                            parser = (BoolValue.PARSER = new DefaultInstanceBasedParser<BoolValue>(BoolValue.DEFAULT_INSTANCE));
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
    
    public static BoolValue getDefaultInstance() {
        return BoolValue.DEFAULT_INSTANCE;
    }
    
    public static BoolValue of(final boolean value) {
        return ((GeneratedMessageLite.Builder<BoolValue, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<BoolValue> parser() {
        return ((GeneratedMessageLite<BoolValue, BuilderType>)BoolValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final BoolValue defaultInstance = new BoolValue();
        GeneratedMessageLite.registerDefaultInstance(BoolValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<BoolValue, Builder> implements BoolValueOrBuilder
    {
        private Builder() {
            super(BoolValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public boolean getValue() {
            return ((BoolValue)this.instance).getValue();
        }
        
        public Builder setValue(final boolean value) {
            this.copyOnWrite();
            ((BoolValue)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((BoolValue)this.instance).clearValue();
            return this;
        }
    }
}
