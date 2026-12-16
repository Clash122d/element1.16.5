// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class StringValue extends GeneratedMessageLite<StringValue, Builder> implements StringValueOrBuilder
{
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_;
    private static final StringValue DEFAULT_INSTANCE;
    private static volatile Parser<StringValue> PARSER;
    
    private StringValue() {
        this.value_ = "";
    }
    
    @Override
    public String getValue() {
        return this.value_;
    }
    
    @Override
    public ByteString getValueBytes() {
        return ByteString.copyFromUtf8(this.value_);
    }
    
    private void setValue(final String value) {
        final Class<?> valueClass = value.getClass();
        this.value_ = value;
    }
    
    private void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }
    
    private void setValueBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.value_ = value.toStringUtf8();
    }
    
    public static StringValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data);
    }
    
    public static StringValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static StringValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data);
    }
    
    public static StringValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static StringValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data);
    }
    
    public static StringValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static StringValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, input);
    }
    
    public static StringValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static StringValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(StringValue.DEFAULT_INSTANCE, input);
    }
    
    public static StringValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(StringValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static StringValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, input);
    }
    
    public static StringValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(StringValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)StringValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final StringValue prototype) {
        return StringValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new StringValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "value_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0208";
                return GeneratedMessageLite.newMessageInfo(StringValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return StringValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<StringValue> parser = StringValue.PARSER;
                if (parser == null) {
                    synchronized (StringValue.class) {
                        parser = StringValue.PARSER;
                        if (parser == null) {
                            parser = (StringValue.PARSER = new DefaultInstanceBasedParser<StringValue>(StringValue.DEFAULT_INSTANCE));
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
    
    public static StringValue getDefaultInstance() {
        return StringValue.DEFAULT_INSTANCE;
    }
    
    public static StringValue of(final String value) {
        return ((GeneratedMessageLite.Builder<StringValue, BuilderType>)newBuilder().setValue(value)).build();
    }
    
    public static Parser<StringValue> parser() {
        return ((GeneratedMessageLite<StringValue, BuilderType>)StringValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final StringValue defaultInstance = new StringValue();
        GeneratedMessageLite.registerDefaultInstance(StringValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<StringValue, Builder> implements StringValueOrBuilder
    {
        private Builder() {
            super(StringValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getValue() {
            return ((StringValue)this.instance).getValue();
        }
        
        @Override
        public ByteString getValueBytes() {
            return ((StringValue)this.instance).getValueBytes();
        }
        
        public Builder setValue(final String value) {
            this.copyOnWrite();
            ((StringValue)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((StringValue)this.instance).clearValue();
            return this;
        }
        
        public Builder setValueBytes(final ByteString value) {
            this.copyOnWrite();
            ((StringValue)this.instance).setValueBytes(value);
            return this;
        }
    }
}
