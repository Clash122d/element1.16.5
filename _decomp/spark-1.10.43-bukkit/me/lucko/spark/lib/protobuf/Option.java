// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Option extends GeneratedMessageLite<Option, Builder> implements OptionOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int VALUE_FIELD_NUMBER = 2;
    private Any value_;
    private static final Option DEFAULT_INSTANCE;
    private static volatile Parser<Option> PARSER;
    
    private Option() {
        this.name_ = "";
    }
    
    @Override
    public String getName() {
        return this.name_;
    }
    
    @Override
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }
    
    private void setName(final String value) {
        final Class<?> valueClass = value.getClass();
        this.name_ = value;
    }
    
    private void clearName() {
        this.name_ = getDefaultInstance().getName();
    }
    
    private void setNameBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.name_ = value.toStringUtf8();
    }
    
    @Override
    public boolean hasValue() {
        return this.value_ != null;
    }
    
    @Override
    public Any getValue() {
        return (this.value_ == null) ? Any.getDefaultInstance() : this.value_;
    }
    
    private void setValue(final Any value) {
        value.getClass();
        this.value_ = value;
    }
    
    private void mergeValue(final Any value) {
        value.getClass();
        if (this.value_ != null && this.value_ != Any.getDefaultInstance()) {
            this.value_ = ((GeneratedMessageLite.Builder<Any, BuilderType>)Any.newBuilder(this.value_).mergeFrom(value)).buildPartial();
        }
        else {
            this.value_ = value;
        }
    }
    
    private void clearValue() {
        this.value_ = null;
    }
    
    public static Option parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data);
    }
    
    public static Option parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Option parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data);
    }
    
    public static Option parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Option parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data);
    }
    
    public static Option parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Option parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, input);
    }
    
    public static Option parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Option parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Option.DEFAULT_INSTANCE, input);
    }
    
    public static Option parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Option.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Option parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, input);
    }
    
    public static Option parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Option.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Option.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Option prototype) {
        return Option.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Option();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "value_" };
                final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\t";
                return GeneratedMessageLite.newMessageInfo(Option.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Option.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Option> parser = Option.PARSER;
                if (parser == null) {
                    synchronized (Option.class) {
                        parser = Option.PARSER;
                        if (parser == null) {
                            parser = (Option.PARSER = new DefaultInstanceBasedParser<Option>(Option.DEFAULT_INSTANCE));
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
    
    public static Option getDefaultInstance() {
        return Option.DEFAULT_INSTANCE;
    }
    
    public static Parser<Option> parser() {
        return ((GeneratedMessageLite<Option, BuilderType>)Option.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Option defaultInstance = new Option();
        GeneratedMessageLite.registerDefaultInstance(Option.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Option, Builder> implements OptionOrBuilder
    {
        private Builder() {
            super(Option.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Option)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Option)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Option)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Option)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Option)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public boolean hasValue() {
            return ((Option)this.instance).hasValue();
        }
        
        @Override
        public Any getValue() {
            return ((Option)this.instance).getValue();
        }
        
        public Builder setValue(final Any value) {
            this.copyOnWrite();
            ((Option)this.instance).setValue(value);
            return this;
        }
        
        public Builder setValue(final Any.Builder builderForValue) {
            this.copyOnWrite();
            ((Option)this.instance).setValue(((GeneratedMessageLite.Builder<Any, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeValue(final Any value) {
            this.copyOnWrite();
            ((Option)this.instance).mergeValue(value);
            return this;
        }
        
        public Builder clearValue() {
            this.copyOnWrite();
            ((Option)this.instance).clearValue();
            return this;
        }
    }
}
