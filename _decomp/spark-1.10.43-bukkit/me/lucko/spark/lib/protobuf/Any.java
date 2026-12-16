// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Any extends GeneratedMessageLite<Any, Builder> implements AnyOrBuilder
{
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private String typeUrl_;
    public static final int VALUE_FIELD_NUMBER = 2;
    private ByteString value_;
    private static final Any DEFAULT_INSTANCE;
    private static volatile Parser<Any> PARSER;
    
    private Any() {
        this.typeUrl_ = "";
        this.value_ = ByteString.EMPTY;
    }
    
    @Override
    public String getTypeUrl() {
        return this.typeUrl_;
    }
    
    @Override
    public ByteString getTypeUrlBytes() {
        return ByteString.copyFromUtf8(this.typeUrl_);
    }
    
    private void setTypeUrl(final String value) {
        final Class<?> valueClass = value.getClass();
        this.typeUrl_ = value;
    }
    
    private void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }
    
    private void setTypeUrlBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.typeUrl_ = value.toStringUtf8();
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
    
    public static Any parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data);
    }
    
    public static Any parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Any parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data);
    }
    
    public static Any parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Any parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data);
    }
    
    public static Any parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Any parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, input);
    }
    
    public static Any parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Any parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Any.DEFAULT_INSTANCE, input);
    }
    
    public static Any parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Any.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Any parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, input);
    }
    
    public static Any parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Any.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Any.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Any prototype) {
        return Any.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Any();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "typeUrl_", "value_" };
                final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\n";
                return GeneratedMessageLite.newMessageInfo(Any.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Any.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Any> parser = Any.PARSER;
                if (parser == null) {
                    synchronized (Any.class) {
                        parser = Any.PARSER;
                        if (parser == null) {
                            parser = (Any.PARSER = new DefaultInstanceBasedParser<Any>(Any.DEFAULT_INSTANCE));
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
    
    public static Any getDefaultInstance() {
        return Any.DEFAULT_INSTANCE;
    }
    
    public static Parser<Any> parser() {
        return ((GeneratedMessageLite<Any, BuilderType>)Any.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Any defaultInstance = new Any();
        GeneratedMessageLite.registerDefaultInstance(Any.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Any, Builder> implements AnyOrBuilder
    {
        private Builder() {
            super(Any.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getTypeUrl() {
            return ((Any)this.instance).getTypeUrl();
        }
        
        @Override
        public ByteString getTypeUrlBytes() {
            return ((Any)this.instance).getTypeUrlBytes();
        }
        
        public Builder setTypeUrl(final String value) {
            this.copyOnWrite();
            ((Any)this.instance).setTypeUrl(value);
            return this;
        }
        
        public Builder clearTypeUrl() {
            this.copyOnWrite();
            ((Any)this.instance).clearTypeUrl();
            return this;
        }
        
        public Builder setTypeUrlBytes(final ByteString value) {
            this.copyOnWrite();
            ((Any)this.instance).setTypeUrlBytes(value);
            return this;
        }
        
        @Override
        public ByteString getValue() {
            return ((Any)this.instance).getValue();
        }
        
        public Builder setValue(final ByteString value) {
            this.copyOnWrite();
            ((Any)this.instance).setValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((Any)this.instance).clearValue();
            return this;
        }
    }
}
