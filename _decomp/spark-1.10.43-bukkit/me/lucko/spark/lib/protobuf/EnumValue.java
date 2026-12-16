// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class EnumValue extends GeneratedMessageLite<EnumValue, Builder> implements EnumValueOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int NUMBER_FIELD_NUMBER = 2;
    private int number_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private Internal.ProtobufList<Option> options_;
    private static final EnumValue DEFAULT_INSTANCE;
    private static volatile Parser<EnumValue> PARSER;
    
    private EnumValue() {
        this.name_ = "";
        this.options_ = GeneratedMessageLite.emptyProtobufList();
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
    public int getNumber() {
        return this.number_;
    }
    
    private void setNumber(final int value) {
        this.number_ = value;
    }
    
    private void clearNumber() {
        this.number_ = 0;
    }
    
    @Override
    public List<Option> getOptionsList() {
        return this.options_;
    }
    
    public List<? extends OptionOrBuilder> getOptionsOrBuilderList() {
        return this.options_;
    }
    
    @Override
    public int getOptionsCount() {
        return this.options_.size();
    }
    
    @Override
    public Option getOptions(final int index) {
        return this.options_.get(index);
    }
    
    public OptionOrBuilder getOptionsOrBuilder(final int index) {
        return this.options_.get(index);
    }
    
    private void ensureOptionsIsMutable() {
        final Internal.ProtobufList<Option> tmp = this.options_;
        if (!tmp.isModifiable()) {
            this.options_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setOptions(final int index, final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.set(index, value);
    }
    
    private void addOptions(final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.add(value);
    }
    
    private void addOptions(final int index, final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.add(index, value);
    }
    
    private void addAllOptions(final Iterable<? extends Option> values) {
        this.ensureOptionsIsMutable();
        AbstractMessageLite.addAll(values, this.options_);
    }
    
    private void clearOptions() {
        this.options_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeOptions(final int index) {
        this.ensureOptionsIsMutable();
        this.options_.remove(index);
    }
    
    public static EnumValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data);
    }
    
    public static EnumValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static EnumValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data);
    }
    
    public static EnumValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static EnumValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data);
    }
    
    public static EnumValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static EnumValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, input);
    }
    
    public static EnumValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static EnumValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(EnumValue.DEFAULT_INSTANCE, input);
    }
    
    public static EnumValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(EnumValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static EnumValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, input);
    }
    
    public static EnumValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(EnumValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)EnumValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final EnumValue prototype) {
        return EnumValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new EnumValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "number_", "options_", Option.class };
                final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0208\u0002\u0004\u0003\u001b";
                return GeneratedMessageLite.newMessageInfo(EnumValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return EnumValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<EnumValue> parser = EnumValue.PARSER;
                if (parser == null) {
                    synchronized (EnumValue.class) {
                        parser = EnumValue.PARSER;
                        if (parser == null) {
                            parser = (EnumValue.PARSER = new DefaultInstanceBasedParser<EnumValue>(EnumValue.DEFAULT_INSTANCE));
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
    
    public static EnumValue getDefaultInstance() {
        return EnumValue.DEFAULT_INSTANCE;
    }
    
    public static Parser<EnumValue> parser() {
        return ((GeneratedMessageLite<EnumValue, BuilderType>)EnumValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final EnumValue defaultInstance = new EnumValue();
        GeneratedMessageLite.registerDefaultInstance(EnumValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<EnumValue, Builder> implements EnumValueOrBuilder
    {
        private Builder() {
            super(EnumValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((EnumValue)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((EnumValue)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((EnumValue)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public int getNumber() {
            return ((EnumValue)this.instance).getNumber();
        }
        
        public Builder setNumber(final int value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).setNumber(value);
            return this;
        }
        
        public Builder clearNumber() {
            this.copyOnWrite();
            ((EnumValue)this.instance).clearNumber();
            return this;
        }
        
        @Override
        public List<Option> getOptionsList() {
            return Collections.unmodifiableList((List<? extends Option>)((EnumValue)this.instance).getOptionsList());
        }
        
        @Override
        public int getOptionsCount() {
            return ((EnumValue)this.instance).getOptionsCount();
        }
        
        @Override
        public Option getOptions(final int index) {
            return ((EnumValue)this.instance).getOptions(index);
        }
        
        public Builder setOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).setOptions(index, value);
            return this;
        }
        
        public Builder setOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((EnumValue)this.instance).setOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final Option value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).addOptions(value);
            return this;
        }
        
        public Builder addOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((EnumValue)this.instance).addOptions(index, value);
            return this;
        }
        
        public Builder addOptions(final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((EnumValue)this.instance).addOptions(((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((EnumValue)this.instance).addOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllOptions(final Iterable<? extends Option> values) {
            this.copyOnWrite();
            ((EnumValue)this.instance).addAllOptions(values);
            return this;
        }
        
        public Builder clearOptions() {
            this.copyOnWrite();
            ((EnumValue)this.instance).clearOptions();
            return this;
        }
        
        public Builder removeOptions(final int index) {
            this.copyOnWrite();
            ((EnumValue)this.instance).removeOptions(index);
            return this;
        }
    }
}
