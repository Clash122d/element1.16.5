// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BytesValue extends GeneratedMessageLite<BytesValue, Builder> implements BytesValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private ByteString value_;
    private static final BytesValue DEFAULT_INSTANCE;
    private static volatile Parser<BytesValue> PARSER;
    
    private BytesValue() {
        this.value_ = ByteString.EMPTY;
    }
    
    @Override
    public ByteString getValue() {
        return this.value_;
    }
    
    private void setValue(final ByteString value) {
        final Class<?> valueClass = value.getClass();
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }
    
    public static BytesValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data);
    }
    
    public static BytesValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BytesValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data);
    }
    
    public static BytesValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BytesValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data);
    }
    
    public static BytesValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static BytesValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, input);
    }
    
    public static BytesValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static BytesValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(BytesValue.DEFAULT_INSTANCE, input);
    }
    
    public static BytesValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(BytesValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static BytesValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, input);
    }
    
    public static BytesValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(BytesValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)BytesValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final BytesValue prototype) {
        return BytesValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new BytesValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n";
                return GeneratedMessageLite.newMessageInfo(BytesValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return BytesValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<BytesValue> parser = BytesValue.PARSER;
                if (parser == null) {
                    synchronized (BytesValue.class) {
                        parser = BytesValue.PARSER;
                        if (parser == null) {
                            parser = (BytesValue.PARSER = new DefaultInstanceBasedParser<BytesValue>(BytesValue.DEFAULT_INSTANCE));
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
    
    public static BytesValue getDefaultInstance() {
        return BytesValue.DEFAULT_INSTANCE;
    }
    
    public static BytesValue of(final ByteString value) {
        return ((GeneratedMessageLite.Builder<BytesValue, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<BytesValue> parser() {
        return ((GeneratedMessageLite<BytesValue, BuilderType>)BytesValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final BytesValue defaultInstance = new BytesValue();
        GeneratedMessageLite.registerDefaultInstance(BytesValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<BytesValue, Builder> implements BytesValueOrBuilder
    {
        private Builder() {
            super(BytesValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public ByteString getValue() {
            return ((BytesValue)this.instance).getValue();
        }
        
        public Builder setValue(final ByteString value) {
            this.copyOnWrite();
            ((BytesValue)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((BytesValue)this.instance).clearValue();
            return this;
        }
    }
}
